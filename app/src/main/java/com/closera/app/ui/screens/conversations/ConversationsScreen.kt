package com.closera.app.ui.screens.conversations

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Forum
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.closera.app.domain.model.BackendResult
import com.closera.app.domain.model.ConversationSummary
import com.closera.app.ui.components.AdaptiveContentContainer
import com.closera.app.ui.components.BackendPendingBanner
import com.closera.app.ui.components.CloseraEmptyState
import com.closera.app.ui.viewmodel.ConversationFilter
import com.example.R

@Composable
fun ConversationsScreen(
    query: String,
    selectedFilter: ConversationFilter,
    conversationsResult: BackendResult<List<ConversationSummary>>,
    onQueryChange: (String) -> Unit,
    onFilterChange: (ConversationFilter) -> Unit,
    onNewConversationClick: () -> Unit,
) {
    Box(modifier = Modifier.fillMaxSize()) {
        AdaptiveContentContainer(modifier = Modifier.fillMaxSize()) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 20.dp, vertical = 16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                Text(
                    text = stringResource(R.string.conversations_title),
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onBackground,
                )

                OutlinedTextField(
                    value = query,
                    onValueChange = onQueryChange,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("conversations_search_input"),
                    placeholder = { Text(stringResource(R.string.conversations_search_hint)) },
                    leadingIcon = {
                        Icon(imageVector = Icons.Outlined.Search, contentDescription = null)
                    },
                    singleLine = true,
                    shape = MaterialTheme.shapes.large,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = MaterialTheme.colorScheme.surfaceContainerLowest,
                        unfocusedContainerColor = MaterialTheme.colorScheme.surfaceContainerLowest,
                    ),
                )

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    FilterChip(
                        selected = selectedFilter == ConversationFilter.ALL,
                        onClick = { onFilterChange(ConversationFilter.ALL) },
                        label = { Text(stringResource(R.string.conversations_filter_all)) },
                        modifier = Modifier.testTag("conversations_filter_all"),
                    )
                    FilterChip(
                        selected = selectedFilter == ConversationFilter.UNREAD,
                        onClick = { onFilterChange(ConversationFilter.UNREAD) },
                        label = { Text(stringResource(R.string.conversations_filter_unread)) },
                        modifier = Modifier.testTag("conversations_filter_unread"),
                    )
                    FilterChip(
                        selected = selectedFilter == ConversationFilter.GROUPS,
                        onClick = { onFilterChange(ConversationFilter.GROUPS) },
                        label = { Text(stringResource(R.string.conversations_filter_groups)) },
                        modifier = Modifier.testTag("conversations_filter_groups"),
                    )
                }

                if (conversationsResult is BackendResult.NotConfigured) {
                    BackendPendingBanner(
                        title = stringResource(R.string.backend_pending_title),
                        body = stringResource(R.string.backend_pending_messaging_body),
                    )
                }

                CloseraEmptyState(
                    icon = Icons.Outlined.Forum,
                    title = stringResource(R.string.conversations_empty_title),
                    body = stringResource(R.string.conversations_empty_body),
                )
            }
        }

        FloatingActionButton(
            onClick = onNewConversationClick,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(20.dp)
                .testTag("conversations_new_fab"),
            containerColor = MaterialTheme.colorScheme.secondary,
            contentColor = MaterialTheme.colorScheme.onSecondary,
        ) {
            Icon(
                imageVector = Icons.Rounded.Edit,
                contentDescription = stringResource(R.string.conversations_new_cd),
            )
        }
    }
}
