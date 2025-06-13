package com.example.try_30.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class Activity(
    @StringRes val title: Int,
    @StringRes val description: Int,
    val difficulty: Difficulty,
    @DrawableRes val icon: Int
)
