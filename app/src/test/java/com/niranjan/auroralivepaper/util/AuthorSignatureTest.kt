package com.niranjan.auroralivepaper.util

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class AuthorSignatureTest {
    @Test
    fun decodesAndVerifiesAuthorName() {
        assertEquals("Niranjan Katwal", AuthorSignature.name())
        assertTrue(AuthorSignature.verify())
    }
}
