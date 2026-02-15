package demograph.storage.json

import demograph.storage.key.docKey
import demograph.storage.key.logKey
import kotlinx.serialization.Serializable
import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

class JsonStorageAdapterTest {

    @Test
    fun testDocStorage() {
        val jsonStorage = InMemJsonStorage()
        val storage = JsonStorageAdapter(jsonStorage)
        val key = docKey<TestData>("doc")

        storage.docStorage(key).write(TestData("hello"))
        assertEquals("hello", storage.docStorage(key).read()?.name)
    }

    @Test
    fun testLogStorage() {
        val jsonStorage = InMemJsonStorage()
        val storage = JsonStorageAdapter(jsonStorage)
        val key = logKey<TestData>("log")

        storage.logStorage(key).append(TestData("first"))
        storage.logStorage(key).append(TestData("second"))

        val items = storage.logStorage(key).read().toList()
        assertEquals(2, items.size)
        assertEquals("first", items[0].name)
        assertEquals("second", items[1].name)
    }

    @Test
    fun testSubStorage() {
        val jsonStorage = InMemJsonStorage()
        val storage = JsonStorageAdapter(jsonStorage)
        val sub = storage.subStorage("sub")
        val key = docKey<TestData>("key")

        sub.docStorage(key).write(TestData("subbed"))

        assertEquals("subbed", storage.docStorage(docKey<TestData>("sub.key")).read()?.name)
    }

    @Serializable
    data class TestData(val name: String)
}
