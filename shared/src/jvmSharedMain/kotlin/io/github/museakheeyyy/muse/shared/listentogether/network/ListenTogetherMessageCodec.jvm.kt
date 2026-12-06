package io.github.museakheeyyy.muse.shared.listentogether.network

import io.github.museakheeyyy.muse.listentogether.codec.MessageCodec

internal actual fun createListenTogetherMessageCodec(): ListenTogetherMessageCodec = MessageCodec()
