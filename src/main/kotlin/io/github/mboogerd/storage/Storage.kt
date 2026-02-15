package demograph.storage

import demograph.storage.key.DocKey
import demograph.storage.key.LogKey

/**
 * Main entry point for the storage system.
 *
 * Provides access to typed [DocStorage] and [LogStorage] instances identified by keys.
 * Supports hierarchical namespacing via [subStorage].
 */
interface Storage {
    /**
     * Returns a [DocStorage] for the given [key].
     */
    fun <T> docStorage(key: DocKey<T>): DocStorage<T>

    /**
     * Returns a [LogStorage] for the given [key].
     */
    fun <T> logStorage(key: LogKey<T>): LogStorage<T>

    /**
     * Returns a new [Storage] instance where all keys are prefixed with [name].
     */
    fun subStorage(name: String): Storage
}
