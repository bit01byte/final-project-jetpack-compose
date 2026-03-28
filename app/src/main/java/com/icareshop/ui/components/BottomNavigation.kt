package com.icareshop.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.icareshop.navigation.BottomNavItem
import com.icareshop.ui.theme.*

@Composable
fun BottomNavigationBar(
    currentRoute: String,
    cartItemCount: Int,
    onNavigate: (String) -> Unit
) {
    val items = listOf(
        BottomNavItem.Home,
        BottomNavItem.Categories,
        BottomNavItem.Cart,
        BottomNavItem.Favorites,
        BottomNavItem.Account
    )

	// Wrap everything in a Column with the background color you want for the "gap"
	Column(
		modifier = Modifier
			.fillMaxWidth()
	) {
		Card(
			modifier = Modifier.fillMaxWidth(),
			shape = androidx.compose.foundation.shape.RoundedCornerShape(
				topStart = 20.dp,
				topEnd = 20.dp
			),
			colors = CardDefaults.cardColors(containerColor = White),
			elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
		) {
			Row(
				modifier = Modifier
					.fillMaxWidth()
					.height(70.dp)
					.padding(horizontal = 8.dp),
				horizontalArrangement = Arrangement.SpaceEvenly,
				verticalAlignment = Alignment.CenterVertically
			) {
				items.forEach { item ->
					val isSelected = currentRoute == item.route
					val icon = getIconForRoute(item.route, isSelected)
	
					BottomNavItem(
						icon = icon,
						isSelected = isSelected,
						badge = if (item.route == "cart" && cartItemCount > 0) cartItemCount.toString() else null,
						onClick = { onNavigate(item.route) }
					)
				}
			}
		}
			// This fills the gap UNDER the card with White to hide the screen content
		Box(
			modifier = Modifier
				.fillMaxWidth()
				.background(White) 
				.windowInsetsPadding(WindowInsets.navigationBars)
		)
	}
}

@Composable
fun BottomNavItem(
    icon: ImageVector,
    isSelected: Boolean,
    badge: String? = null,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .size(56.dp)
            .clip(CircleShape)
            .then(
                if (isSelected) {
                    Modifier.background(PrimaryRed.copy(alpha = 0.1f))
                } else {
                    Modifier
                }
            )
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Box {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = if (isSelected) PrimaryRed else TextSecondary,
                modifier = Modifier.size(28.dp)
            )

            // Badge
            badge?.let {
                Box(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .offset(x = 8.dp, y = (-4).dp)
                        .size(18.dp)
                        .background(PrimaryRed, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = it,
                        style = MaterialTheme.typography.labelSmall,
                        color = White,
                        fontSize = 10.sp
                    )
                }
            }
        }
    }
}

private fun getIconForRoute(route: String, isSelected: Boolean): ImageVector {
    return when (route) {
        "home" -> if (isSelected) Icons.Filled.Home else Icons.Outlined.Home
		"categories" -> if (isSelected) Icons.Filled.ViewCozy else Icons.Outlined.ViewCozy
        "cart" -> if (isSelected) Icons.Filled.ShoppingCart else Icons.Outlined.ShoppingCart
        "favorites" -> if (isSelected) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder
        "account" -> if (isSelected) Icons.Filled.Person else Icons.Outlined.Person
        else -> Icons.Outlined.Home
    }
}
