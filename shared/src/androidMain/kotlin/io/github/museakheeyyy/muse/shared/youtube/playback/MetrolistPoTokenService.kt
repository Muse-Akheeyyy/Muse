package io.github.museakheeyyy.muse.shared.youtube.playback

import com.metrolist.innertubex.InnerTubeLogger
import com.metrolist.innertubex.extraction.potoken.WebViewPoTokenService
import io.github.museakheeyyy.muse.shared.network.HttpFailureLog
import io.github.museakheeyyy.muse.shared.network.sharedHttpTransportHandlesFailures
import io.github.museakheeyyy.muse.shared.network.sharedOkHttpClient
import io.github.museakheeyyy.muse.shared.youtube.logging.MetrolistInnerTubeLogger
import io.ktor.client.HttpClient
import io.ktor.client.engine.okhttp.OkHttp

/** Runs BotGuard in the `:potoken` process with the app's HTTP client and logs. */
class MetrolistPoTokenService : WebViewPoTokenService() {
    override val logger: InnerTubeLogger get() = MetrolistInnerTubeLogger

    override fun createHttpClient(): HttpClient =
        HttpClient(OkHttp) {
            engine { preconfigured = sharedOkHttpClient }
            install(HttpFailureLog) { transportHandledByEngine = sharedHttpTransportHandlesFailures }
        }
}
