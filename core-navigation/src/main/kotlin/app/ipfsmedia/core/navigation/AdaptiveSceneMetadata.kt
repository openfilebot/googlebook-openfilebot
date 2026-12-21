package app.ipfsmedia.core.navigation

import androidx.compose.material3.adaptive.ExperimentalMaterial3AdaptiveApi
import androidx.compose.material3.adaptive.navigation3.ListDetailSceneStrategy

/**
 * Shared Navigation 3 scene metadata helpers so feature modules can opt into Material 3 Adaptive
 * multi-pane layouts without duplicating strategy configuration.
 */
@OptIn(ExperimentalMaterial3AdaptiveApi::class)
object AdaptiveScenes {
    /** Marks a destination as the primary list pane of a list-detail scene. */
    fun listPane(sceneKey: Any = Unit): Map<String, Any> =
        ListDetailSceneStrategy.listPane(sceneKey = sceneKey)

    /** Marks a destination as the detail pane of a list-detail scene. */
    fun detailPane(sceneKey: Any = Unit): Map<String, Any> =
        ListDetailSceneStrategy.detailPane(sceneKey = sceneKey)
}
