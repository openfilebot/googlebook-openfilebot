package haven.mobile.core.cache

import cloud.filecoin.foc.cache.FblException
import cloud.filecoin.foc.cache.FblReader
import java.io.IOException

/**
 * [PieceByteSource] over foc-cache 0.10.0's FBL reader: one large file stored
 * as many pieces under a single root CID, read back as one object.
 *
 * The bytes served are the file's stored bytes (FEE ciphertext for gated
 * records, plaintext for clear ones) exactly as they were sliced at upload —
 * no CAR envelope — so the player's CAR range source treats the source as a
 * raw blob and range-decrypts on top of it.
 *
 * FBL failures surface as [IOException], this interface's error type. The
 * total is the tree's declared length: a hint the reader verifies leaf by
 * leaf on read (FBL spec: length is not secure), never a quota or billing
 * input. [close] releases nothing — the reader holds no resources; leaf
 * fetches go through the shared [cloud.filecoin.foc.cache.FocCache].
 */
class FblPieceSource(
    private val reader: FblReader,
) : PieceByteSource {

    @Volatile
    private var cachedTotal: Long? = null

    override val totalBytes: Long?
        get() = cachedTotal ?: runCatching { reader.size() }
            .getOrNull()?.also { cachedTotal = it }

    @Throws(IOException::class)
    override fun readAt(offset: Long, length: Int): ByteArray {
        if (offset < 0 || length < 0) throw IOException("Negative read at $offset/$length")
        if (length == 0) return ByteArray(0)
        val total = totalBytes
        if (total != null) {
            if (offset >= total) return ByteArray(0)
            val clamped = minOf(length.toLong(), total - offset).toInt()
            return readExact(offset, clamped)
        }
        return readExact(offset, length)
    }

    @Throws(IOException::class)
    override fun awaitTotalBytes(): Long =
        totalBytes ?: throw IOException("FBL total size unavailable")

    override fun close() = Unit

    private fun readExact(offset: Long, length: Int): ByteArray = try {
        reader.readAt(offset, length)
    } catch (e: FblException) {
        throw IOException("FBL read failed at $offset/$length: ${e.message}", e)
    }
}
