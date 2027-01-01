package app.ipfsmedia.player.shell

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class QueueNavigationTest {
    @Test
    fun currentItemNavigation() {
        assertEquals(-1, playingPosition(-1, 0, false, emptyList()))
        assertEquals(72, playingPosition(72, 81, false, emptyList()))
        assertEquals(0, playingPosition(72, 81, true, listOf(72, 3, 0)))
        assertEquals(-1, playingPosition(72, 81, true, emptyList()))
    }
}
