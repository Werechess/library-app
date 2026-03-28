package com.github.werechess.library.core.presentation

import com.github.werechess.library.app.PlatformType.ANDROID
import com.github.werechess.library.app.getPlatformType
import com.github.werechess.library.core.domain.DataError
import libraryapp.shared.generated.resources.Res
import libraryapp.shared.generated.resources.error_disk_full
import libraryapp.shared.generated.resources.error_no_internet
import libraryapp.shared.generated.resources.error_request_timeout
import libraryapp.shared.generated.resources.error_serialization
import libraryapp.shared.generated.resources.error_storage_full
import libraryapp.shared.generated.resources.error_too_many_requests
import libraryapp.shared.generated.resources.error_unknown

fun DataError.toUiText(): UiText {
    val platformType = getPlatformType()
    val stringRes = when (this) {
        DataError.Local.DISK_FULL if platformType == ANDROID -> Res.string.error_storage_full
        DataError.Local.DISK_FULL -> Res.string.error_disk_full
        DataError.Local.UNKNOWN -> Res.string.error_unknown
        DataError.Remote.REQUEST_TIMEOUT -> Res.string.error_request_timeout
        DataError.Remote.TOO_MANY_REQUESTS -> Res.string.error_too_many_requests
        DataError.Remote.NO_INTERNET -> Res.string.error_no_internet
        DataError.Remote.SERVER -> Res.string.error_unknown
        DataError.Remote.SERIALIZATION -> Res.string.error_serialization
        DataError.Remote.UNKNOWN -> Res.string.error_unknown
    }
    return UiText.StringResourceId(stringRes)
}
