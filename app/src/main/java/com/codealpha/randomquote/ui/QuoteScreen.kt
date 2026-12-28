package com.codealpha.randomquote.ui

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.content.res.Configuration
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.SizeTransform
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.codealpha.randomquote.R
import com.codealpha.randomquote.data.Quote
import com.codealpha.randomquote.data.QuoteRepository
import com.codealpha.randomquote.ui.theme.RandomQuoteGeneratorTheme

@Composable
fun QuoteScreen(
    quote: Quote,
    quoteIndex: Int,
    totalQuotes: Int,
    onNewQuote: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var refreshRotationTarget by remember { mutableFloatStateOf(0f) }
    val refreshRotation by animateFloatAsState(
        targetValue = refreshRotationTarget,
        animationSpec = tween(durationMillis = 480),
        label = "refreshIconRotation"
    )

    val handleNewQuote: () -> Unit = {
        refreshRotationTarget += 360f
        onNewQuote()
    }

    val handleShareQuote: () -> Unit = {
        shareQuote(context, quote)
    }

    BoxWithConstraints(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        val isCompactWidth = maxWidth < 360.dp
        val isVeryNarrow = maxWidth < 320.dp
        val horizontalPadding = if (isCompactWidth) 18.dp else 24.dp
        val verticalPadding = if (maxHeight < 640.dp) 16.dp else 28.dp
        val minContentHeight = maxHeight

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .heightIn(min = minContentHeight)
                .padding(horizontal = horizontalPadding, vertical = verticalPadding),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            HeaderSection(
                currentNumber = (quoteIndex + 1).coerceIn(1, totalQuotes.coerceAtLeast(1)),
                totalQuotes = totalQuotes.coerceAtLeast(1),
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 580.dp)
            )

            Spacer(modifier = Modifier.height(24.dp))

            QuoteCard(
                quote = quote,
                isCompactWidth = isCompactWidth,
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 580.dp)
            )

            Spacer(modifier = Modifier.height(28.dp))

            ActionButtons(
                isVeryNarrow = isVeryNarrow,
                refreshRotation = refreshRotation,
                onNewQuote = handleNewQuote,
                onShareQuote = handleShareQuote,
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 580.dp)
            )
        }
    }
}

@Composable
private fun HeaderSection(
    currentNumber: Int,
    totalQuotes: Int,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
            Text(
                text = stringResource(R.string.header_eyebrow),
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.tertiary
            )
            Text(
                text = stringResource(R.string.header_title),
                style = MaterialTheme.typography.titleMedium.copy(
                    fontFamily = FontFamily.Serif,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 20.sp,
                    letterSpacing = 0.sp
                ),
                color = MaterialTheme.colorScheme.onBackground
            )
        }

        Surface(
            shape = RoundedCornerShape(50),
            color = MaterialTheme.colorScheme.surfaceVariant,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
        ) {
            Text(
                text = stringResource(R.string.quote_counter_format, currentNumber, totalQuotes),
                style = MaterialTheme.typography.labelSmall.copy(
                    letterSpacing = 0.8.sp,
                    fontSize = 12.sp
                ),
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
            )
        }
    }
}

@Composable
private fun QuoteCard(
    quote: Quote,
    isCompactWidth: Boolean,
    modifier: Modifier = Modifier
) {
    val cardPaddingHorizontal = if (isCompactWidth) 22.dp else 32.dp
    val cardPaddingVertical = if (isCompactWidth) 28.dp else 38.dp

    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(28.dp),
        color = MaterialTheme.colorScheme.surface,
        shadowElevation = 6.dp,
        tonalElevation = 1.dp,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .animateContentSize(
                    animationSpec = spring(
                        dampingRatio = Spring.DampingRatioNoBouncy,
                        stiffness = Spring.StiffnessMediumLow
                    )
                )
                .padding(horizontal = cardPaddingHorizontal, vertical = cardPaddingVertical),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "\u201C",
                style = MaterialTheme.typography.displaySmall.copy(
                    fontFamily = FontFamily.Serif,
                    fontSize = if (isCompactWidth) 52.sp else 64.sp,
                    lineHeight = if (isCompactWidth) 44.sp else 54.sp,
                    fontWeight = FontWeight.Bold
                ),
                color = MaterialTheme.colorScheme.tertiary.copy(alpha = 0.85f),
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(6.dp))

            AnimatedContent(
                targetState = quote,
                transitionSpec = {
                    (fadeIn(animationSpec = tween(durationMillis = 360, delayMillis = 60)) +
                        slideInVertically(
                            animationSpec = tween(durationMillis = 360, delayMillis = 60)
                        ) { height -> height / 8 })
                        .togetherWith(
                            fadeOut(animationSpec = tween(durationMillis = 180)) +
                                slideOutVertically(
                                    animationSpec = tween(durationMillis = 180)
                                ) { height -> -height / 10 }
                        )
                        .using(SizeTransform(clip = false))
                },
                label = "quoteTransition"
            ) { displayedQuote ->
                val quoteTextStyle = when {
                    isCompactWidth && displayedQuote.text.length > 85 ->
                        MaterialTheme.typography.bodyLarge.copy(fontSize = 18.sp, lineHeight = 28.sp)
                    isCompactWidth ->
                        MaterialTheme.typography.headlineSmall.copy(fontSize = 21.sp, lineHeight = 31.sp)
                    displayedQuote.text.length > 100 ->
                        MaterialTheme.typography.headlineSmall.copy(fontSize = 21.sp, lineHeight = 32.sp)
                    displayedQuote.text.length > 65 ->
                        MaterialTheme.typography.headlineSmall.copy(fontSize = 24.sp, lineHeight = 35.sp)
                    else ->
                        MaterialTheme.typography.displaySmall.copy(fontSize = 27.sp, lineHeight = 38.sp)
                }

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .semantics { liveRegion = LiveRegionMode.Polite },
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = displayedQuote.text,
                        style = quoteTextStyle,
                        color = MaterialTheme.colorScheme.onSurface,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(26.dp))

                    Box(
                        modifier = Modifier
                            .width(40.dp)
                            .height(2.dp)
                            .clip(RoundedCornerShape(1.dp))
                            .background(MaterialTheme.colorScheme.tertiary.copy(alpha = 0.75f))
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = stringResource(R.string.author_format, displayedQuote.author),
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        }
    }
}

