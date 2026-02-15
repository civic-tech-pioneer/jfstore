package demograph.storage.key

import kotlinx.serialization.KSerializer
import kotlinx.serialization.serializer

/**
 * A key for a [demograph.storage.LogStorage].
 */
data class LogKey<T>(override val name: String, override val serializer: KSerializer<T>) : Key<T>

/**
 * Creates a [LogKey] for type [T] with the given [name].
 */
inline fun <reified T> logKey(name: String) = LogKey(name, serializer<T>())
