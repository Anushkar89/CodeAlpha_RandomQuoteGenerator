package com.codealpha.randomquote.data

import kotlin.random.Random

object QuoteRepository {

    val quotes: List<Quote> = listOf(
        Quote("The only way to do great work is to love what you do.", "Steve Jobs"),
        Quote("In the middle of every difficulty lies opportunity.", "Albert Einstein"),
        Quote("It does not matter how slowly you go as long as you do not stop.", "Confucius"),
        Quote("Well done is better than well said.", "Benjamin Franklin"),
        Quote("What we achieve inwardly will change outer reality.", "Plutarch"),
        Quote("The future belongs to those who believe in the beauty of their dreams.", "Eleanor Roosevelt"),
        Quote("You have power over your mind—not outside events. Realize this, and you will find strength.", "Marcus Aurelius"),
        Quote("Do what you can, with what you have, where you are.", "Theodore Roosevelt"),
        Quote("Success is not final, failure is not fatal: it is the courage to continue that counts.", "Winston Churchill"),
        Quote("The secret of getting ahead is getting started.", "Mark Twain"),
        Quote("Act as if what you do makes a difference. It does.", "William James"),
        Quote("Happiness depends upon ourselves.", "Aristotle"),
        Quote("Simplicity is the ultimate sophistication.", "Leonardo da Vinci"),
        Quote("Be the change that you wish to see in the world.", "Mahatma Gandhi"),
        Quote("Everything you can imagine is real.", "Pablo Picasso"),
        Quote("A journey of a thousand miles begins with a single step.", "Lao Tzu"),
        Quote("Knowledge is power.", "Francis Bacon"),
        Quote("Turn your wounds into wisdom.", "Oprah Winfrey"),
        Quote("If you want to lift yourself up, lift up someone else.", "Booker T. Washington"),
        Quote("What lies behind us and what lies before us are tiny matters compared to what lies within us.", "Ralph Waldo Emerson"),
        Quote("Don't judge each day by the harvest you reap but by the seeds that you plant.", "Robert Louis Stevenson"),
        Quote("Nothing will work unless you do.", "Maya Angelou"),
        Quote("Believe you can and you're halfway there.", "Theodore Roosevelt"),
        Quote("We are what we repeatedly do. Excellence, then, is not an act, but a habit.", "Will Durant"),
        Quote("Knowing yourself is the beginning of all wisdom.", "Aristotle"),
        Quote("Hardships often prepare ordinary people for an extraordinary destiny.", "C. S. Lewis"),
        Quote("The best time to plant a tree was twenty years ago. The second best time is now.", "Chinese Proverb"),
        Quote("Life is really simple, but we insist on making it complicated.", "Confucius"),
        Quote("Courage is grace under pressure.", "Ernest Hemingway"),
        Quote("Always remember that you are absolutely unique. Just like everyone else.", "Margaret Mead"),
        Quote("Dream big and dare to fail.", "Norman Vaughan"),
        Quote("To live is the rarest thing in the world. Most people exist, that is all.", "Oscar Wilde"),
        Quote("Light tomorrow with today.", "Elizabeth Barrett Browning"),
        Quote("Start where you are. Use what you have. Do what you can.", "Arthur Ashe"),
        Quote("The purpose of our lives is to be happy.", "Dalai Lama"),
        Quote("You miss 100% of the shots you don't take.", "Wayne Gretzky"),
        Quote("It is never too late to be what you might have been.", "George Eliot"),
        Quote("Try to be a rainbow in someone's cloud.", "Maya Angelou"),
        Quote("Keep your face always toward the sunshine—and shadows will fall behind you.", "Walt Whitman"),
        Quote("Stay hungry, stay foolish.", "Steve Jobs"),
        Quote("An unexamined life is not worth living.", "Socrates"),
        Quote("Where there is love there is life.", "Mahatma Gandhi"),
        Quote("The best way to predict the future is to create it.", "Peter Drucker"),
        Quote("Opportunities don't happen. You create them.", "Chris Grosser"),
        Quote("Fall seven times, stand up eight.", "Japanese Proverb"),
        Quote("Peace begins with a smile.", "Mother Teresa"),
        Quote("No one can make you feel inferior without your consent.", "Eleanor Roosevelt"),
        Quote("Logic will get you from A to B. Imagination will take you everywhere.", "Albert Einstein"),
        Quote("Small deeds done are better than great deeds planned.", "Peter Marshall"),
        Quote("Action is the foundational key to all success.", "Pablo Picasso"),
        Quote("Persistence guarantees that results are inevitable.", "Paramahansa Yogananda"),
        Quote("If you can dream it, you can do it.", "Walt Disney"),
        Quote("He who has a why to live can bear almost any how.", "Friedrich Nietzsche"),
        Quote("The mind is everything. What you think you become.", "Buddha"),
        Quote("With the new day comes new strength and new thoughts.", "Eleanor Roosevelt"),
        Quote("Do not wait to strike till the iron is hot; but make it hot by striking.", "William Butler Yeats"),
        Quote("Fortune favors the bold.", "Virgil"),
        Quote("We must accept finite disappointment, but never lose infinite hope.", "Martin Luther King Jr."),
        Quote("Character is doing the right thing when nobody's looking.", "J. C. Watts"),
        Quote("Make each day your masterpiece.", "John Wooden")
    )

    fun getInitialIndex(
        random: Random = Random.Default,
        source: List<Quote> = quotes
    ): Int {
        if (source.isEmpty()) return 0
        return random.nextInt(source.size)
    }

    /**
     * Returns a random index different from [currentIndex] whenever more than
     * one quote is available, preventing immediate back-to-back repeats in O(1).
     */
    fun getNextRandomIndex(
        currentIndex: Int,
        random: Random = Random.Default,
        source: List<Quote> = quotes
    ): Int {
        val size = source.size
        if (size <= 1) return 0
        if (currentIndex !in 0 until size) return random.nextInt(size)

        val offset = random.nextInt(size - 1)
        return if (offset >= currentIndex) offset + 1 else offset
    }
}
