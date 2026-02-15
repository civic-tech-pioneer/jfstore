package demograph.storage.json

import demograph.storage.LogStorage
import kotlinx.serialization.KSerializer
import kotlinx.serialization.json.Json

/**
 * A [LogStorage] implementation that persists data as JSON lines using [JsonLogStorageBackend].
 */
class JsonLogStorage<T>(
    private val jsonStorage: JsonLogStorageBackend,
    private val key: String,
    private val serializer: KSerializer<T>
) : LogStorage<T> {
    override fun append(value: T) {
        jsonStorage.append(key, Json.encodeToJsonElement(serializer, value))
    }

    override fun read(): Sequence<T> =
        jsonStorage.readLog(key).map { Json.decodeFromJsonElement(serializer, it) }
}