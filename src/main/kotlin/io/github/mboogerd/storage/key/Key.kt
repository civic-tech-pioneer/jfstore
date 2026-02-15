package demograph.storage.key

import kotlinx.serialization.KSerializer

/**
 * A key for identifying a storage location, carrying type information via [serializer].
 */
interface Key<T> {
    /**
     * The unique name of the key.
     */
    val name: String

    /**
     * The serializer used to convert between [T] and its stored representation.
     */
    val serializer: KSerializer<T>
}