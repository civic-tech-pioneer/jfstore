package demograph.storage.json

import kotlinx.serialization.json.JsonPrimitive
import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

class InMemJsonStorageTest {
    @Test
    fun testAppendAndReadLog() {
        val storage = InMemJsonStorage()
        val key = "test.log"
        storage.append(key, JsonPrimitive("first"))
        storage.append(key, JsonPrimitive("second"))

        val lines = storage.readLog(key).toList()
        assertEquals(2, lines.size)
        assertEquals("\"first\"", lines[0].toString())
        assertEquals("\"second\"", lines[1].toString())
    }

    @Test
    fun testWriteAndReadDocument() {
        val storage = InMemJsonStorage()
        val key = "test.doc"
        storage.write(key, JsonPrimitive("hello"))

        val value = storage.read(key)
        assertEquals("\"hello\"", value.toString())
    }
}
