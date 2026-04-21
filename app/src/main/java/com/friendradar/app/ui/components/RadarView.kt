package com.friendradar.app.ui.components

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import com.friendradar.app.nearby.NearbyUser
import com.friendradar.app.nearby.rssiToProximity
import com.friendradar.app.nearby.ProximityLevel
import com.friendradar.app.ui.theme.RadarGreen
import com.friendradar.app.ui.theme.RadarGreenDim
import com.friendradar.app.ui.theme.RadarGreenFaint
import com.friendradar.app.ui.theme.RadarGreenGlow
import com.friendradar.app.ui.theme.DarkBg
import com.friendradar.app.ui.theme.TextMuted
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun RadarView(
    nearbyUsers: List<NearbyUser>,
    modifier: Modifier = Modifier
) {
    val infiniteTransition = rememberInfiniteTransition(label = "radar")

    val sweepAngle by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 3000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "sweep"
    )

    val pulseAlpha by infiniteTransition.animateFloat(
        initialValue = 0.15f,
        targetValue = 0.6f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1500, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulse"
    )

    Canvas(
        modifier = modifier
            .fillMaxWidth()
            .aspectRatio(1f)
    ) {
        val center = Offset(size.width / 2f, size.height / 2f)
        val maxRadius = size.minDimension / 2f * 0.9f

        drawConcentricRings(center, maxRadius)
        drawCrosshair(center, maxRadius)
        drawSweepLine(center, maxRadius, sweepAngle)
        drawCenterDot(center, pulseAlpha)
        drawNearbyDots(center, maxRadius, nearbyUsers)
    }
}

private fun DrawScope.drawConcentricRings(center: Offset, maxRadius: Float) {
    val ringCount = 3
    for (i in 1..ringCount) {
        val fraction = i.toFloat() / ringCount
        val radius = maxRadius * fraction
        val alpha = 0.12f + (0.08f * (ringCount - i))
        drawCircle(
            color = RadarGreen.copy(alpha = alpha),
            radius = radius,
            center = center,
            style = Stroke(width = 1.5f)
        )
    }
    drawCircle(
        color = RadarGreenFaint,
        radius = maxRadius * 0.02f,
        center = center,
        style = Stroke(width = 1f)
    )
}

private fun DrawScope.drawCrosshair(center: Offset, maxRadius: Float) {
    val color = TextMuted.copy(alpha = 0.2f)
    drawLine(
        color = color,
        start = Offset(center.x - maxRadius, center.y),
        end = Offset(center.x + maxRadius, center.y),
        strokeWidth = 0.8f
    )
    drawLine(
        color = color,
        start = Offset(center.x, center.y - maxRadius),
        end = Offset(center.x, center.y + maxRadius),
        strokeWidth = 0.8f
    )
}

private fun DrawScope.drawSweepLine(center: Offset, maxRadius: Float, angleDeg: Float) {
    val angleRad = angleDeg * (PI / 180f).toFloat()
    val endX = center.x + maxRadius * cos(angleRad)
    val endY = center.y + maxRadius * sin(angleRad)

    val trailAngleStart = (angleDeg - 30f) * (PI / 180f).toFloat()
    val trailX = center.x + maxRadius * 0.5f * cos(trailAngleStart)
    val trailY = center.y + maxRadius * 0.5f * sin(trailAngleStart)

    drawLine(
        brush = Brush.linearGradient(
            colors = listOf(RadarGreen.copy(alpha = 0.0f), RadarGreen.copy(alpha = 0.7f)),
            start = center,
            end = Offset(endX, endY)
        ),
        start = center,
        end = Offset(endX, endY),
        strokeWidth = 2f,
        cap = StrokeCap.Round
    )

    drawLine(
        color = RadarGreenFaint.copy(alpha = 0.15f),
        start = center,
        end = Offset(trailX, trailY),
        strokeWidth = 1f,
        cap = StrokeCap.Round
    )
}

private fun DrawScope.drawCenterDot(center: Offset, pulseAlpha: Float) {
    drawCircle(
        color = RadarGreenGlow.copy(alpha = pulseAlpha),
        radius = 14f,
        center = center
    )
    drawCircle(
        color = RadarGreen,
        radius = 7f,
        center = center
    )
    drawCircle(
        color = DarkBg,
        radius = 3f,
        center = center
    )
}

private fun DrawScope.drawNearbyDots(
    center: Offset,
    maxRadius: Float,
    nearbyUsers: List<NearbyUser>
) {
    if (nearbyUsers.isEmpty()) return

    nearbyUsers.forEachIndexed { index, user ->
        val proximity = rssiToProximity(user.rssi)
        val distanceFraction = when (proximity) {
            ProximityLevel.VERY_CLOSE -> 0.2f + (index % 3) * 0.05f
            ProximityLevel.NEARBY -> 0.45f + (index % 3) * 0.05f
            ProximityLevel.FAR -> 0.7f + (index % 3) * 0.05f
        }
        val angleDeg = (index * 137.5f) % 360f
        val angleRad = angleDeg * (PI / 180f).toFloat()
        val distance = maxRadius * distanceFraction

        val dotCenter = Offset(
            x = center.x + distance * cos(angleRad),
            y = center.y + distance * sin(angleRad)
        )

        val dotColor = when (proximity) {
            ProximityLevel.VERY_CLOSE -> RadarGreenGlow
            ProximityLevel.NEARBY -> RadarGreenDim
            ProximityLevel.FAR -> RadarGreen.copy(alpha = 0.4f)
        }

        drawCircle(
            color = dotColor.copy(alpha = 0.3f),
            radius = 16f,
            center = dotCenter
        )
        drawCircle(
            color = dotColor,
            radius = 8f,
            center = dotCenter
        )
    }
}
