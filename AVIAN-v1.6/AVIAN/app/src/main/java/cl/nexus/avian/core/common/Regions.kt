package cl.nexus.avian.core.common

/**
 * Zonas del país para filtrar la enciclopedia. Es una guía basada en la distribución general
 * de cada especie; conviene contrastarla con guías de campo y registros locales.
 */
val ARAUCANIA_IDS: Set<Int> = setOf(1, 2, 4, 7, 8, 9, 10, 11, 12, 15, 17, 18, 19, 20, 22) +
    (23..50).toSet() + setOf(60, 65, 74) +
    setOf(78, 83, 87, 88, 89, 90, 91, 93, 94, 95, 96, 97, 98, 99, 100, 101, 102, 105, 106, 107, 108, 109, 110, 111, 112)

val ZONES: Map<String, Set<Int>> = linkedMapOf(
    "Norte" to setOf(3, 5, 6, 14, 16, 51, 52, 53, 54, 55, 56, 57, 58, 66, 67, 73, 79, 80, 81, 82, 84, 99),
    "Araucanía" to ARAUCANIA_IDS,
    "Austral" to setOf(2, 4, 13, 14, 69, 70, 71, 72, 78, 83, 85, 86, 102, 103, 104, 105, 106),
    "Isla de Pascua" to setOf(77)
)
