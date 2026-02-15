package demograph.storage

/**
 * A storage for a single document of type [T].
 */
interface DocStorage<T> {
    /**
     * Writes [value] to the storage, overwriting any existing value.
     */
    fun write(value: T)

    /**
     * Reads the current value from the storage, or null if it doesn't exist.
     */
    fun read(): T?
}