@Composable
private fun ActionButtons(
    isVeryNarrow: Boolean,
    refreshRotation: Float,
    onNewQuote: () -> Unit,
    onShareQuote: () -> Unit,
    modifier: Modifier = Modifier
) {
    if (isVeryNarrow) {
        Column(
            modifier = modifier,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            NewQuoteButton(
                refreshRotation = refreshRotation,
                onClick = onNewQuote,
                modifier = Modifier.fillMaxWidth()
            )
            ShareQuoteButton(
                onClick = onShareQuote,
                modifier = Modifier.fillMaxWidth()
            )
        }
    } else {
        Row(
            modifier = modifier,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            NewQuoteButton(
                refreshRotation = refreshRotation,
                onClick = onNewQuote,
                modifier = Modifier.weight(1.55f)
            )
            ShareQuoteButton(
                onClick = onShareQuote,
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
private fun NewQuoteButton(
    refreshRotation: Float,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Button(
        onClick = onClick,
        modifier = modifier.heightIn(min = 56.dp),
        shape = RoundedCornerShape(16.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = MaterialTheme.colorScheme.primary,
            contentColor = MaterialTheme.colorScheme.onPrimary
        ),
        elevation = ButtonDefaults.buttonElevation(
            defaultElevation = 3.dp,
            pressedElevation = 1.dp
        ),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 14.dp)
    ) {
        Icon(
            painter = painterResource(id = R.drawable.ic_refresh),
            contentDescription = null,
            modifier = Modifier
                .size(20.dp)
                .graphicsLayer { rotationZ = refreshRotation }
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(
            text = stringResource(R.string.new_quote),
            style = MaterialTheme.typography.labelLarge,
            maxLines = 1
        )
    }
}

@Composable
private fun ShareQuoteButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    OutlinedButton(
        onClick = onClick,
        modifier = modifier.heightIn(min = 56.dp),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.25.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.35f)),
        colors = ButtonDefaults.outlinedButtonColors(
            containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.65f),
            contentColor = MaterialTheme.colorScheme.onBackground
        ),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp)
    ) {
        Icon(
            painter = painterResource(id = R.drawable.ic_share),
            contentDescription = null,
            modifier = Modifier.size(19.dp)
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(
            text = stringResource(R.string.share),
            style = MaterialTheme.typography.labelLarge,
            maxLines = 1
        )
    }
}

private fun shareQuote(context: Context, quote: Quote) {
    val sendIntent = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_TEXT, quote.formatForSharing())
    }
    val chooserIntent = Intent.createChooser(
        sendIntent,
        context.getString(R.string.share_chooser_title)
    )
    try {
        context.startActivity(chooserIntent)
    } catch (_: ActivityNotFoundException) {
        // No app available to handle plain text sharing
    }
}

@Preview(showBackground = true, name = "Light Mode")
@Composable
private fun QuoteScreenLightPreview() {
    RandomQuoteGeneratorTheme(darkTheme = false) {
        QuoteScreen(
            quote = QuoteRepository.quotes.first(),
            quoteIndex = 0,
            totalQuotes = QuoteRepository.quotes.size,
            onNewQuote = {}
        )
    }
}

@Preview(
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    name = "Dark Mode"
)
@Composable
private fun QuoteScreenDarkPreview() {
    RandomQuoteGeneratorTheme(darkTheme = true) {
        QuoteScreen(
            quote = QuoteRepository.quotes[6],
            quoteIndex = 6,
            totalQuotes = QuoteRepository.quotes.size,
            onNewQuote = {}
        )
    }
}

@Preview(showBackground = true, widthDp = 310, heightDp = 640, name = "Narrow Phone")
@Composable
private fun QuoteScreenCompactPreview() {
    RandomQuoteGeneratorTheme(darkTheme = false) {
        QuoteScreen(
            quote = QuoteRepository.quotes[8],
            quoteIndex = 8,
            totalQuotes = QuoteRepository.quotes.size,
            onNewQuote = {}
        )
    }
}
