package io.github.museakheeyyy.muse.shared.youtube.playback

import com.metrolist.innertubex.extraction.TokenProvider
import com.metrolist.innertubex.extraction.potoken.WebViewTokenProvider
import io.github.museakheeyyy.muse.shared.youtube.logging.MetrolistInnerTubeLogger

@Suppress("FunctionName")
actual fun PlatformTokenProvider(): TokenProvider =
    WebViewTokenProvider(AndroidContextProvider.applicationContext, MetrolistInnerTubeLogger, MetrolistPoTokenService::class.java)
