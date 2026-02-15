package demograph.storage

import demograph.storage.key.docKey
import demograph.storage.key.logKey
import kotlinx.serialization.Serializable
import org.junit.jupiter.api.Test
import java.util.concurrent.Executors
import java.util.concurrent.TimeUnit
import kotlin.test.assertEquals
import kotlin.test.assertNull

class InMemStorageTest {

    @Serializable
    data class TestData(val name: String, val value: Int)

    @Test
    fun testWriteAndRead() {
        val storage = InMemStorage()
        val data = TestData("test", 123)
        val key = docKey<TestData>("some.key")

        storage.docStorage(key).write(data)
        val read = storage.docStorage(key).read()

        assertEquals(data, read)
    }

    @Test
    fun testAppendAndReadLog() {
        val storage = InMemStorage()
        val data1 = TestData("first", 1)
        val data2 = TestData("second", 2)
        val key = logKey<TestData>("log.key")

        storage.logStorage(key).append(data1)
        storage.logStorage(key).append(data2)

        val log = storage.logStorage(key).read().toList()

        assertEquals(2, log.size)
        assertEquals(data1, log[0])
        assertEquals(data2, log[1])
    }

    @Test
    fun testReadNonExistent() {
        val storage = InMemStorage()
        assertNull(storage.docStorage(docKey<TestData>("missing")).read())
        assertEquals(0, storage.logStorage(logKey<TestData>("missing")).read().toList().size)
    }

    @Test
    fun testSubStorage() {
        val storage = InMemStorage()
        val sub = storage.subStorage("sub")
        val key = docKey<TestData>("key")

        sub.docStorage(key).write(TestData("sub", 1))

        assertEquals("sub", storage.docStorage(docKey<TestData>("sub.key")).read()?.name)
    }

    @Test
    fun testConcurrentSubStorageCreation() {
        val storage = InMemStorage()
        val iterations = 1000
        val threads = 10
        val executor = Executors.newFixedThreadPool(threads)

        try {
            val futures = List(threads) { i ->
                executor.submit {
                    repeat(iterations) { j ->
                        val sub = storage.subStorage("sub-$i-$j")
                        sub.docStorage(docKey<Int>("key")).write(j)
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
