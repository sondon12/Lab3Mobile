package com.example.advicerapp.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class Tip(
    val day: Int,
    @StringRes val titleResId: Int,
    @StringRes val shortDescResId: Int,
    @StringRes val longDescResId: Int,
    @DrawableRes val imageResId: Int
)
