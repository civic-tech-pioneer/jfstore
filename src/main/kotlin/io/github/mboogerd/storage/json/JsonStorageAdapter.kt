package demograph.storage.json

import demograph.storage.DocStorage
import demograph.storage.LogStorage
import demograph.storage.Storage
import demograph.storage.key.DocKey
import demograph.storage.key.LogKey
import java.io.File

/**
 * A [Storage] implementation that bridges to [JsonStorage].
 *
 * This allows using any [JsonStorage] backend (like [FileJsonStorage]) with the typed [DocStorage] and [LogStorage] API.
 */
class JsonStorageAdapter(
    private val jsonStorage: JsonStorage,
    private val prefix: String = ""
) : Storage {

    private fun fullKey(name: String): String {
        return if (prefix.isEmpty()) name else "$prefix.$name"
    }

    override fun <T> docStorage(key: DocKey<T>): DocStorage<T> {
        return JsonDocStorage(jsonStorage, fullKey(key.name), key.serializer)
    }

    override fun <T> logStorage(key: LogKey<T>): LogStorage<T> {
        return JsonLogStorage(jsonStorage, fullKey(key.name), key.serializer)
    }

    override fun subStorage(name: String): Storage {
        return JsonStorageAdapter(jsonStorage, fullKey(name))
    }
}

/**
 * Creates a [Storage] backed by files in this directory.
 *
 * @param create If true, the directory and its parents will be created if they don't exist.
 * @throws IllegalArgumentException if the file exists but is not a directory, or if it doesn't exist and [create] is false.
 */
fun File.asStorage(create: Boolean = false): Storage =
    JsonStorageAdapter(FileJsonStorage(this, create))