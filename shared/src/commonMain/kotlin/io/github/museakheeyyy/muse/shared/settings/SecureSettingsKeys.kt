package io.github.museakheeyyy.muse.shared.settings

import io.github.museakheeyyy.muse.shared.constants.DelegatedSessionDataSyncIdKey
import io.github.museakheeyyy.muse.shared.constants.DelegatedSessionIdKey
import io.github.museakheeyyy.muse.shared.constants.DiscordPendingAuthSessionKey
import io.github.museakheeyyy.muse.shared.constants.LyricsOpenRouterOAuthKey
import io.github.museakheeyyy.muse.shared.constants.LyricsOpenRouterOAuthSessionKey
import io.github.museakheeyyy.muse.shared.constants.RemoteApiClientsKey
import io.github.museakheeyyy.muse.shared.constants.SendspinCredentialsKey
import io.github.museakheeyyy.muse.shared.constants.SonosphereTokenKey
import io.github.museakheeyyy.muse.shared.constants.TealAppPasswordKey

internal val secureSettingsKeys =
    setOf(
        DiscordPendingAuthSessionKey,
        "innerTubeCookie",
        "visitorData",
        "dataSyncId",
        DelegatedSessionIdKey,
        DelegatedSessionDataSyncIdKey,
        "innerTubeAuthUser",
        "lastFmSession",
        "listenBrainzToken",
        SonosphereTokenKey,
        TealAppPasswordKey,
        "lyricsAiApiKey",
        "lyricsAiApiKeys",
        LyricsOpenRouterOAuthKey,
        LyricsOpenRouterOAuthSessionKey,
        "lyricsDeepLApiKey",
        "accountName",
        "accountEmail",
        "accountChannelHandle",
        "accountThumbnail",
        "discordAccessToken",
        "discordRefreshToken",
        "listenTogetherDesktopSession",
        "listenTogetherServerUrl",
        "listenTogetherCustomServers",
        "listenTogetherServerMetadata",
        "deviceConnectPairedDevices",
        RemoteApiClientsKey,
        "listenTogetherPairedRoomCode",
        "spotifySession",
        SendspinCredentialsKey,
    )
