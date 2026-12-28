package com.codealpha.randomquote

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.codealpha.randomquote.data.QuoteRepository
import com.codealpha.randomquote.ui.QuoteScreen
import com.codealpha.randomquote.ui.theme.RandomQuoteGeneratorTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.auto(Color.TRANSPARENT, Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.auto(Color.TRANSPARENT, Color.TRANSPARENT)
        )
        setContent {
            RandomQuoteGeneratorTheme {
                var currentQuoteIndex by rememberSaveable {
                    mutableIntStateOf(QuoteRepository.getInitialIndex())
                }
                val quotes = QuoteRepository.quotes
                val safeIndex = currentQuoteIndex.coerceIn(0, quotes.lastIndex)

                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    QuoteScreen(
                        quote = quotes[safeIndex],
                        quoteIndex = safeIndex,
                        totalQuotes = quotes.size,
                        onNewQuote = {
                            currentQuoteIndex = QuoteRepository.getNextRandomIndex(safeIndex)
                        },
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}
