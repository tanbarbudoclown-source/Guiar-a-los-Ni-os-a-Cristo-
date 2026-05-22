package com.example.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.*
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

sealed interface TabDestination {
    object Dashboard : TabDestination
    data class LevelDetail(val levelId: Int) : TabDestination
    data class ActiveQuiz(val levelId: Int) : TabDestination
    object Simulator : TabDestination
    object MyChildren : TabDestination
    object CheatSheet : TabDestination
}

data class DialogMessage(val sender: String, val text: String, val isChild: Boolean)

class MainViewModel(private val repository: AppRepository) : ViewModel() {

    // --- State Navigation ---
    private val _currentDestination = MutableStateFlow<TabDestination>(TabDestination.Dashboard)
    val currentDestination: StateFlow<TabDestination> = _currentDestination.asStateFlow()

    fun navigateTo(destination: TabDestination) {
        _currentDestination.value = destination
    }

    // --- Database Stream State ---
    val levelProgressList: StateFlow<List<LevelProgress>> = repository.allLevelProgress
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    val childrenList: StateFlow<List<ChildToGuide>> = repository.allChildren
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    // --- Calculated overall percentage ---
    val overallProgress: StateFlow<Float> = levelProgressList.map { list ->
        if (list.isEmpty()) 0f
        else {
            val completed = list.count { it.isCompleted }
            completed.toFloat() / list.size.toFloat()
        }
    }.stateIn(scope = viewModelScope, started = SharingStarted.WhileSubscribed(5000), initialValue = 0f)

    // --- Active Quiz State ---
    private val _currentQuestionIndex = MutableStateFlow(0)
    val currentQuestionIndex = _currentQuestionIndex.asStateFlow()

    private val _selectedAnswerIndex = MutableStateFlow<Int?>(null)
    val selectedAnswerIndex = _selectedAnswerIndex.asStateFlow()

    private val _quizScore = MutableStateFlow(0)
    val quizScore = _quizScore.asStateFlow()

    private val _quizFinished = MutableStateFlow(false)
    val quizFinished = _quizFinished.asStateFlow()

    private val _showExplanation = MutableStateFlow(false)
    val showExplanation = _showExplanation.asStateFlow()

    fun startQuiz(levelId: Int) {
        _currentQuestionIndex.value = 0
        _selectedAnswerIndex.value = null
        _quizScore.value = 0
        _quizFinished.value = false
        _showExplanation.value = false
        navigateTo(TabDestination.ActiveQuiz(levelId))
    }

    fun selectAnswer(index: Int) {
        if (_selectedAnswerIndex.value == null) {
            _selectedAnswerIndex.value = index
            val levelId = (currentDestination.value as? TabDestination.ActiveQuiz)?.levelId ?: return
            val level = QuizData.levels.find { it.id == levelId } ?: return
            val currentQuestion = level.quizQuestions[currentQuestionIndex.value]
            if (index == currentQuestion.correctAnswerIndex) {
                _quizScore.value += 1
            }
            _showExplanation.value = true
        }
    }

    fun nextQuestion(levelId: Int) {
        val level = QuizData.levels.find { it.id == levelId } ?: return
        val nextIdx = _currentQuestionIndex.value + 1
        if (nextIdx < level.quizQuestions.size) {
            _currentQuestionIndex.value = nextIdx
            _selectedAnswerIndex.value = null
            _showExplanation.value = false
        } else {
            _quizFinished.value = true
            // Save completion status to Database
            viewModelScope.launch {
                repository.completeLevel(levelId, _quizScore.value, level.quizQuestions.size)
            }
        }
    }

    // --- Simulator Roleplay State (Didactic Conversation Simulator) ---
    private val _simulatorStage = MutableStateFlow(1)
    val simulatorStage = _simulatorStage.asStateFlow()

    private val _simulatorLogs = MutableStateFlow<List<DialogMessage>>(emptyList())
    val simulatorLogs = _simulatorLogs.asStateFlow()

    private val _simulatorFinished = MutableStateFlow(false)
    val simulatorFinished = _simulatorFinished.asStateFlow()

    init {
        resetSimulator()
    }

    fun resetSimulator() {
        _simulatorStage.value = 1
        _simulatorFinished.value = false
        _simulatorLogs.value = listOf(
            DialogMessage(
                "Tú (Maestro)",
                "¡Hola Lalo! Estuve conversando con tus papás y me contaron que te gusta mucho la naturaleza. Hoy quería contarte sobre algo grandioso.",
                false
            ),
            DialogMessage(
                "Lalo (Niño, 8 años)",
                "¡Hola maestro! Sí, a mí me encantan los animales y ver el cielo. ¡Mi primo dice que los astronautas viajan super alto para verlo!",
                true
            )
        )
    }

