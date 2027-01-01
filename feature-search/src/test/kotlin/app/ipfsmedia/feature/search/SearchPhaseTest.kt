package app.ipfsmedia.feature.search

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class SearchPhaseTest {
    @Test
    fun `never offer a previous query's rows while searching`() {
        assertEquals(SearchPhase.WAITING, searchPhase("next", "old", true, false, false))
        assertEquals(SearchPhase.HINT, searchPhase("", "old", true, false, false))
        assertEquals(SearchPhase.RESULTS, searchPhase("next", "next", true, false, false))
    }

    @Test
    fun `loading an index differs from an empty index or an unmatched query`() {
        assertEquals(SearchPhase.WAITING, searchPhase("one", "one", false, true, true))
        assertEquals(SearchPhase.EMPTY_LIBRARY, searchPhase("one", "one", true, true, true))
        assertEquals(SearchPhase.NO_MATCH, searchPhase("one", "one", true, false, true))
    }
}
