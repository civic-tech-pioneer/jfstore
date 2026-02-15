package demograph.storage.json

import kotlinx.serialization.json.JsonElement

/**
 * Unified low-level interface for storing and retrieving [JsonElement]s.
 *
 * This interface combines [JsonDocStorageBackend] and [JsonLogStorageBackend]
 * and is used by [JsonStorageAdapter] to provide a typed API.
 */
interface JsonStorage : JsonDocStorageBackend, JsonLogStorageBackend

