package com.friendradar.app.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.friendradar.app.nearby.NearbyUser
import com.friendradar.app.nearby.ProximityLevel
import com.friendradar.app.nearby.rssiToProximity
import com.friendradar.app.ui.theme.AccentOrange
import com.friendradar.app.ui.theme.AccentRed
import com.friendradar.app.ui.theme.DarkCard
import com.friendradar.app.ui.theme.RadarGreen
import com.friendradar.app.ui.theme.RadarGreenGlow
import com.friendradar.app.ui.theme.TextMuted
import com.friendradar.app.ui.theme.TextPrimary
import com.friendradar.app.ui.theme.TextSecondary

@Composable
fun NearbyUserCard(
    user: NearbyUser,
    modifier: Modifier = Modifier
) {
    val proximity = rssiToProximity(user.rssi)

    val proximityColor = when (proximity) {
        ProximityLevel.VERY_CLOSE -> RadarGreenGlow
        ProximityLevel.NEARBY -> AccentOrange
        ProximityLevel.FAR -> AccentRed
    }

    val proximityLabel = when (proximity) {
        ProximityLevel.VERY_CLOSE -> "Very Close"
        ProximityLevel.NEARBY -> "Nearby"
        ProximityLevel.FAR -> "Far"
    }

    val initial = user.displayName.firstOrNull()?.uppercase() ?: "?"

    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(DarkCard)
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Box(
            modifier = Modifier
                .size(44.dp)
                .clip(CircleShape)
                .background(proximityColor.copy(alpha = 0.15f)),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = initial,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = proximityColor
            )
        }

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = user.displayName,
                style = MaterialTheme.typography.titleMedium,
                color = TextPrimary
            )
            Text(
                text = "$proximityLabel  |  ${user.rssi} dBm",
                style = MaterialTheme.typography.bodySmall,
                color = TextSecondary
            )
        }

        Box(
            modifier = Modifier
                .size(10.dp)
                .clip(CircleShape)
                .background(proximityColor)
        )
    }
}
