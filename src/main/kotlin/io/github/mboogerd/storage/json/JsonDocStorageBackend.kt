package demograph.storage.json

import kotlinx.serialization.json.JsonElement

/**
 * Low-level interface for storing and retrieving [kotlinx.serialization.json.JsonElement] documents.
 */
interface JsonDocStorageBackend {
    /**
     * Writes [value] to the document identified by [key].
     */
    fun write(key: String, value: JsonElement)

    /**
     * Reads the document identified by [key].
     */
    fun read(key: String): JsonElement?
}