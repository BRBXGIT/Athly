package com.example.location.common

import androidx.annotation.StringRes
import com.example.location.R

enum class LocationExceptionValue(
    @param:StringRes val messageRes: Int,
) {
    NETWORK_DISABLED(R.string.network_exception_message),
    GPS_DISABLED(R.string.gps_exception_message),
}