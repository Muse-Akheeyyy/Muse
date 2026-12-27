package io.github.museakheeyyy.muse.android.ui.component

import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.captionBar
import androidx.compose.foundation.layout.exclude
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import io.github.museakheeyyy.muse.shared.ui.utils.derivedInset

val TabTopBarHeight = 64.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun tabContentTopPadding(): Dp {
    val insets = TopAppBarDefaults.windowInsets.exclude(WindowInsets.captionBar)
    return derivedInset(insets) { insets.getTop(this).toDp() } + TabTopBarHeight
}
