package com.treinetic.shopease.ui.fragments.profile.composable

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.treinetic.shopease.core.theme.Dimens
import com.treinetic.shopease.ui.components.TopHeader
import com.treinetic.shopease.ui.fragments.profile.ProfileViewModel
import com.treinetic.shopease.ui.fragments.profile.components.LogoutButton
import com.treinetic.shopease.ui.fragments.profile.components.ProfileHeader
import com.treinetic.shopease.ui.fragments.profile.components.SettingsCard
import com.treinetic.shopease.ui.fragments.profile.components.UserDetailsCard
import com.treinetic.shopease.ui.fragments.profile.model.ProfileUiState

@Composable
fun ProfileScreen(
    viewModel: ProfileViewModel,
    onBackClick: () -> Unit,
    onLogout: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    var showLogoutDialog by rememberSaveable { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        TopHeader(title = "Profile", onBackClick = onBackClick)

        BoxWithConstraints(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.TopCenter
        ) {
            val isWideScreen = maxWidth >= Dimens.TwoPaneBreakpoint
            val contentModifier = Modifier
                .widthIn(max = Dimens.ContentMaxWidth)
                .fillMaxWidth()

            if (isWideScreen) {
                WideProfileLayout(
                    uiState = uiState,
                    viewModel = viewModel,
                    onLogoutClick = { showLogoutDialog = true },
                    modifier = contentModifier
                )
            } else {
                CompactProfileLayout(
                    uiState = uiState,
                    viewModel = viewModel,
                    onLogoutClick = { showLogoutDialog = true },
                    modifier = contentModifier
                )
            }
        }
    }

    if (showLogoutDialog) {
        AlertDialog(
            onDismissRequest = { showLogoutDialog = false },
            title = { Text(text = "Log out?") },
            text = { Text(text = "You will need to sign in again to place orders.") },
            confirmButton = {
                TextButton(
                    onClick = {
                        showLogoutDialog = false
                        onLogout()
                    }
                ) {
                    Text(text = "Log out", color = MaterialTheme.colorScheme.error)
                }
            },
            dismissButton = {
                TextButton(onClick = { showLogoutDialog = false }) {
                    Text(text = "Cancel")
                }
            }
        )
    }
}

@Composable
private fun CompactProfileLayout(
    uiState: ProfileUiState,
    viewModel: ProfileViewModel,
    onLogoutClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .verticalScroll(rememberScrollState())
            .navigationBarsPadding()
            .padding(Dimens.SpaceLarge),
        verticalArrangement = Arrangement.spacedBy(Dimens.SpaceLarge)
    ) {
        ProfileHeader(
            initials = uiState.user.initials,
            fullName = uiState.user.fullName,
            email = uiState.user.email
        )
        UserDetailsCard(user = uiState.user)
        SettingsCard(
            uiState = uiState,
            onOrderUpdatesChange = viewModel::onOrderUpdatesChange,
            onPromotionsChange = viewModel::onPromotionsChange,
            onNewsletterChange = viewModel::onNewsletterChange
        )
        LogoutButton(onClick = onLogoutClick)
    }
}

@Composable
private fun WideProfileLayout(
    uiState: ProfileUiState,
    viewModel: ProfileViewModel,
    onLogoutClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .navigationBarsPadding()
            .padding(horizontal = Dimens.SpaceXLarge),
        horizontalArrangement = Arrangement.spacedBy(Dimens.SpaceXLarge)
    ) {
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(vertical = Dimens.SpaceLarge),
            verticalArrangement = Arrangement.spacedBy(Dimens.SpaceLarge)
        ) {
            ProfileHeader(
                initials = uiState.user.initials,
                fullName = uiState.user.fullName,
                email = uiState.user.email
            )
            UserDetailsCard(user = uiState.user)
        }
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(vertical = Dimens.SpaceLarge),
            verticalArrangement = Arrangement.spacedBy(Dimens.SpaceLarge)
        ) {
            SettingsCard(
                uiState = uiState,
                onOrderUpdatesChange = viewModel::onOrderUpdatesChange,
                onPromotionsChange = viewModel::onPromotionsChange,
                onNewsletterChange = viewModel::onNewsletterChange
            )
            LogoutButton(onClick = onLogoutClick)
        }
    }
}
