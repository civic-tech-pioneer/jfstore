package demograph.storage.json

import kotlinx.serialization.builtins.serializer
import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

class JsonDocStorageTest {
    @Test
    fun testWriteAndRead() {
        val jsonStorage = InMemJsonStorage()
        val storage = JsonDocStorage(jsonStorage, "test", String.serializer())

        storage.write("hello")
        assertEquals("\"hello\"", jsonStorage.read("test")?.toString())
        assertEquals("hello", storage.read())
    }
}
