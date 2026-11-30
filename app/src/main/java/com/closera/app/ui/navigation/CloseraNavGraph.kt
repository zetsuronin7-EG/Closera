package com.closera.app.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.closera.app.di.AppContainer
import com.closera.app.di.CloseraViewModelFactory
import com.closera.app.ui.screens.auth.CreateAccountScreen
import com.closera.app.ui.screens.auth.LoginScreen
import com.closera.app.ui.screens.language.LanguageSelectionScreen
import com.closera.app.ui.screens.main.MainShellScreen
import com.closera.app.ui.screens.settings.SettingsScreen
import com.closera.app.ui.screens.splash.SplashScreen
import com.closera.app.ui.screens.welcome.WelcomeScreen
import com.closera.app.ui.theme.CloseraTheme
import com.closera.app.ui.viewmodel.AuthViewModel
import com.closera.app.ui.viewmodel.LanguageViewModel
import com.closera.app.ui.viewmodel.MainShellViewModel

@Composable
fun CloseraRoot(
    appContainer: AppContainer,
    navController: NavHostController = rememberNavController(),
) {
    val languageViewModel: LanguageViewModel = viewModel(
        factory = CloseraViewModelFactory {
            LanguageViewModel(appContainer.languageRepository)
        },
    )
    val currentLanguage by languageViewModel.selectedLanguage.collectAsStateWithLifecycle()

    CloseraTheme(language = currentLanguage) {
        NavHost(
            navController = navController,
            startDestination = CloseraRoute.Splash,
        ) {
            composable<CloseraRoute.Splash> {
                SplashScreen(
                    onFinished = {
                        navController.navigate(CloseraRoute.Welcome) {
                            popUpTo<CloseraRoute.Splash> { inclusive = true }
                            launchSingleTop = true
                        }
                    },
                )
            }

            composable<CloseraRoute.Welcome> {
                WelcomeScreen(
                    currentLanguage = currentLanguage,
                    onCreateAccountClick = {
                        navController.navigate(CloseraRoute.CreateAccount) {
                            launchSingleTop = true
                        }
                    },
                    onSignInClick = {
                        navController.navigate(CloseraRoute.Login) {
                            launchSingleTop = true
                        }
                    },
                    onLanguageClick = {
                        navController.navigate(CloseraRoute.LanguageSelection) {
                            launchSingleTop = true
                        }
                    },
                    onPreviewShellClick = {
                        navController.navigate(CloseraRoute.MainShell(MainTab.HOME)) {
                            launchSingleTop = true
                        }
                    },
                )
            }

            composable<CloseraRoute.Login> {
                val authViewModel: AuthViewModel = viewModel(
                    factory = CloseraViewModelFactory {
                        AuthViewModel(appContainer.authRepository)
                    },
                )
                val state by authViewModel.loginState.collectAsStateWithLifecycle()
                LoginScreen(
                    state = state,
                    onIdentifierChange = authViewModel::onLoginIdentifierChange,
                    onPasswordChange = authViewModel::onLoginPasswordChange,
                    onSubmitClick = authViewModel::submitLogin,
                    onNavigateToCreateAccount = {
                        navController.navigate(CloseraRoute.CreateAccount) {
                            popUpTo<CloseraRoute.Login> { inclusive = true }
                            launchSingleTop = true
                        }
                    },
                    onNavigateBack = { navController.popBackStack() },
                )
            }

            composable<CloseraRoute.CreateAccount> {
                val authViewModel: AuthViewModel = viewModel(
                    factory = CloseraViewModelFactory {
                        AuthViewModel(appContainer.authRepository)
                    },
                )
                val state by authViewModel.createAccountState.collectAsStateWithLifecycle()
                CreateAccountScreen(
                    state = state,
                    onDisplayNameChange = authViewModel::onDisplayNameChange,
                    onIdentifierChange = authViewModel::onRegisterIdentifierChange,
                    onPasswordChange = authViewModel::onRegisterPasswordChange,
                    onConfirmPasswordChange = authViewModel::onConfirmPasswordChange,
                    onSubmitClick = authViewModel::submitCreateAccount,
                    onNavigateToLogin = {
                        navController.navigate(CloseraRoute.Login) {
                            popUpTo<CloseraRoute.CreateAccount> { inclusive = true }
                            launchSingleTop = true
                        }
                    },
                    onNavigateBack = { navController.popBackStack() },
                )
            }

            composable<CloseraRoute.MainShell> { backStackEntry ->
                val destination = backStackEntry.toRoute<CloseraRoute.MainShell>()
                val mainShellViewModel: MainShellViewModel = viewModel(
                    factory = CloseraViewModelFactory {
                        MainShellViewModel(
                            authRepository = appContainer.authRepository,
                            conversationRepository = appContainer.conversationRepository,
                            contactRepository = appContainer.contactRepository,
                            userProfileRepository = appContainer.userProfileRepository,
                        )
                    },
                )
                val uiState by mainShellViewModel.uiState.collectAsStateWithLifecycle()
                MainShellScreen(
                    initialTab = destination.initialTab,
                    currentLanguage = currentLanguage,
                    uiState = uiState,
                    onConversationQueryChange = mainShellViewModel::onConversationQueryChange,
                    onConversationFilterChange = mainShellViewModel::onConversationFilterChange,
                    onContactQueryChange = mainShellViewModel::onContactQueryChange,
                    onOpenSettings = {
                        navController.navigate(CloseraRoute.Settings) {
                            launchSingleTop = true
                        }
                    },
                    onOpenLanguage = {
                        navController.navigate(CloseraRoute.LanguageSelection) {
                            launchSingleTop = true
                        }
                    },
                    onOpenSignIn = {
                        navController.navigate(CloseraRoute.Login) {
                            launchSingleTop = true
                        }
                    },
                    onOpenCreateAccount = {
                        navController.navigate(CloseraRoute.CreateAccount) {
                            launchSingleTop = true
                        }
                    },
                )
            }

            composable<CloseraRoute.Settings> {
                SettingsScreen(
                    currentLanguage = currentLanguage,
                    onOpenLanguageSelection = {
                        navController.navigate(CloseraRoute.LanguageSelection) {
                            launchSingleTop = true
                        }
                    },
                    onOpenAuthWelcome = {
                        navController.navigate(CloseraRoute.Welcome) {
                            launchSingleTop = true
                        }
                    },
                    onNavigateBack = { navController.popBackStack() },
                )
            }

            composable<CloseraRoute.LanguageSelection> {
                LanguageSelectionScreen(
                    selectedLanguage = currentLanguage,
                    onSelectLanguage = languageViewModel::selectLanguage,
                    onNavigateBack = { navController.popBackStack() },
                )
            }
        }
    }
}