    fun advanceSimulator(optionSelected: Int) {
        val currentStageVal = _simulatorStage.value
        val logs = _simulatorLogs.value.toMutableList()

        when (currentStageVal) {
            1 -> {
                if (optionSelected == 1) {
                    logs.add(DialogMessage("Tú (Maestro)", "Lalo, ¿sabías que Dios creó todo ese hermoso cielo y que te ama infinitamente? Pero, Dios es sumamente limpio y Santo, y hay algo que nos aleja de Él: el pecado.", false))
                    logs.add(DialogMessage("Lalo (Niño, 8 años)", "¡Ay! ¿Qué es el pecado maestro? Yo juego todos los días y me porto excelente, creo que yo no tengo eso.", true))
                    _simulatorStage.value = 2
                } else {
                    logs.add(DialogMessage("Tú (Maestro)", "No hablemos de astronautas ahora, Lalo. Escucha: todos somos pecadores y necesitas saber de Dios.", false))
                    logs.add(DialogMessage("Lalo (Niño, 8 años)", "Mmm... bueno... es que los cohetes espaciales son divertidos... (Lalo se distrae un poco)", true))
                    // Give another chance / reinforce positive
                }
            }
            2 -> {
                if (optionSelected == 1) {
                    logs.add(DialogMessage("Tú (Maestro)", "El pecado es todo aquello que pensamos, decimos o hacemos que no le agrada a Dios, como mentir, pelear, o enojarnos con recelo. El pecado tiene un castigo, pero Dios diseñó un plan de rescate maravilloso para que no seamos separados.", false))
                    logs.add(DialogMessage("Lalo (Niño, 8 años)", "Mmm... yo a veces le miento a mi mami para que no me regañe... ¡No me gustaría que Dios se separe de mí! ¿Cuál es ese plan de rescate?", true))
                    _simulatorStage.value = 3
                } else {
                    logs.add(DialogMessage("Tú (Maestro)", "El pecado es ir al infierno. Si haces travesuras Dios te castigará duramente.", false))
                    logs.add(DialogMessage("Lalo (Niño, 8 años)", "¡Tengo miedo! No quiero hablar más de eso... (Lalo se asusta)", true))
                }
            }
            3 -> {
                if (optionSelected == 1) {
                    logs.add(DialogMessage("Tú (Maestro)", "Por eso envió a Jesús. Él es el Hijo de Dios perfecto y sin pecado, quien tomó voluntariamente nuestro castigo muriendo por nosotros en la cruz, fue sepultado y resucitó victorioso al tercer día para darnos vida gratis.", false))
                    logs.add(DialogMessage("Lalo (Niño, 8 años)", "¡Oh! ¡Jesús me salvó! ¿Cómo puedo recibir esa gran ayuda en mi corazón, maestro?", true))
                    _simulatorStage.value = 4
                } else {
                    logs.add(DialogMessage("Tú (Maestro)", "Tienes que intentar ser el mejor niño de la escuela dominical para que Jesús te perdone.", false))
                    logs.add(DialogMessage("Lalo (Niño, 8 años)", "Pero... a veces fallo... ¿entonces si me porto mal Cristo me dejará de amar? (Lalo se siente inseguro)", true))
                }
            }
            4 -> {
                if (optionSelected == 1) {
                    logs.add(DialogMessage("Tú (Maestro)", "Debes reconocer tu pecado, confiar en su sacrificio e invitarle de corazón a limpiar tu vida. ¿Te gustaría que hablemos con Dios ahora mismo?", false))
                    logs.add(DialogMessage("Lalo (Niño, 8 años)", "¡Sí quiero! Hagamos la oración. (Lalo confiesa arrepentido sus faltas y alegre recibe a Jesús como su Salvador personal)", true))
                    logs.add(DialogMessage("Tú (Maestro) [Seguridad]", "¡Qué bendición Lalo! Recuerda que Juan 1:12 promete que ahora eres parte de su familia y Hebreos 13:5b dice: 'Él nunca te dejará'.", false))
                    logs.add(DialogMessage("Lalo (Niño, 8 años)", "¡Qué felicidad! Soy un hijo de Dios. ¿Qué debo hacer para no olvidarme y conocerle mejor cada día?", true))
                    _simulatorStage.value = 5
                } else {
                    logs.add(DialogMessage("Tú (Maestro)", "Bien, solo dile a tus papás que te compren una Biblia grande y léela rápido.", false))
                    logs.add(DialogMessage("Lalo (Niño, 8 años)", "Es que es muy difícil leer libros gigantes yo solo... (Lalo se siente abrumado)", true))
                }
            }
            5 -> {
                if (optionSelected == 1) {
                    logs.add(DialogMessage("Tú (Maestro)", "Recuerda la palabra ALTO para crecer: Asiste a la iglesia, Lee la Biblia y ora, Testifica a otros compartiendo tu fe, y Obedece a Dios impulsado por su Espíritu. ¡Hagamos de esto una alegre aventura!", false))
                    logs.add(DialogMessage("Lalo (Niño, 8 años)", "¡Me encanta esa idea! Voy a crecer ALTO en Cristo como un árbol fuerte. ¡Le contaré a mi primo hoy mismo sobre Jesús!", true))
                    _simulatorFinished.value = true
                    viewModelScope.launch {
                        repository.completeLevel(6, 100, 100)
                    }
                } else {
                    logs.add(DialogMessage("Tú (Maestro)", "No te preocupes, con ir a la iglesia el domingo es suficiente. Puedes jugar el resto de días.", false))
                    logs.add(DialogMessage("Lalo (Niño, 8 años)", "Oh, pensé que podíamos leer historias bíblicas de superhéroes juntos... (Lalo se desmotiva un poco)", true))
                }
            }
        }
        _simulatorLogs.value = logs
    }

    // --- Guide Children DB Actions ---
    fun addChild(name: String, age: String, status: String, notes: String) {
        viewModelScope.launch {
            repository.insertChild(
                ChildToGuide(
                    name = name,
                    age = age,
                    status = status,
                    notes = notes
                )
            )
        }
    }

    fun removeChild(id: Int) {
        viewModelScope.launch {
            repository.deleteChild(id)
        }
    }
}

class MainViewModelFactory(private val repository: AppRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(MainViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return MainViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
