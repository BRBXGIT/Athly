package com.example.common.common.formatters

fun Float.formatDistanceKM() =
    "%.2f".format(this / 1000)