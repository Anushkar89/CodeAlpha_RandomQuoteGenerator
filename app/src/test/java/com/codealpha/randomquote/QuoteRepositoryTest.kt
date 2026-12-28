package com.codealpha.randomquote

import com.codealpha.randomquote.data.Quote
import com.codealpha.randomquote.data.QuoteRepository
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import kotlin.random.Random

class QuoteRepositoryTest {

    @Test
    fun repositoryContainsAtLeastFiftyValidUniqueQuotes() {
        val quotes = QuoteRepository.quotes
        assertTrue("Expected at least 50 quotes, found ${quotes.size}", quotes.size >= 50)
        assertTrue(quotes.all { it.text.isNotBlank() && it.author.isNotBlank() })

        val normalizedTexts = quotes.map { it.text.trim().lowercase() }
        assertEquals(
            "All quote texts should be unique",
            quotes.size,
            normalizedTexts.toSet().size
        )
    }

    @Test
    fun getInitialIndexReturnsValidBounds() {
        val random = Random(42)
        repeat(500) {
            val index = QuoteRepository.getInitialIndex(random)
            assertTrue(index in QuoteRepository.quotes.indices)
        }
    }

    @Test
    fun getNextRandomIndexNeverRepeatsImmediately() {
        val random = Random(1234)
        var current = QuoteRepository.getInitialIndex(random)

        repeat(2000) {
            val next = QuoteRepository.getNextRandomIndex(current, random)
            assertTrue("Index $next out of bounds", next in QuoteRepository.quotes.indices)
            assertNotEquals("Quote index repeated immediately: $current", current, next)
            current = next
        }
    }

    @Test
    fun getNextRandomIndexHandlesSingleAndTwoItemLists() {
        val singleQuote = listOf(Quote("Solo", "Author"))
        assertEquals(0, QuoteRepository.getNextRandomIndex(0, Random(1), singleQuote))

        val twoQuotes = listOf(Quote("First", "A"), Quote("Second", "B"))
        repeat(100) {
            assertEquals(1, QuoteRepository.getNextRandomIndex(0, Random(it), twoQuotes))
            assertEquals(0, QuoteRepository.getNextRandomIndex(1, Random(it), twoQuotes))
        }
    }

    @Test
    fun formatForSharingIncludesQuoteAndAuthor() {
        val quote = Quote("Fortune favors the bold.", "Virgil")
        assertEquals("\"Fortune favors the bold.\" — Virgil", quote.formatForSharing())
    }
}
