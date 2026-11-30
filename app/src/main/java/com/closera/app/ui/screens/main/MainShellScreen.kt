package com.closera.app.ui.screens.main

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.Chat
import androidx.compose.material.icons.automirrored.rounded.Chat
import androidx.compose.material.icons.outlined.Contacts
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.PersonOutline
import androidx.compose.material.icons.rounded.Contacts
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.closera.app.domain.model.AppLanguage
import com.closera.app.ui.navigation.MainTab
import com.closera.app.ui.screens.contacts.ContactsScreen
import com.closera.app.ui.screens.conversations.ConversationsScreen
import com.closera.app.ui.screens.home.HomeScreen
import com.closera.app.ui.screens.profile.ProfileScreen
import com.closera.app.ui.viewmodel.ConversationFilter
import com.closera.app.ui.viewmodel.MainShellUiState
import com.example.R
import kotlinx.coroutines.launch

private data class NavTabItem(
    val tab: MainTab,
    val labelRes: Int,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTag: String,
)

@Composable
fun MainShellScreen(
    initialTab: MainTab,
    currentLanguage: AppLanguage,
    uiState: MainShellUiState,
    onConversationQueryChange: (String) -> Unit,
    onConversationFilterChange: (ConversationFilter) -> Unit,
    onContactQueryChange: (String) -> Unit,
    onOpenSettings: () -> Unit,
    onOpenLanguage: () -> Unit,
    onOpenSignIn: () -> Unit,
    onOpenCreateAccount: () -> Unit,
) {
    var activeTab by rememberSaveable { mutableStateOf(initialTab) }
    val snackbarHostState = remember { SnackbarHostState() }
    val coroutineScope = rememberCoroutineScope()
    val pendingMessage = stringResource(R.string.backend_pending_action_snackbar)

    val showBackendPendingSnackbar: () -> Unit = {
        coroutineScope.launch {
            snackbarHostState.showSnackbar(message = pendingMessage)
        }
    }

    BackHandler(enabled = activeTab != MainTab.HOME) {
        activeTab = MainTab.HOME
    }

    val navItems = remember {
        listOf(
            NavTabItem(
                tab = MainTab.HOME,
                labelRes = R.string.nav_home,
                selectedIcon = Icons.Rounded.Home,
                unselectedIcon = Icons.Outlined.Home,
                testTag = "nav_tab_home",
            ),
            NavTabItem(
                tab = MainTab.CONVERSATIONS,
                labelRes = R.string.nav_conversations,
                selectedIcon = Icons.AutoMirrored.Rounded.Chat,
                unselectedIcon = Icons.AutoMirrored.Outlined.Chat,
                testTag = "nav_tab_conversations",
            ),
            NavTabItem(
                tab = MainTab.CONTACTS,
                labelRes = R.string.nav_contacts,
                selectedIcon = Icons.Rounded.Contacts,
                unselectedIcon = Icons.Outlined.Contacts,
                testTag = "nav_tab_contacts",
            ),
            NavTabItem(
                tab = MainTab.PROFILE,
                labelRes = R.string.nav_profile,
                selectedIcon = Icons.Rounded.Person,
                unselectedIcon = Icons.Outlined.PersonOutline,
                testTag = "nav_tab_profile",
            ),
        )
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useNavigationRail = maxWidth >= 600.dp

        Scaffold(
            modifier = Modifier.fillMaxSize(),
            snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
            containerColor = MaterialTheme.colorScheme.background,
            contentWindowInsets = WindowInsets.statusBars,
            bottomBar = {
                if (!useNavigationRail) {
                    NavigationBar(
                        windowInsets = WindowInsets.navigationBars,
                        containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                    ) {
                        navItems.forEach { item ->
                            val selected = activeTab == item.tab
                            val label = stringResource(item.labelRes)
                            NavigationBarItem(
                                selected = selected,
                                onClick = { activeTab = item.tab },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                                        contentDescription = label,
                                    )
                                },
                                label = { Text(text = label) },
                                modifier = Modifier.testTag(item.testTag),
                            )
                        }
                    }
                }
            },
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
            ) {
                if (useNavigationRail) {
                    NavigationRail(
                        modifier = Modifier.windowInsetsPadding(WindowInsets.navigationBars),
                        containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                    ) {
                        navItems.forEach { item ->
                            val selected = activeTab == item.tab
                            val label = stringResource(item.labelRes)
                            NavigationRailItem(
                                selected = selected,
                                onClick = { activeTab = item.tab },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                                        contentDescription = label,
                                    )
                                },
                                label = { Text(text = label) },
                                modifier = Modifier.testTag(item.testTag),
                            )
                        }
                    }
                }

                Box(modifier = Modifier.weight(1f).fillMaxSize()) {
                    when (activeTab) {
                        MainTab.HOME -> HomeScreen(
                            onSelectTab = { activeTab = it },
                            onOpenSettings = onOpenSettings,
                            onOpenLanguage = onOpenLanguage,
                            onOpenSignIn = onOpenSignIn,
                        )

                        MainTab.CONVERSATIONS -> ConversationsScreen(
                            query = uiState.conversationQuery,
                            selectedFilter = uiState.conversationFilter,
                            conversationsResult = uiState.conversationsResult,
                            onQueryChange = onConversationQueryChange,
                            onFilterChange = onConversationFilterChange,
                            onNewConversationClick = showBackendPendingSnackbar,
                        )

                        MainTab.CONTACTS -> ContactsScreen(
                            query = uiState.contactQuery,
                            contactsResult = uiState.contactsResult,
                            onQueryChange = onContactQueryChange,
                            onAddContactClick = showBackendPendingSnackbar,
                        )

                        MainTab.PROFILE -> ProfileScreen(
                            currentLanguage = currentLanguage,
                            onSignInClick = onOpenSignIn,
                            onCreateAccountClick = onOpenCreateAccount,
                            onOpenSettings = onOpenSettings,
                            onOpenLanguage = onOpenLanguage,
                        )
                    }
                }
            }
        }
    }
}
