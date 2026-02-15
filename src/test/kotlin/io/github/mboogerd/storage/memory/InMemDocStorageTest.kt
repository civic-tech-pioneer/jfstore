package demograph.storage.memory

import org.junit.jupiter.api.Test
import java.util.concurrent.Executors
import java.util.concurrent.TimeUnit
import kotlin.test.assertEquals
import kotlin.test.assertNull

class InMemDocStorageTest {
    @Test
    fun testWriteAndRead() {
        val storage = InMemDocStorage<Int>()
        storage.write(42)
        assertEquals(42, storage.read())
    }

    @Test
    fun testReadNonExistent() {
        val storage = InMemDocStorage<String>()
        assertNull(storage.read())
    }

    @Test
    fun testConcurrentDocStorage() {
        val storage = InMemDocStorage<Int>()
        val iterations = 1000
        val threads = 10
        val executor = Executors.newFixedThreadPool(threads)

        try {
            val futures = List(threads) {
                executor.submit {
                    repeat(iterations) {
                        storage.write(it)
                        storage.read()
                    }
                }
            }
            futures.forEach { it.get() }
        } finally {
            executor.shutdown()
            executor.awaitTermination(10, TimeUnit.SECONDS)
        }
    }
}
