package com.example.asgproxy.ui.theme
import androidx.compose.animation.core.InfiniteRepeatableSpec
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.unit.IntSize

@Composable
fun AnimatedGradientBackground(
    content: @Composable () -> Unit
) {
    val infiniteTransition = rememberInfiniteTransition(label = "gradientAnimation")
    val gradientSize = infiniteTransition.animateFloat(
        initialValue = 0.5f,
        targetValue = 1.5f,
        animationSpec = InfiniteRepeatableSpec(
            animation = tween(durationMillis = 5000),
            repeatMode = RepeatMode.Reverse
        ), label = "gradientSize"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.radialGradient(
                    colors = listOf(
                        PurpleLight,    // Центр градиента
                        AccentTurquoise // Внешняя часть
                    ),
                    center = Offset.Unspecified, // По умолчанию центр (середина экрана)
                    radius = gradientSize.value * 1000f, // Анимируемый радиус
                    //colorStops = listOf(0.3f, 1f) // Позиции цветов (30% - PurpleLight, 100% - AccentTurquoise)
                )
            )
    ) {
        content()
    }
}