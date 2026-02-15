package demograph.storage.memory

import org.junit.jupiter.api.Test
import java.util.concurrent.Executors
import java.util.concurrent.TimeUnit
import kotlin.test.assertEquals

class InMemLogStorageTest {
    @Test
    fun testAppendAndReadLog() {
        val storage = InMemLogStorage<String>()
        storage.append("first")
        storage.append("second")

        val items = storage.read().toList()
        assertEquals(2, items.size)
        assertEquals("first", items[0])
        assertEquals("second", items[1])
    }

    @Test
    fun testReadNonExistent() {
        val log = InMemLogStorage<String>()
        assertEquals(0, log.read().count())
    }

    @Test
    fun testConcurrentLogStorage() {
        val storage = InMemLogStorage<Int>()
        val iterations = 1000
        val threads = 10
        val executor = Executors.newFixedThreadPool(threads)

        try {
            val futures = List(threads) {
                executor.submit {
                    repeat(iterations) {
                        storage.append(it)
                    }
                }
            }
            futures.forEach { it.get() }
        } finally {
            executor.shutdown()
            executor.awaitTermination(10, TimeUnit.SECONDS)
        }

        val log = storage.read().toList()
        assertEquals(iterations * threads, log.size)
    }
}
