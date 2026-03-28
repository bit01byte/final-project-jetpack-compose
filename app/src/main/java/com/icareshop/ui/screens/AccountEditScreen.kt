package com.icareshop.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.icareshop.ui.theme.*
import com.icareshop.viewmodel.MainViewModel

@Composable
fun AccountEditScreen(
    viewModel: MainViewModel = viewModel(),
    onBackClick: () -> Unit,
    onSaveClick: () -> Unit
) {
    val user by viewModel.user

    var name by remember { mutableStateOf(user.name) }
    var phone by remember { mutableStateOf(user.phone) }
    var email by remember { mutableStateOf(user.email) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CreamBackground)
    ) {
        // Top Bar
        AccountEditTopBar(onCloseClick = onBackClick)

        Spacer(modifier = Modifier.height(24.dp))

        // Form Fields
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp)
        ) {
            // Name Field
            FormField(
                label = "Your Name",
                value = name,
                onValueChange = { name = it }
            )

            Spacer(modifier = Modifier.height(20.dp))

            // Phone Field
            FormField(
                label = "Your Phone number",
                value = phone,
                onValueChange = { phone = it },
                keyboardType = KeyboardType.Phone
            )

            Spacer(modifier = Modifier.height(20.dp))

            // Email Field
            FormField(
                label = "Your Email Address",
                value = email,
                onValueChange = { email = it },
                keyboardType = KeyboardType.Email
            )

            Spacer(modifier = Modifier.height(32.dp))

            // Done Button
            Button(
                onClick = {
                    viewModel.updateUser(name, phone, email)
                    onSaveClick()
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = PrimaryRed)
            ) {
                Text(
                    text = "Done",
                    style = MaterialTheme.typography.titleMedium,
                    color = White
                )
            }
        }
    }
}

@Composable
fun AccountEditTopBar(
    onCloseClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 16.dp)
    ) {
        // Close button
        IconButton(
            onClick = onCloseClick,
            modifier = Modifier.align(Alignment.CenterEnd)
        ) {
            Icon(
                imageVector = Icons.Default.Close,
                contentDescription = "Close",
                tint = PrimaryRed,
                modifier = Modifier.size(28.dp)
            )
        }

        // Handle indicator (for bottom sheet style)
        Box(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .width(40.dp)
                .height(4.dp)
                .background(TextHint.copy(alpha = 0.5f), RoundedCornerShape(2.dp))
        )
    }
}

@Composable
fun FormField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    keyboardType: KeyboardType = KeyboardType.Text
) {
    Column {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyLarge,
            color = TextPrimary,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = PrimaryRed,
                unfocusedBorderColor = DividerColor,
                focusedContainerColor = CreamLight,
                unfocusedContainerColor = CreamLight
            ),
            singleLine = true
        )
    }
}
