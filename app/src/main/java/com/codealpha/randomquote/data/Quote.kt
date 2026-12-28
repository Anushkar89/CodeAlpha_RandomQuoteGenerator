package com.codealpha.randomquote.data

data class Quote(
    val text: String,
    val author: String
) {
    fun formatForSharing(): String = "\"$text\" — $author"
}
