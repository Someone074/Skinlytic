package com.example.skinlytic.ui.navigation

sealed class AppRoute(val path: String) {
    object Home : AppRoute("home")

    object RoutineCatalog : AppRoute("catalog/{routineType}") {
        const val ARG_ROUTINE_TYPE = "routineType"
        const val ROUTINE_DAY = "day"
        const val ROUTINE_NIGHT = "night"

        fun createRoute(isDaytime: Boolean): String {
            val type = if (isDaytime) ROUTINE_DAY else ROUTINE_NIGHT
            return "catalog/$type"
        }
    }

    object CosmeticEditor : AppRoute("editor/{routineType}/{cosmeticId}") {
        const val ARG_ROUTINE_TYPE = "routineType"
        const val ARG_COSMETIC_ID = "cosmeticId"
        const val NEW_COSMETIC_ID = -1

        fun createRoute(isDaytime: Boolean, cosmeticId: Int = NEW_COSMETIC_ID): String {
            val type = if (isDaytime) RoutineCatalog.ROUTINE_DAY else RoutineCatalog.ROUTINE_NIGHT
            return "editor/$type/$cosmeticId"
        }
    }
}