package com.example.triviamaster.model

/**
 * [MVC - MODEL]
 * Repository providing the trivia questions with anti-repetition logic.
 */
object QuestionRepository {
    private val shownQuestionIds = mutableSetOf<Int>()

    private val allQuestions = listOf(
        // HISTORIA (20)
        // Fáciles (7)
        Question(1, "Historia", Difficulty.EASY, "¿En qué año comenzó la Segunda Guerra Mundial?", listOf("1914", "1939", "1945", "1929"), 1),
        Question(2, "Historia", Difficulty.EASY, "¿Quién fue el primer presidente de los EE.UU.?", listOf("Abraham Lincoln", "Thomas Jefferson", "George Washington", "John Adams"), 2),
        Question(3, "Historia", Difficulty.EASY, "¿Qué civilización construyó las pirámides de Giza?", listOf("Maya", "Inca", "Egipcia", "Griega"), 2),
        Question(4, "Historia", Difficulty.EASY, "¿En qué año llegó el hombre a la Luna?", listOf("1969", "1959", "1979", "1965"), 0),
        Question(5, "Historia", Difficulty.EASY, "¿Quién fue conocido como 'El Libertador'?", listOf("San Martín", "Simón Bolívar", "O'Higgins", "Hidalgo"), 1),
        Question(6, "Historia", Difficulty.EASY, "¿Qué país regaló la Estatua de la Libertad a EE.UU.?", listOf("España", "Reino Unido", "Francia", "Alemania"), 2),
        Question(7, "Historia", Difficulty.EASY, "¿En qué país se originó la Revolución Industrial?", listOf("Francia", "EE.UU.", "Gran Bretaña", "Italia"), 2),
        // Medias (7)
        Question(8, "Historia", Difficulty.MEDIUM, "¿Qué emperador romano legalizó el cristianismo?", listOf("Julio César", "Nerón", "Augusto", "Constantino"), 3),
        Question(9, "Historia", Difficulty.MEDIUM, "¿En qué año cayó el Muro de Berlín?", listOf("1987", "1989", "1991", "1985"), 1),
        Question(10, "Historia", Difficulty.MEDIUM, "¿Quién fue el último zar de Rusia?", listOf("Iván el Terrible", "Pedro el Grande", "Nicolás II", "Alejandro II"), 2),
        Question(11, "Historia", Difficulty.MEDIUM, "¿Qué ciudad fue la capital del Imperio Bizantino?", listOf("Roma", "Atenas", "Constantinopla", "Alejandría"), 2),
        Question(12, "Historia", Difficulty.MEDIUM, "¿Quién escribió el 'Manifiesto Comunista' con Engels?", listOf("Stalin", "Lenin", "Karl Marx", "Trotsky"), 2),
        Question(13, "Historia", Difficulty.MEDIUM, "¿Qué reina financió el viaje de Colón en 1492?", listOf("Isabel la Católica", "Victoria I", "María Estuardo", "Isabel II"), 0),
        Question(14, "Historia", Difficulty.MEDIUM, "¿Qué conflicto duró de 1955 a 1975?", listOf("Guerra de Corea", "Guerra del Golfo", "Guerra de Vietnam", "Guerra Fría"), 2),
        // Difíciles (6)
        Question(15, "Historia", Difficulty.HARD, "¿En qué año se firmó la Carta Magna?", listOf("1215", "1066", "1492", "1348"), 0),
        Question(16, "Historia", Difficulty.HARD, "¿Quién fue el faraón que intentó imponer el monoteísmo (Atón)?", listOf("Tutankamón", "Ramsés II", "Akenatón", "Seti I"), 2),
        Question(17, "Historia", Difficulty.HARD, "¿Qué batalla puso fin a las guerras napoleónicas?", listOf("Austerlitz", "Waterloo", "Trafalgar", "Leipzig"), 1),
        Question(18, "Historia", Difficulty.HARD, "¿En qué año ocurrió la masacre de la Plaza de Tiananmén?", listOf("1985", "1989", "1991", "1979"), 1),
        Question(19, "Historia", Difficulty.HARD, "¿Qué tratado puso fin formalmente a la Primera Guerra Mundial?", listOf("Trianon", "Utrecht", "Versalles", "Sèvres"), 2),
        Question(20, "Historia", Difficulty.HARD, "¿Quién fue el líder de los jacobinos durante la Revolución Francesa?", listOf("Danton", "Marat", "Robespierre", "Mirabeau"), 2),

        // CIENCIA (20)
        // Fáciles (7)
        Question(21, "Ciencia", Difficulty.EASY, "¿Cuál es el elemento más abundante en el universo?", listOf("Oxígeno", "Carbono", "Hidrógeno", "Helio"), 2),
        Question(22, "Ciencia", Difficulty.EASY, "¿Qué planeta es el 'Planeta Rojo'?", listOf("Venus", "Júpiter", "Marte", "Saturno"), 2),
        Question(23, "Ciencia", Difficulty.EASY, "¿Cuál es la velocidad de la luz aprox.?", listOf("300,000 km/s", "150,000 km/s", "500,000 km/s", "1,000,000 km/s"), 0),
        Question(24, "Ciencia", Difficulty.EASY, "¿Cuál es el órgano más grande del cuerpo?", listOf("Corazón", "Hígado", "Cerebro", "Piel"), 3),
        Question(25, "Ciencia", Difficulty.EASY, "¿Qué gas necesitamos para respirar?", listOf("Nitrógeno", "CO2", "Oxígeno", "Argón"), 2),
        Question(26, "Ciencia", Difficulty.EASY, "¿Cuántos huesos tiene un adulto humano aprox.?", listOf("150", "300", "206", "250"), 2),
        Question(27, "Ciencia", Difficulty.EASY, "¿Qué fuerza nos mantiene unidos a la Tierra?", listOf("Magnetismo", "Gravedad", "Fricción", "Inercia"), 1),
        // Medias (7)
        Question(28, "Ciencia", Difficulty.MEDIUM, "¿Qué científico propuso la Teoría de la Relatividad?", listOf("Newton", "Tesla", "Einstein", "Hawking"), 2),
        Question(29, "Ciencia", Difficulty.MEDIUM, "¿Cuál es el símbolo químico del oro?", listOf("Ag", "Fe", "Au", "Pb"), 2),
        Question(30, "Ciencia", Difficulty.MEDIUM, "¿Qué parte de la célula contiene el material genético?", listOf("Citoplasma", "Ribosoma", "Núcleo", "Mitocondria"), 2),
        Question(31, "Ciencia", Difficulty.MEDIUM, "¿Cómo se llama el proceso de conversión de luz en energía de las plantas?", listOf("Respiración", "Fotosíntesis", "Fermentación", "Osmosis"), 1),
        Question(32, "Ciencia", Difficulty.MEDIUM, "¿Cuál es el punto de ebullición del agua al nivel del mar?", listOf("90°C", "100°C", "110°C", "120°C"), 1),
        Question(33, "Ciencia", Difficulty.MEDIUM, "¿Qué tipo de animal es una ballena?", listOf("Pez", "Reptil", "Mamífero", "Anfibio"), 2),
        Question(34, "Ciencia", Difficulty.MEDIUM, "¿Cuál es el planeta más grande del sistema solar?", listOf("Saturno", "Neptuno", "Júpiter", "Urano"), 2),
        // Difíciles (6)
        Question(35, "Ciencia", Difficulty.HARD, "¿Cuál es el metal que es líquido a temperatura ambiente?", listOf("Plata", "Mercurio", "Potasio", "Sodio"), 1),
        Question(36, "Ciencia", Difficulty.HARD, "¿Quién descubrió la penicilina?", listOf("Marie Curie", "Louis Pasteur", "Alexander Fleming", "Gregor Mendel"), 2),
        Question(37, "Ciencia", Difficulty.HARD, "¿Qué partícula tiene carga eléctrica negativa?", listOf("Protón", "Neutrón", "Electrón", "Positrón"), 2),
        Question(38, "Ciencia", Difficulty.HARD, "¿Cuál es la unidad básica de la herencia?", listOf("Proteína", "Gen", "Cromosoma", "Nucleótido"), 1),
        Question(39, "Ciencia", Difficulty.HARD, "¿Quién es el padre de la genética?", listOf("Darwin", "Lamarck", "Mendel", "Watson"), 2),
        Question(40, "Ciencia", Difficulty.HARD, "¿Qué elemento tiene el número atómico 1?", listOf("Helio", "Oxígeno", "Hidrógeno", "Carbono"), 2),

        // LITERATURA (20)
        // Fáciles (7)
        Question(41, "Literatura", Difficulty.EASY, "¿Quién escribió 'Don Quijote'?", listOf("Cervantes", "García Márquez", "Lorca", "Neruda"), 0),
        Question(42, "Literatura", Difficulty.EASY, "¿Quién escribió 'Romeo y Julieta'?", listOf("Dickens", "Shakespeare", "Austen", "Twain"), 1),
        Question(43, "Literatura", Difficulty.EASY, "¿Cuál es el autor de 'Cien años de soledad'?", listOf("Vargas Llosa", "García Márquez", "Allende", "Borges"), 1),
        Question(44, "Literatura", Difficulty.EASY, "¿Qué autor escribió 'La Odisea'?", listOf("Sófocles", "Eurípides", "Homero", "Platón"), 2),
        Question(45, "Literatura", Difficulty.EASY, "¿Cómo se llama el protagonista de 'El Principito'?", listOf("El Rey", "El Zorro", "El Principito", "El Piloto"), 2),
        Question(46, "Literatura", Difficulty.EASY, "¿Qué niña viaja al País de las Maravillas?", listOf("Dorothy", "Wendy", "Alicia", "Heidi"), 2),
        Question(47, "Literatura", Difficulty.EASY, "¿Quién es el autor de 'Harry Potter'?", listOf("Stephen King", "J.K. Rowling", "Tolkien", "C.S. Lewis"), 1),
        // Medias (7)
        Question(48, "Literatura", Difficulty.MEDIUM, "¿Quién escribió 'Crónica de una muerte anunciada'?", listOf("Borges", "García Márquez", "Cortázar", "Rulfo"), 1),
        Question(49, "Literatura", Difficulty.MEDIUM, "¿Qué obra narra el viaje de Dante por el Infierno?", listOf("La Ilíada", "Eneida", "La Divina Comedia", "Fausto"), 2),
        Question(50, "Literatura", Difficulty.MEDIUM, "¿Quién escribió 'Orgullo y Prejuicio'?", listOf("Charlotte Brontë", "Emily Brontë", "Jane Austen", "Virginia Woolf"), 2),
        Question(51, "Literatura", Difficulty.MEDIUM, "¿A qué movimiento literario pertenecía Gustavo Adolfo Bécquer?", listOf("Realismo", "Barroco", "Romanticismo", "Modernismo"), 2),
        Question(52, "Literatura", Difficulty.MEDIUM, "¿Quién es el autor de 'Moby Dick'?", listOf("Jack London", "Herman Melville", "Mark Twain", "Edgar Allan Poe"), 1),
        Question(53, "Literatura", Difficulty.MEDIUM, "¿Qué autor escribió 'La metamorfosis'?", listOf("James Joyce", "Virginia Woolf", "Franz Kafka", "Marcel Proust"), 2),
        Question(54, "Literatura", Difficulty.MEDIUM, "¿Quién escribió 'Los miserables'?", listOf("Zola", "Balzac", "Victor Hugo", "Flaubert"), 2),
        // Difíciles (6)
        Question(55, "Literatura", Difficulty.HARD, "¿Quién es el autor de 'Rayuela'?", listOf("Rulfo", "Fuentes", "Julio Cortázar", "Onetti"), 2),
        Question(56, "Literatura", Difficulty.HARD, "¿En qué siglo se publicó la primera parte del Quijote?", listOf("XV", "XVI", "XVII", "XVIII"), 2),
        Question(57, "Literatura", Difficulty.HARD, "¿Quién escribió 'Ulysses'?", listOf("Samuel Beckett", "Oscar Wilde", "James Joyce", "W.B. Yeats"), 2),
        Question(58, "Literatura", Difficulty.HARD, "¿Qué autor ruso escribió 'Crimen y castigo'?", listOf("Tolstoi", "Chejov", "Dostoievski", "Gogol"), 2),
        Question(59, "Literatura", Difficulty.HARD, "¿Quién es la autora de 'Frankenstein'?", listOf("Jane Austen", "Mary Shelley", "George Eliot", "Mary Wollstonecraft"), 1),
        Question(60, "Literatura", Difficulty.HARD, "¿Quién escribió el poema épico 'El paraíso perdido'?", listOf("Dante", "John Milton", "Blake", "Spenser"), 1),

        // DEPORTES (20)
        // Fáciles (7)
        Question(61, "Deportes", Difficulty.EASY, "¿Cuántos jugadores tiene un equipo de fútbol en el campo?", listOf("10", "12", "11", "9"), 2),
        Question(62, "Deportes", Difficulty.EASY, "¿En qué deporte se usa un 'puck'?", listOf("Béisbol", "Hockey sobre hielo", "Lacrosse", "Rugby"), 1),
        Question(63, "Deportes", Difficulty.EASY, "¿Quién ha ganado más Balones de Oro?", listOf("CR7", "Lionel Messi", "Pelé", "Maradona"), 1),
        Question(64, "Deportes", Difficulty.EASY, "¿Cuál es la distancia de un maratón?", listOf("42.195 km", "21.097 km", "10 km", "50 km"), 0),
        Question(65, "Deportes", Difficulty.EASY, "¿En qué país se originaron los J.J.O.O.?", listOf("Italia", "Francia", "Grecia", "China"), 2),
        Question(66, "Deportes", Difficulty.EASY, "¿Cómo se llama el trofeo del campeonato de la NBA?", listOf("Larry O'Brien", "Stanley Cup", "Vince Lombardi", "Copa Davis"), 0),
        Question(67, "Deportes", Difficulty.EASY, "¿Qué color de maillot lleva el líder del Tour de Francia?", listOf("Verde", "Blanco", "Amarillo", "Rojo"), 2),
        // Medias (7)
        Question(68, "Deportes", Difficulty.MEDIUM, "¿Qué selección ganó el Mundial de Fútbol de 2010?", listOf("Holanda", "Alemania", "España", "Brasil"), 2),
        Question(69, "Deportes", Difficulty.MEDIUM, "¿Quién es el máximo ganador de Grand Slams masculinos?", listOf("Federer", "Nadal", "Djokovic", "Sampras"), 2),
        Question(70, "Deportes", Difficulty.MEDIUM, "¿En qué deporte destacó Michael Phelps?", listOf("Atletismo", "Natación", "Ciclismo", "Remo"), 1),
        Question(71, "Deportes", Difficulty.MEDIUM, "¿Cómo se llama el estadio del Real Madrid?", listOf("Camp Nou", "Wanda Metropolitano", "Santiago Bernabéu", "Mestalla"), 2),
        Question(72, "Deportes", Difficulty.MEDIUM, "¿Cuántos tiempos tiene un partido de baloncesto NBA?", listOf("2", "4", "3", "1"), 1),
        Question(73, "Deportes", Difficulty.MEDIUM, "¿En qué ciudad se celebraron los J.J.O.O. de 1992?", listOf("Madrid", "Sevilla", "Barcelona", "Bilbao"), 2),
        Question(74, "Deportes", Difficulty.MEDIUM, "¿Quién es conocido como 'The Greatest' en boxeo?", listOf("Mike Tyson", "Evander Holyfield", "Muhammad Ali", "Joe Frazier"), 2),
        // Difíciles (6)
        Question(75, "Deportes", Difficulty.HARD, "¿Quién tiene el récord mundial de 100 metros lisos?", listOf("Yohan Blake", "Tyson Gay", "Usain Bolt", "Asafa Powell"), 2),
        Question(76, "Deportes", Difficulty.HARD, "¿Qué país ha ganado más Copas del Mundo de fútbol?", listOf("Alemania", "Italia", "Brasil", "Argentina"), 2),
        Question(77, "Deportes", Difficulty.HARD, "¿En qué año se celebraron los primeros J.J.O.O. modernos?", listOf("1892", "1900", "1896", "1904"), 2),
        Question(78, "Deportes", Difficulty.HARD, "¿Qué equipo ganó la primera Super Bowl?", listOf("Packers", "Chiefs", "Cowboys", "Steelers"), 0),
        Question(79, "Deportes", Difficulty.HARD, "¿Cuál es el máximo puntaje posible en una partida de bolos?", listOf("200", "250", "300", "400"), 2),
        Question(80, "Deportes", Difficulty.HARD, "¿Quién fue el primer ciclista en ganar 5 Tours de Francia?", listOf("Merckx", "Anquetil", "Induráin", "Hinault"), 1)
    )

