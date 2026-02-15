package demograph.storage.json

import kotlinx.serialization.json.JsonElement
import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.CopyOnWriteArrayList

/**
 * An in-memory implementation of [JsonStorage] that is thread-safe.
 */
class InMemJsonStorage : JsonStorage {
    private val documents = ConcurrentHashMap<String, JsonElement>()
    private val logs = ConcurrentHashMap<String, CopyOnWriteArrayList<JsonElement>>()

    override fun append(key: String, value: JsonElement) {
        logs.computeIfAbsent(key) { CopyOnWriteArrayList() }.add(value)
    }

    override fun write(key: String, value: JsonElement) {
        documents[key] = value
    }

    override fun read(key: String): JsonElement? {
        return documents[key]
    }

    override fun readLog(key: String): Sequence<JsonElement> {
        return logs[key]?.asSequence() ?: emptySequence()
    }
}
