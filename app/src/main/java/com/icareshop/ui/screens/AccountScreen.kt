package com.icareshop.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.icareshop.ui.theme.*
import com.icareshop.viewmodel.MainViewModel

@Composable
fun AccountScreen(
    viewModel: MainViewModel = viewModel(),
    onEditProfileClick: () -> Unit,
    onLogoutClick: () -> Unit,
    onMenuItemClick: (String) -> Unit
) {
    val user by viewModel.user

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CreamBackground)
    ) {
        // Top Bar
        AccountTopBar()

        Spacer(modifier = Modifier.height(16.dp))

        // Profile Section
        ProfileSection(
            user = user,
            onEditClick = onEditProfileClick
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Menu Items
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
        ) {
            // Orders Section
            MenuItem(
                icon = Icons.Default.ShoppingBag,
                title = "My order",
                badge = "4",
                onClick = { onMenuItemClick("orders") }
            )

            MenuItem(
                icon = Icons.Default.Payment,
                title = "payment method",
                onClick = { onMenuItemClick("payment") }
            )

            MenuItem(
                icon = Icons.Default.LocationOn,
                title = "shipping address",
                onClick = { onMenuItemClick("shipping") }
            )

            HorizontalDivider(
                modifier = Modifier.padding(vertical = 8.dp),
                color = DividerColor
            )

            // Support Section
            MenuItem(
                icon = Icons.Default.Help,
                title = "FQA",
                onClick = { onMenuItemClick("faq") }
            )

            MenuItem(
                icon = Icons.Default.Group,
                title = "invite friends",
                onClick = { onMenuItemClick("invite") }
            )

            MenuItem(
                icon = Icons.Default.Settings,
                title = "settings",
                onClick = { onMenuItemClick("settings") }
            )

            HorizontalDivider(
                modifier = Modifier.padding(vertical = 8.dp),
                color = DividerColor
            )

            // Logout
            MenuItem(
                icon = Icons.AutoMirrored.Filled.ExitToApp,
                title = "Logout",
                titleColor = PrimaryRed,
                onClick = onLogoutClick
            )
        }
    }
}

@Composable
fun AccountTopBar() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 16.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "Account",
            style = MaterialTheme.typography.headlineSmall,
            color = TextPrimary,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
fun ProfileSection(
    user: com.icareshop.data.User,
    onEditClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Avatar
        Box(
            modifier = Modifier.size(80.dp)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .clip(CircleShape)
                    .background(PrimaryRed.copy(alpha = 0.1f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = "Profile",
                    tint = PrimaryRed,
                    modifier = Modifier.size(40.dp)
                )
            }

            // Camera icon overlay
            Box(
                modifier = Modifier
                    .size(28.dp)
                    .align(Alignment.BottomEnd)
                    .offset(x = (-4).dp, y = (-4).dp)
                    .background(PrimaryRed, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.CameraAlt,
                    contentDescription = "Change photo",
                    tint = White,
                    modifier = Modifier.size(16.dp)
                )
            }
        }

        Spacer(modifier = Modifier.width(16.dp))

        // User Info
        Column(
            modifier = Modifier.weight(1f)
        ) {
            Text(
                text = user.name,
                style = MaterialTheme.typography.titleLarge,
                color = TextPrimary,
                fontWeight = FontWeight.SemiBold
            )

            Text(
                text = user.phone,
                style = MaterialTheme.typography.bodyMedium,
                color = TextSecondary,
                modifier = Modifier.padding(top = 4.dp)
            )

            Text(
                text = user.email,
                style = MaterialTheme.typography.bodyMedium,
                color = TextSecondary
            )
        }

        // Edit Button
        IconButton(onClick = onEditClick) {
            Icon(
                imageVector = Icons.Default.Edit,
                contentDescription = "Edit profile",
                tint = PrimaryRed,
                modifier = Modifier.size(24.dp)
            )
        }
    }
}

@Composable
fun MenuItem(
    icon: ImageVector,
    title: String,
    badge: String? = null,
    titleColor: androidx.compose.ui.graphics.Color = TextPrimary,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = title,
            tint = TextSecondary,
            modifier = Modifier.size(24.dp)
        )

        Spacer(modifier = Modifier.width(16.dp))

        Text(
            text = title,
            style = MaterialTheme.typography.bodyLarge,
            color = titleColor,
            modifier = Modifier.weight(1f)
        )

        badge?.let {
            Text(
                text = it,
                style = MaterialTheme.typography.bodyMedium,
                color = PrimaryRed,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.width(8.dp))
        }

        Icon(
            imageVector = Icons.Default.ChevronRight,
            contentDescription = "Navigate",
            tint = TextHint,
            modifier = Modifier.size(24.dp)
        )
    }
}
