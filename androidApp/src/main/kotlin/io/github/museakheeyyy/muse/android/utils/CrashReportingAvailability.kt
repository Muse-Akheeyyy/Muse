package io.github.museakheeyyy.muse.android.utils

import io.github.museakheeyyy.muse.android.BuildConfig
import io.github.museakheeyyy.muse.shared.utils.isCrashReportingAvailable

/** The FOSS flavor ships without the Sentry SDK, so it never offers crash reporting. */
internal fun isAndroidCrashReportingAvailable(): Boolean = BuildConfig.FLAVOR != "foss" && isCrashReportingAvailable()
