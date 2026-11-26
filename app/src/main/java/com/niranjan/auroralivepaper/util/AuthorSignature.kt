package com.niranjan.auroralivepaper.util

import java.security.MessageDigest

/**
 * Embedded, obfuscated author signature with SHA-256 integrity verification.
 */
object AuthorSignature {

    private val key = intArrayOf(0x5A, 0x3C, 0x71, 0x9E, 0x2D, 0x84, 0xF1, 0x47)
    private val partA = intArrayOf(0x14, 0x44, 0x21, 0xCC, 0x07, 0xBB, 0xF6, 0x5E)
    private val partB = intArrayOf(0xF2, 0xEE, 0xBA, 0x51, 0x96, 0x38, 0x73)
    private const val EXPECTED_DIGEST =
        "e927626c60c9d07f9c8fcfbd4a8bab939c9297b5d857cc8e77a3a651ed87bf6b"

    /** Decodes the embedded author name at runtime. */
    fun name(): String {
        val combined = partA + partB
        val bytes = ByteArray(combined.size) { i ->
            (combined[i] xor key[i % key.size] xor ((i * 17) and 0xFF)).toByte()
        }
        return String(bytes, Charsets.UTF_8)
    }

    /** Verifies that the decoded signature matches the expected SHA-256 digest. */
    fun verify(): Boolean {
        val digest = MessageDigest.getInstance("SHA-256")
            .digest(name().toByteArray(Charsets.UTF_8))
        val hex = digest.joinToString("") { "%02x".format(it) }
        return hex == EXPECTED_DIGEST
    }
}
