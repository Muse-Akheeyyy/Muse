package io.github.museakheeyyy.muse.android.ui.components

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import io.github.museakheeyyy.muse.android.utils.launchSafely
import io.github.museakheeyyy.muse.android.utils.readPlaylistCover
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.util.concurrent.atomic.AtomicReference

/** Returns a function that asks for an image and reads it, or returns null when the user picks nothing. */
@Composable
fun rememberPlaylistCoverPicker(): suspend () -> ByteArray? {
    val context = LocalContext.current
    val pending = remember { AtomicReference<CompletableDeferred<Uri?>?>(null) }
    val launcher =
        rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
            pending.getAndSet(null)?.complete(uri)
        }
    return remember(context, launcher) {
        {
            val picked = CompletableDeferred<Uri?>()
            pending.getAndSet(picked)?.complete(null)
            launcher.launchSafely(context, arrayOf("image/*"), onUnavailable = { picked.complete(null) })
            picked.await()?.let { uri ->
                withContext(Dispatchers.IO) {
                    requireNotNull(context.contentResolver.openInputStream(uri)).use(::readPlaylistCover)
                }
            }
        }
    }
}