    fun getQuestionsByCategory(category: String, amount: Int = 10, difficulty: Difficulty? = null): List<Question> {
        var filtered = allQuestions.filter { it.category == category && !shownQuestionIds.contains(it.id) }
        
        if (difficulty != null) {
            filtered = filtered.filter { it.difficulty == difficulty }
        }

        if (filtered.size < amount) {
            // Soft reset for the specific criteria if not enough remaining
            val criteriaQuestions = allQuestions.filter { it.category == category && (difficulty == null || it.difficulty == difficulty) }
            shownQuestionIds.removeAll(criteriaQuestions.map { it.id }.toSet())
            filtered = criteriaQuestions
        }

        val result = filtered.shuffled().take(amount)
        shownQuestionIds.addAll(result.map { it.id })
        return result
    }

    fun getRandomQuestions(amount: Int = 10, difficulty: Difficulty? = null): List<Question> {
        var filtered = allQuestions.filter { !shownQuestionIds.contains(it.id) }
        
        if (difficulty != null) {
            filtered = filtered.filter { it.difficulty == difficulty }
        }

        if (filtered.size < amount) {
            // Global soft reset or reset for difficulty
            val criteriaQuestions = allQuestions.filter { difficulty == null || it.difficulty == difficulty }
            shownQuestionIds.removeAll(criteriaQuestions.map { it.id }.toSet())
            filtered = criteriaQuestions
        }

        val result = filtered.shuffled().take(amount)
        shownQuestionIds.addAll(result.map { it.id })
        return result
    }

    fun resetShownQuestions() {
        shownQuestionIds.clear()
    }

    fun getRemainingCount(category: String): Int {
        return allQuestions.count { it.category == category && !shownQuestionIds.contains(it.id) }
    }
}
