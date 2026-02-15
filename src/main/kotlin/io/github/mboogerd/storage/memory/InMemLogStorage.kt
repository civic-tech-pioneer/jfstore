package demograph.storage.memory

import demograph.storage.LogStorage
import java.util.concurrent.CopyOnWriteArrayList

/**
 * An in-memory implementation of [LogStorage] that is thread-safe.
 */
class InMemLogStorage<T> : LogStorage<T> {
    private val log = CopyOnWriteArrayList<T>()

    override fun append(value: T) {
        log.add(value)
    }

    override fun read(): Sequence<T> = log.asSequence()
}