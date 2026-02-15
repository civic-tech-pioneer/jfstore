package demograph.storage.json

import kotlinx.serialization.json.JsonPrimitive
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.api.io.TempDir
import java.io.File
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class FileJsonStorageTest {
    @TempDir
    lateinit var tempDir: File

    @Test
    fun testAppendAndReadLog() {
        val storage = FileJsonStorage(tempDir)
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
        val storage = FileJsonStorage(tempDir)
        val key = "test.doc"
        storage.write(key, JsonPrimitive("hello"))

        val value = storage.read(key)
        assertEquals("\"hello\"", value.toString())
    }

    @Test
    fun testHierarchicalKey() {
        val storage = FileJsonStorage(tempDir)
        val key = "a.b.c"
        storage.write(key, JsonPrimitive("nested"))

        val file = File(tempDir, "a/b/c.json")
        assertTrue(file.exists())
    }

    @Test
    fun testInitWithExistingDir() {
        FileJsonStorage(tempDir)
        assertTrue(tempDir.exists())
        assertTrue(tempDir.isDirectory)
    }

    @Test
    fun testInitWithNewDirAndCreate() {
        val newDir = tempDir.resolve("new/dir")
        FileJsonStorage(newDir, create = true)
        assertTrue(newDir.exists())
        assertTrue(newDir.isDirectory)
    }

    @Test
    fun testInitWithNewDirNoCreate() {
        val newDir = tempDir.resolve("missing")
        assertThrows<IllegalArgumentException> {
            FileJsonStorage(newDir, create = false)
        }
    }

    @Test
    fun testInitWithFileNotDir() {
        val file = tempDir.resolve("some.file")
        file.writeText("not a dir")
        assertThrows<IllegalArgumentException> {
            FileJsonStorage(file)
        }
    }
}
