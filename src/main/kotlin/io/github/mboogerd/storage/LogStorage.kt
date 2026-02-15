package demograph.storage

/**
 * An append-only log of objects of type [T].
 */
interface LogStorage<T> {
    /**
     * Appends [value] to the end of the log.
     */
    fun append(value: T)

    /**
     * Reads all items in the log as a sequence.
     */
    fun read(): Sequence<T>
}

