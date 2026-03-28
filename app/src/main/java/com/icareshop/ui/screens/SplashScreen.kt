package com.icareshop.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.icareshop.ui.theme.CreamBackground
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(
    onSplashComplete: () -> Unit
) {
    val scale = remember { Animatable(0f) }
    
    LaunchedEffect(key1 = true) {
        scale.animateTo(
            targetValue = 1f,
            animationSpec = tween(
                durationMillis = 800,
                easing = {
                    OvershootInterpolator(2f).getInterpolation(it)
                }
            )
        )
        delay(1500)
        onSplashComplete()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(CreamBackground),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(com.icareshop.R.drawable.ic_splash),
            contentDescription = "Logo",
            modifier = Modifier
                .size(180.dp)
                .scale(scale.value),
            contentScale = ContentScale.Fit
        )
    }
}

private class OvershootInterpolator(private val tension: Float) {
    fun getInterpolation(input: Float): Float {
        return (input - 1f) * (input - 1f) * ((tension + 1f) * (input - 1f) + tension) + 1f
    }
}
