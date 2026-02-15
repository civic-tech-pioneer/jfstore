package demograph.storage.json

import kotlinx.serialization.builtins.serializer
import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

class JsonLogStorageTest {
    @Test
    fun testAppendAndRead() {
        val jsonStorage = InMemJsonStorage()
        val storage = JsonLogStorage(jsonStorage, "test", Int.serializer())

        storage.append(1)
        storage.append(2)

        val items = storage.read().toList()
        assertEquals(listOf(1, 2), items)

        val rawItems = jsonStorage.readLog("test").toList()
        assertEquals(2, rawItems.size)
    }
}
