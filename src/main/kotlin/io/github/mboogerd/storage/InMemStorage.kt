package demograph.storage

import demograph.storage.key.DocKey
import demograph.storage.key.LogKey
import demograph.storage.memory.InMemDocStorage
import demograph.storage.memory.InMemLogStorage
import java.util.concurrent.ConcurrentHashMap

/**
 * A high-performance, thread-safe in-memory implementation of [Storage].
 *
 * Data is not persisted to disk and will be lost when the process terminates.
 */
class InMemStorage(
    private val prefix: String = "",
    private val docs: MutableMap<String, InMemDocStorage<*>> = ConcurrentHashMap(),
    private val logs: MutableMap<String, InMemLogStorage<*>> = ConcurrentHashMap()
) : Storage {

    private fun fullKey(name: String): String {
        return if (prefix.isEmpty()) name else "$prefix.$name"
    }

    override fun <T> docStorage(key: DocKey<T>): DocStorage<T> {
        val fKey = fullKey(key.name)
        return docs.computeIfAbsent(fKey) { InMemDocStorage<T>() } as DocStorage<T>
    }

    override fun <T> logStorage(key: LogKey<T>): LogStorage<T> {
        val fKey = fullKey(key.name)
        return logs.computeIfAbsent(fKey) { InMemLogStorage<T>() } as LogStorage<T>
    }

    override fun subStorage(name: String): Storage {
        return InMemStorage(fullKey(name), docs, logs)
    }
}
