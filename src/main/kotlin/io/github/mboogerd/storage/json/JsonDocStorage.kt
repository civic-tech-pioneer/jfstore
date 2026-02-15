package demograph.storage.json

import demograph.storage.DocStorage
import kotlinx.serialization.KSerializer
import kotlinx.serialization.json.Json

/**
 * A [DocStorage] implementation that persists data as JSON using [JsonDocStorageBackend].
 */
class JsonDocStorage<T>(
    private val jsonStorage: JsonDocStorageBackend,
    private val key: String,
    private val serializer: KSerializer<T>
) : DocStorage<T> {
    override fun write(value: T) {
        jsonStorage.write(key, Json.encodeToJsonElement(serializer, value))
    }

    override fun read(): T? =
        jsonStorage.read(key)?.let { Json.decodeFromJsonElement(serializer, it) }
}

