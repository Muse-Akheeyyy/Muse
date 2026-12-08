package io.github.museakheeyyy.muse.shared.ui.navigation

import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.unit.dp

val LocalUseDesktopUi = staticCompositionLocalOf { false }

val DesktopContentMaxWidth = 1200.dp

fun AdaptiveLayout.withPointerInput(hasPointer: Boolean): AdaptiveLayout =
    if (hasPointer && formFactor == AdaptiveFormFactor.TOUCH && widthBreakpoint >= AdaptiveWidthBreakpoint.EXPANDED) {
        copy(formFactor = AdaptiveFormFactor.DESKTOP)
    } else {
        this
    }
