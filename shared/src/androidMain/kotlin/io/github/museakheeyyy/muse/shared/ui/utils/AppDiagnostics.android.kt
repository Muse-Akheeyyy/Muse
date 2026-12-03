package io.github.museakheeyyy.muse.shared.ui.utils

import android.os.Build
import io.github.museakheeyyy.muse.shared.crash.FileCrashStore
import io.github.museakheeyyy.muse.shared.generated.resources.Res
import io.github.museakheeyyy.muse.shared.generated.resources.diagnostics_android
import io.github.museakheeyyy.muse.shared.youtube.playback.AndroidContextProvider
import org.jetbrains.compose.resources.getString
import java.io.File

internal actual suspend fun diagnosticDeviceInfo(): DiagnosticDeviceInfo =
    DiagnosticDeviceInfo(
        platform = getString(Res.string.diagnostics_android),
        version = "${Build.VERSION.RELEASE} (${Build.ID})",
        device = Build.MODEL,
        crashes =
            runCatching {
                FileCrashStore(File(AndroidContextProvider.applicationContext.filesDir, "crashes")).count()
            }.getOrNull(),
    )
