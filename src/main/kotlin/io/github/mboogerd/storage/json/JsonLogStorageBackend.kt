package demograph.storage.json

import kotlinx.serialization.json.JsonElement

/**
 * Low-level interface for storing and retrieving [kotlinx.serialization.json.JsonElement] logs.
 */
interface JsonLogStorageBackend {
    /**
     * Appends [value] to the log identified by [key].
     */
    fun append(key: String, value: JsonElement)

    /**
     * Reads the log identified by [key].
     */
    fun readLog(key: String): Sequence<JsonElement>
}