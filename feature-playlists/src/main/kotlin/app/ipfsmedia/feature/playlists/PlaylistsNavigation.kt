package app.ipfsmedia.feature.playlists

import app.ipfsmedia.core.navigation.AdaptiveScenes
import app.ipfsmedia.core.navigation.EntryProviderInstaller
import app.ipfsmedia.core.navigation.PlaylistRoute
import app.ipfsmedia.core.navigation.PlaylistsRoute
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ActivityRetainedComponent
import dagger.multibindings.IntoSet

/** Registers this module's screens with the app's navigation (the `modular/hilt` recipe). */
@Module
@InstallIn(ActivityRetainedComponent::class)
object PlaylistsNavigation {
    @IntoSet
    @Provides
    fun providePlaylistEntries(): EntryProviderInstaller = {
        entry<PlaylistsRoute>(metadata = AdaptiveScenes.listPane(sceneKey = "playlists")) {
            PlaylistsScreen()
        }
        entry<PlaylistRoute>(metadata = AdaptiveScenes.detailPane(sceneKey = "playlists")) { key ->
            PlaylistScreen(playlistId = key.playlistId)
        }
    }
}
