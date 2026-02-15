package demograph.storage.key

import kotlinx.serialization.KSerializer
import kotlinx.serialization.serializer

/**
 * A key for a [demograph.storage.DocStorage].
 */
data class DocKey<T>(override val name: String, override val serializer: KSerializer<T>) : Key<T>

/**
 * Creates a [DocKey] for type [T] with the given [name].
 */
inline fun <reified T> docKey(name: String) = DocKey(name, serializer<T>())
