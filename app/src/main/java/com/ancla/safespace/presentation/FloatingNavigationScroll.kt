package com.ancla.safespace.presentation

import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.LayoutCoordinates
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.layout.positionInRoot
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

internal val FloatingNavigationContentGap = 16.dp

internal class FloatingNavigationScrollGeometry {
    private var menuTopPx by mutableStateOf<Float?>(null)
    private var viewportBottomPx by mutableStateOf<Float?>(null)
    private var densityScale by mutableStateOf(1f)

    val bottomContentPadding: Dp
        get() {
            val menuTop = menuTopPx
            val viewportBottom = viewportBottomPx
            val result = if (menuTop != null && viewportBottom != null) {
                (((viewportBottom - menuTop).coerceAtLeast(0f) / densityScale).dp + FloatingNavigationContentGap)
            } else 64.dp + 8.dp + FloatingNavigationContentGap
            return result
        }

    fun updateMenu(coordinates: LayoutCoordinates, density: Float) {
        update(coordinates.positionInRoot().y, null, density)
    }

    fun updateViewport(coordinates: LayoutCoordinates, density: Float) {
        update(null, coordinates.positionInRoot().y + coordinates.size.height, density)
    }

    private fun update(menuTop: Float?, viewportBottom: Float?, density: Float) {
        if (menuTop != null && menuTopPx != menuTop) menuTopPx = menuTop
        if (viewportBottom != null && viewportBottomPx != viewportBottom) viewportBottomPx = viewportBottom
        if (densityScale != density) densityScale = density
    }
}

internal val LocalFloatingNavigationScrollGeometry = compositionLocalOf<FloatingNavigationScrollGeometry?> { null }

/** Adds transparent scrollable space only on screens with the floating menu. */
@Composable
internal fun Modifier.anclaVerticalScroll(
    state: ScrollState,
    horizontalPadding: Dp = 0.dp,
    verticalPadding: Dp = 0.dp,
): Modifier {
    val geometry = LocalFloatingNavigationScrollGeometry.current
    val density = LocalDensity.current.density
    val safeBottomInset = WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding()
    val menuClearance = (geometry?.bottomContentPadding ?: 0.dp) - safeBottomInset
    val bottomPadding = maxOf(verticalPadding, menuClearance)
    return onGloballyPositioned { geometry?.updateViewport(it, density) }
        .verticalScroll(state).padding(
            start = horizontalPadding,
            top = verticalPadding,
            end = horizontalPadding,
            bottom = bottomPadding,
        )
}
