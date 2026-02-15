package demograph.storage.json

import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonElement
import java.io.File

/**
 * A file-system based implementation of [JsonStorage].
 *
 * Each key is mapped to a file path under [rootDir].
 * Documents are stored as `.json` files, and logs are stored as `.jsonl` (JSON Lines) files.
 */
class FileJsonStorage(val rootDir: File, create: Boolean = false) : JsonStorage {
    init {
        if (!rootDir.exists()) {
            if (create) {
                if (!rootDir.mkdirs()) {
                    throw IllegalArgumentException("Could not create directory: ${rootDir.absolutePath}")
                }
            } else {
                throw IllegalArgumentException("Directory does not exist: ${rootDir.absolutePath}")
            }
        } else if (!rootDir.isDirectory) {
            throw IllegalArgumentException("Path exists but is not a directory: ${rootDir.absolutePath}")
        }
    }

    private val json = Json {
        ignoreUnknownKeys = true
        prettyPrint = false
    }

    private fun getFile(key: String, suffix: String): File {
        val path = key.split(".").joinToString(File.separator) + suffix
        val file = File(rootDir, path)
        file.parentFile?.mkdirs()
        return file
    }

    override fun append(key: String, value: JsonElement) {
        val file = getFile(key, ".jsonl")
        val line = value.toString()
        file.appendText("$line\n")
    }

    override fun write(key: String, value: JsonElement) {
        val file = getFile(key, ".json")
        file.writeText(value.toString())
    }

    override fun read(key: String): JsonElement? {
        val file = getFile(key, ".json")
        if (!file.exists()) return null
        return json.parseToJsonElement(file.readText())
    }

    override fun readLog(key: String): Sequence<JsonElement> {
        val file = getFile(key, ".jsonl")
        if (!file.exists()) return emptySequence()
        return file.useLines { lines ->
            lines.map { json.parseToJsonElement(it) }.toList().asSequence()
        }
    }
}
