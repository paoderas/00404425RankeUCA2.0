package com.pdm0126.a00404425rankeuca20.ui.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
data object QuestionsRoute : NavKey

@Serializable
data class OptionsRoute(val questionId: Int) : NavKey