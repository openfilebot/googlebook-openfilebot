package app.ipfsmedia.core.design

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class DownloadStageTest {
    @Test fun waitingAndPausedDownloadsDoNotAnimate() {
        val queued = downloadStage(DownloadPhase.QUEUED, null)
        val paused = downloadStage(DownloadPhase.PAUSED, null)
        assertFalse(queued.showProgress)
        assertFalse(paused.showProgress)
        assertEquals("Download queued", queued.label)
        assertEquals("Download paused", paused.label)
        assertEquals("Pause download", queued.download?.action)
        assertEquals("Resume download", paused.download?.action)
        assertTrue(downloadStage(DownloadPhase.RUNNING, null).showProgress)
    }

    @Test fun activePlaybackKeepsItsProgressWhileTheDownloadIsPaused() {
        val stage = downloadStage(DownloadPhase.PAUSED, StageInfo("Unlocking…", 0.4f))
        assertEquals("Unlocking…", stage.label)
        assertEquals(0.4f, stage.fraction)
        assertTrue(stage.showProgress)
        assertEquals(DownloadPhase.PAUSED, stage.download)
    }
}
