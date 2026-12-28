package com.treinetic.shopease.ui.fragments.profile.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.LocalOffer
import androidx.compose.material.icons.outlined.LocalShipping
import androidx.compose.material.icons.outlined.MarkEmailUnread
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import com.treinetic.shopease.ui.components.SectionCard
import com.treinetic.shopease.ui.components.SettingSwitchRow
import com.treinetic.shopease.ui.fragments.profile.model.ProfileUiState

@Composable
fun SettingsCard(
    uiState: ProfileUiState,
    onOrderUpdatesChange: (Boolean) -> Unit,
    onPromotionsChange: (Boolean) -> Unit,
    onNewsletterChange: (Boolean) -> Unit
) {
    SectionCard(title = "Notifications") {
        SettingSwitchRow(
            icon = Icons.Outlined.LocalShipping,
            title = "Order updates",
            subtitle = "Get notified when your order ships",
            checked = uiState.orderUpdatesEnabled,
            onCheckedChange = onOrderUpdatesChange
        )
        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
        SettingSwitchRow(
            icon = Icons.Outlined.LocalOffer,
            title = "Promotions",
            subtitle = "Deals and discounts picked for you",
            checked = uiState.promotionsEnabled,
            onCheckedChange = onPromotionsChange
        )
        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
        SettingSwitchRow(
            icon = Icons.Outlined.MarkEmailUnread,
            title = "Newsletter",
            subtitle = "A weekly email with new arrivals",
            checked = uiState.newsletterEnabled,
            onCheckedChange = onNewsletterChange
        )
    }
}
