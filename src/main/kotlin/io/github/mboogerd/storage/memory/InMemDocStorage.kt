package demograph.storage.memory

import demograph.storage.DocStorage
import java.util.concurrent.atomic.AtomicReference

/**
 * An in-memory implementation of [DocStorage] that is thread-safe.
 */
class InMemDocStorage<T> : DocStorage<T> {
    private val document = AtomicReference<T?>(null)

    override fun write(value: T) {
        document.set(value)
    }

    override fun read(): T? = document.get()
}