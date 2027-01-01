package app.ipfsmedia.feature.collection

import app.ipfsmedia.core.library.LibraryItem
import app.ipfsmedia.core.library.OfflineState
import io.mockk.every
import io.mockk.mockk
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class CollectionDownloadsTest {
    private fun item(state: OfflineState) = mockk<LibraryItem> {
        every { offline } returns state
        every { id } returns state.name
    }

    @Test fun onlyCompleteDownloadsAreListedAsOnDevice() {
        val items = OfflineState.entries.map(::item)
        fun ids(filter: CollectionFilter) = arrangeCollection(items, filter, CollectionSort.NEWEST).map { it.id }
        assertEquals(listOf("ON_DEVICE"), ids(CollectionFilter.ON_DEVICE))
        assertEquals(listOf("PARTIAL"), ids(CollectionFilter.PARTIAL))
        assertEquals(items.map { it.id }, ids(CollectionFilter.ALL))
    }

    @Test fun finishingADownloadMovesItBetweenFilters() {
        val item = item(OfflineState.PARTIAL)
        assertEquals(true, CollectionFilter.PARTIAL.accepts(item))
        every { item.offline } returns OfflineState.ON_DEVICE
        assertEquals(false, CollectionFilter.PARTIAL.accepts(item))
        assertEquals(true, CollectionFilter.ON_DEVICE.accepts(item))
    }
}
