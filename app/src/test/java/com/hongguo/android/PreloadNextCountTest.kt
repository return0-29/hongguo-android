package com.hongguo.android

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class PreloadNextCountTest {
    @Test fun countIsClampedToOneThroughTwenty() {
        assertEquals(1, normalizedPreloadNextCount(0))
        assertEquals(1, normalizedPreloadNextCount(-3))
        assertEquals(1, normalizedPreloadNextCount(1))
        assertEquals(5, normalizedPreloadNextCount(5))
        assertEquals(PRELOAD_NEXT_COUNT_MAX, normalizedPreloadNextCount(21))
        assertEquals(PRELOAD_NEXT_COUNT_MAX, normalizedPreloadNextCount(999))
    }

    @Test fun windowCoversTheNextNEpisodes() {
        assertEquals(1..1, preloadWindowPositions(currentPosition = 0, episodeCount = 80, count = 1))
        assertEquals(6..10, preloadWindowPositions(currentPosition = 5, episodeCount = 80, count = 5))
        // The window slides with playback instead of restarting from episode one.
        assertEquals(7..11, preloadWindowPositions(currentPosition = 6, episodeCount = 80, count = 5))
    }

    @Test fun windowStopsAtTheLastEpisode() {
        assertEquals(78..79, preloadWindowPositions(currentPosition = 77, episodeCount = 80, count = 5))
        assertTrue(preloadWindowPositions(currentPosition = 79, episodeCount = 80, count = 5).isEmpty())
        assertTrue(preloadWindowPositions(currentPosition = 0, episodeCount = 0, count = 5).isEmpty())
    }
}
