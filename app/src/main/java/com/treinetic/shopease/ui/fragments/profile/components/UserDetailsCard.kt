package com.treinetic.shopease.ui.fragments.profile.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.Phone
import androidx.compose.runtime.Composable
import com.treinetic.shopease.model.UserProfile
import com.treinetic.shopease.ui.components.InfoRow
import com.treinetic.shopease.ui.components.SectionCard

@Composable
fun UserDetailsCard(user: UserProfile) {
    SectionCard(title = "Personal details") {
        InfoRow(icon = Icons.Outlined.Email, label = "Email", value = user.email)
        InfoRow(icon = Icons.Outlined.Phone, label = "Phone", value = user.phone)
        InfoRow(icon = Icons.Outlined.LocationOn, label = "Address", value = user.address)
        InfoRow(icon = Icons.Outlined.CalendarMonth, label = "Member since", value = user.memberSince)
    }
}
