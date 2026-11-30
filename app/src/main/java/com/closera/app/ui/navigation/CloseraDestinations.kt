package com.closera.app.ui.navigation

import kotlinx.serialization.Serializable

sealed interface CloseraRoute {
    @Serializable
    data object Splash : CloseraRoute

    @Serializable
    data object Welcome : CloseraRoute

    @Serializable
    data object Login : CloseraRoute

    @Serializable
    data object CreateAccount : CloseraRoute

    @Serializable
    data class MainShell(val initialTab: MainTab = MainTab.HOME) : CloseraRoute

    @Serializable
    data object Settings : CloseraRoute

    @Serializable
    data object LanguageSelection : CloseraRoute
}

@Serializable
enum class MainTab {
    HOME,
    CONVERSATIONS,
    CONTACTS,
    PROFILE,
}
