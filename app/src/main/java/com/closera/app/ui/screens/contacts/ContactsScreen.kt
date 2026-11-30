package com.closera.app.ui.screens.contacts

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.GroupAdd
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.closera.app.domain.model.BackendResult
import com.closera.app.domain.model.ContactSummary
import com.closera.app.ui.components.AdaptiveContentContainer
import com.closera.app.ui.components.BackendPendingBanner
import com.closera.app.ui.components.CloseraEmptyState
import com.example.R

@Composable
fun ContactsScreen(
    query: String,
    contactsResult: BackendResult<List<ContactSummary>>,
    onQueryChange: (String) -> Unit,
    onAddContactClick: () -> Unit,
) {
    AdaptiveContentContainer(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            Text(
                text = stringResource(R.string.contacts_title),
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onBackground,
            )

            OutlinedTextField(
                value = query,
                onValueChange = onQueryChange,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("contacts_search_input"),
                placeholder = { Text(stringResource(R.string.contacts_search_hint)) },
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

            if (contactsResult is BackendResult.NotConfigured) {
                BackendPendingBanner(
                    title = stringResource(R.string.backend_pending_title),
                    body = stringResource(R.string.backend_pending_contacts_body),
                )
            }

            CloseraEmptyState(
                icon = Icons.Outlined.GroupAdd,
                title = stringResource(R.string.contacts_empty_title),
                body = stringResource(R.string.contacts_empty_body),
                actionLabel = stringResource(R.string.contacts_add_action),
                onActionClick = onAddContactClick,
                actionTestTag = "contacts_add_button",
            )
        }
    }
}
