package cl.nexus.avian.domain.identify

/** Candidato de identificación (AVIAN 2.0 devolverá tres, con confianza). */
data class Candidate(val speciesId: Int, val confidence: Float)

/**
 * Contrato del motor de identificación. En AVIAN 2.0 se implementa con LiteRT
 * y un modelo de aves chilenas, sin tocar la interfaz de usuario.
 */
interface BirdIdentifier {
    val available: Boolean
    val statusMessage: String
    suspend fun identify(imageUri: String): List<Candidate>
}

/** AVIAN 1.0: sin reconocimiento. Nunca devuelve resultados simulados. */
object NoIdentifier : BirdIdentifier {
    override val available = false
    override val statusMessage = "El reconocimiento automático estará disponible en AVIAN 2.0."
    override suspend fun identify(imageUri: String): List<Candidate> = emptyList()
}
