package com.example.data

data class LevelDetails(
    val id: Int,
    val title: String,
    val subtitle: String,
    val colorHex: String,
    val textColorHex: String,
    val description: String,
    val biblicalTruths: List<String>,
    val verseReference: String,
    val verseText: String,
    val unionPhrase: String,
    val contentSections: List<ContentSection>,
    val quizQuestions: List<Question>
)

data class ContentSection(
    val title: String,
    val body: String,
    val iconName: String = ""
)

data class Question(
    val id: Int,
    val text: String,
    val options: List<String>,
    val correctAnswerIndex: Int,
    val explanation: String
)

object QuizData {
    val levels = listOf(
        LevelDetails(
            id = 1,
            title = "Página Dorada",
            subtitle = "Quién es Dios",
            colorHex = "#FFD700", // Gold
            textColorHex = "#3E2723", // Dark Brown / Black
            description = "El color dorado nos recuerda al Cielo, un lugar hermoso preparado por Dios.",
            biblicalTruths = listOf(
                "Dios es el Creador: Él hizo todo el mundo, las estrellas, las montañas y te hizo a ti.",
                "Dios te AMA personalmente: Dios tiene un amor infinito por ti y quiere que seas su hijo.",
                "Dios es Santo: Él es puro, limpio, sin ningún pecado. En el Cielo no hay pecado, todo es perfecto."
            ),
            verseReference = "Juan 3:16a",
            verseText = "\"Porque de tal manera amó Dios al mundo, que ha dado a su Hijo unigénito, para que todo aquel que en él cree, no se pierda, mas tenga vida eterna.\"",
            unionPhrase = "Dios es santo y limpio, pero por eso hay algo que te mantiene separado de Él. Se llama el pecado.",
            contentSections = listOf(
                ContentSection("El Creador de Todo", "Explique al niño que Dios hizo todas las cosas visibles e invisibles. Dios es la fuente de la vida y diseñó nuestro cuerpo con amor.", "wb_sunny"),
                ContentSection("Un Amor Especial", "Comparta que el amor de Dios no depende de lo buenos que seamos; Dios nos ama porque es nuestro Creador y Padre tierno por excelencia.", "favorite"),
                ContentSection("La Santidad de Dios", "Explique que Santo significa absolutamente puro, perfecto, sin nada de maldad o egoísmo. Debido a que el Cielo es libre de pecado, Dios quiere prepararnos para estar allí.", "brightness_low")
            ),
            quizQuestions = listOf(
                Question(
                    1,
                    "¿Qué nos recuerda el color dorado en el Libro Sin Palabras?",
                    listOf("La riqueza terrenal", "El Cielo y la hermosa creación de Dios", "El sol de la tarde"),
                    1,
                    "El color dorado nos recuerda las bellezas del Cielo y el grandioso diseño del Dios Creador."
                ),
                Question(
                    2,
                    "¿Cuáles son las tres verdades principales sobre Dios en esta página?",
                    listOf("Es Poderoso, Enojado y Distante", "Es Creador, nos Ama personalmente y es Santo", "Es invisible, fuerte y castigador"),
                    1,
                    "El PDF enseña que Dios es Creador, nos Ama con amor infinito y es Santo (libre de pecado)."
                ),
                Question(
                    3,
                    "¿Cuál es el versículo bíblico clave de la Página Dorada?",
                    listOf("Hebreos 13:5b", "Romanos 3:23", "Juan 3:16a"),
                    2,
                    "Juan 3:16a es el versículo clave de amor para introducir la naturaleza de Dios."
                )
            )
        ),
        LevelDetails(
            id = 2,
            title = "Página Oscura",
            subtitle = "El Pecado y la Necesidad",
            colorHex = "#1D1D1D", // Dark Gray / Black
            textColorHex = "#FFFFFF",
            description = "La página oscura nos recuerda la triste realidad del pecado que nos separa de Dios.",
            biblicalTruths = listOf(
                "¿Qué es el pecado?: El pecado es todo lo que pensamos, decimos o hacemos que rompe la ley de Dios o le desagrada (ej: mentir, robar, desobedecer, orgullo).",
                "Nuestra naturaleza pecaminosa: Nacimos con un corazón que tiende a desobedecer (Romanos 3:23).",
                "La consecuencia del pecado: El pecado tiene un costo que es la muerte y la separación eterna de Dios en un lugar de sufrimiento."
            ),
            verseReference = "Romanos 3:23",
            verseText = "\"Por cuanto todos pecaron, y están destituidos de la gloria de Dios...\"",
            unionPhrase = "El pecado nos aleja de Dios, pero Dios tiene un plan maravilloso para que tú y yo no tengamos que ser castigados por nuestros pecados.",
            contentSections = listOf(
                ContentSection("Definición de Pecado", "Siempre use ejemplos claros para los niños: desobedecer a mamá, decir mentiras cotidianas, empujar a un amigo enojado o pensar cosas con recelo.", "cancel"),
                ContentSection("¿De dónde viene?", "Explique que todos nacemos con esta inclinación o 'mancha' en nuestro corazón. No es que seamos malos absolutos, sino que nuestro corazón necesita ser limpiado.", "sentiment_very_dissatisfied"),
                ContentSection("El Castigo Justo", "Dios es un juez justo y no puede ignorar el pecado. Sin embargo, su justicia demanda un pago que nosotros mismos no podemos saldar.", "gavel")
            ),
            quizQuestions = listOf(
                Question(
                    1,
                    "¿Cómo definimos el pecado de manera fácil para un niño?",
                    listOf("Toda acción aburrida", "Cualquier pensamiento, palabra o acción que desobedece o desagrada a Dios", "Cometer errores en la escuela"),
                    1,
                    "El pecado es definible para los niños como cualquier pensamiento, palabra o acción contraria a lo que agrada a Dios."
                ),
                Question(
                    2,
                    "¿Qué versículo resume que nadie está libre de pecado?",
                    listOf("Juan 1:12", "Efesios 2:8", "Romanos 3:23"),
                    2,
                    "Romanos 3:23 nos enseña que todos pecaron y están destituidos de la gloria de Dios."
                ),
                Question(
                    3,
                    "¿Cuál es el castigo o consecuencia justa por el pecado?",
                    listOf("Estar separados de Dios para siempre", "Hacer tareas extras", "No tener regalos en Navidad"),
                    0,
                    "La gravedad del pecado radica en que nos separa espiritualmente y para siempre de nuestro Creador Santo."
                )
            )
        ),
        LevelDetails(
            id = 3,
            title = "Página Roja",
            subtitle = "El Camino y la Solución",
            colorHex = "#DC143C", // Crimson Red
            textColorHex = "#FFFFFF",
            description = "El color rojo representa la preciosa sangre de Cristo que fue derramada por amor a nosotros.",
            biblicalTruths = listOf(
                "Quién es Jesús: Él es el Hijo de Dios perfecto (completamente sin pecado, divino y amoroso).",
                "Su Gran Sacrificio: Tomó nuestro castigo voluntariamente en la cruz y derramó su sangre pura para pagar nuestra deuda.",
                "La Resurrección Victoriosa: Murió y fue sepultado, pero ¡resucitó al tercer día! Hoy vive y tiene poder para perdonar."
            ),
            verseReference = "1 Corintios 15:3b-4",
            verseText = "\"...que Cristo murió por nuestros pecados, conforme a las Escrituras; y que fue sepultado, y que resucitó al tercer día, conforme a las Escrituras.\"",
            unionPhrase = "Y ahora, gracias a lo que el Señor Jesús hizo por ti en la cruz, puedes recibir el perdón completo de tus pecados.",
            contentSections = listOf(
                ContentSection("El Sustituto Perfecto", "Cristo, siendo santo, ocupó el lugar del pecador en la cruz. Él recibió la ira y el castigo de Dios para que nosotros recibiéramos perdón gratis.", "volunteer_activism"),
                ContentSection("La importancia de la Sangre", "Hebreos enseña que sin derramamiento de sangre no hay perdón. La sangre de Cristo es la que efectivamente lava y limpia los pecados del corazón.", "opacity"),
                ContentSection("¡Él está Vivo!", "La historia de Jesús no termina con lágrimas en una cruz; Él venció a la muerte y resucitó victorioso. Ofrece un Salvador vivo y fuerte que escucha hoy.", "wb_incandescent")
            ),
            quizQuestions = listOf(
                Question(
                    1,
                    "¿Por qué Jesús es el único calificado para pagar por nuestros pecados?",
                    listOf("Porque era muy fuerte y sabio", "Porque es el Hijo de Dios y vivió una vida perfecta libre de pecado", "Porque tenía muchos discípulos que le ayudaban"),
                    1,
                    "Al ser perfecto y sin pecado (Hijo de Dios), pudo ofrecerse como el sustituto ideal para pagar la condena de otros."
                ),
                Question(
                    2,
                    "¿Qué evento histórico demuestra que Jesús venció la muerte y tiene poder para salvar?",
                    listOf("La Resurrección al tercer día", "El bautismo en el Jordán", "La multiplicación de los panes"),
                    0,
                    "Su gloriosa resurrección testifica del éxito de su sacrificio y de que vive eternamente."
                ),
                Question(
                    3,
                    "¿Cuál es la cita bíblica donde Pablo resume el evangelio (Su muerte, sepultura y resurrección)?",
                    listOf("Gálatas 5:22", "1 Corintios 15:3b-4", "Juan 14:6"),
                    1,
                    "1 Corintios 15:3b-4 detalla que Cristo murió conforme a las Escrituras, fue sepultado y resucitó al tercer día."
                )
            )
        ),
        LevelDetails(
            id = 4,
            title = "Página Limpia",
            subtitle = "Recibir a Cristo y Seguridad",
            colorHex = "#F5F5F5", // Clean Off-White
            textColorHex = "#212121",
            description = "La página limpia representa un corazón perdonado, lavado y adoptado como hijo de Dios.",
            biblicalTruths = listOf(
                "La Invitación: Recibir a Jesús significa creer y confiar en Él de corazón, rindiéndole la vida.",
                "Adopción Divina: Juan 1:12 promete que todo el que le recibe es hecho oficialmente un hijo de Dios.",
                "Seguridad Eterna: Dios promete que nunca nos abandonará. Tu salvación no depende de tus emociones humanas fluctuating, sino de la fiel promesa de Dios."
            ),
            verseReference = "Juan 1:12",
            verseText = "\"Mas a todos los que le recibieron, a los que creen en su nombre, les dio potestad de ser hechos hijos de Dios.\"",
            unionPhrase = "¡Ahora que eres un hijo de Dios! Él desea que le conozcas mejor y crezcas en su amor.",
            contentSections = listOf(
                ContentSection("El Acto de Fe", "Recibir a Jesús no es solo ir a la iglesia; es una decisión personal de abrir el corazón, arrepentirse del pecado y pedirle que tome el control.", "vpn_key"),
                ContentSection("Cómo guiar en Oración", "La oración del niño debe brotar de su sincero entendimiento: 1. Confesar pecado, 2. Agradecer y creer en Jesús, 3. Pedir perdón e invitarle de forma personal.", "record_voice_over"),
                ContentSection("La Seguridad usando los Dedos", "El PDF enseña a usar los dedos de la mano para recordar Hebreos 13:5b: 'Jesús... nunca... me... dejará'. ¡Es una hermosa ayuda pedagógica para niños!", "pan_tool")
            ),
            quizQuestions = listOf(
                Question(
                    1,
                    "¿Qué significa 'recibir' a Jesucristo según Juan 1:12?",
                    listOf("Comprar un regalo", "Creer en su nombre de corazón y rendirle la confianza de la salvación", "Aprenderse de memoria la Biblia"),
                    1,
                    "Significa depositar tu fe y confianza en lo que Él hizo por ti, recibiendo activamente su perdón y señorío."
                ),
                Question(
                    2,
                    "¿Cuáles son los pasos clave de la oración que guías en un niño?",
                    listOf("Pedir por salud, juguetes y buenas calificaciones", "Reconocer pecado, creer en el sacrificio de Jesús y pedirle perdón e ingreso a la vida", "Repetir palabras difíciles sin entender"),
                    1,
                    "La oración debe ser consciente, reconociendo pecado, confiando en Jesús y rindiendo el corazón."
                ),
                Question(
                    3,
                    "¿Qué hermosa ilustración de Hebreos 13:5b enseña el PDF para dar seguridad de salvación?",
                    listOf("Hacer un dibujo con lápiz de colores", "La técnica de los dedos: 'Él... nunca... te... dejará'", "Cantar una canción infantil"),
                    1,
                    "La técnica de contar los cinco dedos ayuda magnifícamente a los niños a retener la infalible promesa: 'Él nunca te dejará'."
                )
            )
        ),
        LevelDetails(
            id = 5,
            title = "Página Verde",
            subtitle = "Crecimiento Espiritual ALTO",
            colorHex = "#2E7D32", // Forest Green
            textColorHex = "#FFFFFF",
            description = "El color verde representa el crecimiento espiritual, igual que crecen el césped y los árboles.",
            biblicalTruths = listOf(
                "El Crecimiento Espiritual: Significa crecer en gracia y conocer más de Jesús de manera interactiva (2 Pedro 3:18).",
                "Las Letras de ALTO para el niño:",
                "  • A - Asiste a la Iglesia y escuela dominical.",
                "  • L - Lee la Biblia y ORA cada día (hazlo un hábito cariñoso).",
                "  • T - Testifica (cuenta a otros lo que hizo Jesús por ti).",
                "  • O - Obedece la Palabra de Dios bajo la guía del Espíritu Santo.",
                "La Confesión diaria de pecados (1 Juan 1:9): Si fallamos, Dios nos limpia cuando se lo confesamos arrepentidos."
            ),
            verseReference = "2 Pedro 3:18",
            verseText = "\"Antes bien, creced en la gracia y el conocimiento de nuestro Señor y Salvador Jesucristo. A él sea gloria ahora y hasta el día de la eternidad.\"",
            unionPhrase = "¡Felicidades! Has completado el Libro Sin Palabras. Ahora estás listo para guiar a los niños hacia Cristo.",
            contentSections = listOf(
                ContentSection("Asiste (A)", "Anime al niño a reunirse con otros cristianos en la iglesia infantil para adorar y aprender activamente en comunidad.", "church"),
                ContentSection("Lee & Ora (L)", "Sugiérale leer porciones sencillas, como el hermoso Evangelio de Marcos, y hablar con su Padre Dios en confianza todos los días.", "auto_stories"),
                ContentSection("Testifica & Obedece (T - O)", "Testificar es dar testimonio; obedecer es buscar vivir conforme a Su estándar de amor. El Espíritu Santo le empoderará con paz para lograrlo.", "campaign"),
                ContentSection("El Antibiótico: Confesión", "Explique que los hijos de Dios aún pueden cometer faltas. 1 Juan 1:9 enseña que la confesión sincera restaura instantáneamente la comunión familiar con Dios.", "healing")
            ),
            quizQuestions = listOf(
                Question(
                    1,
                    "¿Qué significa la palabra ALTO en el crecimiento espiritual del niño?",
                    listOf("Asiste, Lee/ora, Testifica, Obedece", "Aprende, Llora, Tiembla, Opina", "Ama, Limpia, Trabaja, Observa"),
                    0,
                    "El acrónimo excelente de crecimiento enseñado es: Asistir, Leer y orar, Testificar, y Obedecer."
                ),
                Question(
                    2,
                    "Si un niño que ya recibió a Cristo vuelve a pecar en la semana, ¿qué debe hacer según el PDF?",
                    listOf("Pensar que ya no es hijo de Dios", "Esconderse y no orar", "Confesarlo sinceramente a Dios para recuperar la comunión (1 Juan 1:9)"),
                    2,
                    "No pierde su salvación de hijo, pero debe confesar su error a Dios para que limpie su comunión familiar (1 Juan 1:9)."
                ),
                Question(
                    3,
                    "¿Con qué libro de la Biblia se aconseja invitar al niño a iniciar su lectura diaria?",
                    listOf("El Apocalipsis", "El Evangelio de Marcos", "El libro de Levítico"),
                    1,
                    "El Evangelio de Marcos es el más dinámico, narrativo y recomendado para el inicio de los niños."
                )
            )
        )
    )
}
