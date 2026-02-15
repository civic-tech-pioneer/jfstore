package demograph.storage.key

import kotlinx.serialization.builtins.serializer
import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

class KeyTest {
    @Test
    fun testDocKeyCreation() {
        val key = docKey<String>("test")
        assertEquals("test", key.name)
        assertEquals(String.serializer(), key.serializer)
    }

    @Test
    fun testLogKeyCreation() {
        val key = logKey<Int>("log")
        assertEquals("log", key.name)
        assertEquals(Int.serializer(), key.serializer)
    }
}
