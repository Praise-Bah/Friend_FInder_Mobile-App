package com.friendradar.app.ui.screens

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Radar
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.friendradar.app.ui.theme.DarkBg
import com.friendradar.app.ui.theme.DarkSurface
import com.friendradar.app.ui.theme.RadarGreen
import com.friendradar.app.ui.theme.RadarGreenFaint
import com.friendradar.app.ui.theme.RadarGreenGlow
import com.friendradar.app.ui.theme.TextMuted
import com.friendradar.app.ui.theme.TextPrimary
import com.friendradar.app.ui.theme.TextSecondary

@Composable
fun LoginScreen(
    isProcessing: Boolean,
    onSignInClick: () -> Unit
) {
    val infiniteTransition = rememberInfiniteTransition(label = "loginPulse")
    val pulseRadius by infiniteTransition.animateFloat(
        initialValue = 0.3f,
        targetValue = 0.8f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 2500, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulse"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(DarkBg, DarkSurface, DarkBg)
                )
            )
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val center = Offset(size.width / 2f, size.height * 0.35f)
            for (i in 1..4) {
                val radius = size.minDimension * 0.12f * i * pulseRadius
                drawCircle(
                    color = RadarGreenFaint.copy(alpha = 0.06f / i),
                    radius = radius,
                    center = center,
                    style = Stroke(width = 1f)
                )
            }
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = Icons.Filled.Radar,
                contentDescription = null,
                modifier = Modifier.size(72.dp),
                tint = RadarGreen
            )

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "FriendRadar",
                style = MaterialTheme.typography.displayLarge,
                color = TextPrimary
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Discover friends nearby",
                style = MaterialTheme.typography.bodyLarge,
                color = TextSecondary
            )

            Spacer(modifier = Modifier.height(48.dp))

            Text(
                text = "Sign in to start broadcasting your\npresence and finding nearby friends.",
                style = MaterialTheme.typography.bodyMedium,
                color = TextMuted,
                textAlign = TextAlign.Center,
                lineHeight = MaterialTheme.typography.bodyMedium.lineHeight
            )

            Spacer(modifier = Modifier.height(32.dp))

            Button(
                onClick = onSignInClick,
                enabled = !isProcessing,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = RadarGreen,
                    contentColor = DarkBg,
                    disabledContainerColor = RadarGreen.copy(alpha = 0.4f),
                    disabledContentColor = DarkBg.copy(alpha = 0.5f)
                )
            ) {
                if (isProcessing) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(22.dp),
                        color = DarkBg,
                        strokeWidth = 2.dp
                    )
                } else {
                    Text(
                        text = "Continue with Google",
                        style = MaterialTheme.typography.labelLarge
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "No account data leaves your device",
                style = MaterialTheme.typography.bodySmall,
                color = TextMuted
            )
        }
    }
}
