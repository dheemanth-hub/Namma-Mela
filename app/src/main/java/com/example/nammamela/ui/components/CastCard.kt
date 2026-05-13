package com.example.nammamela.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.nammamela.data.model.CastMember
import com.example.nammamela.ui.theme.*

/**
 * Cast Card Component.
 * Displays actor information with avatar, name, and role.
 * Main characters get a gold border highlight.
 */
@Composable
fun CastCard(
    castMember: CastMember,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = DarkSurfaceHigh),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Actor Avatar
            Box(
                modifier = Modifier
                    .size(64.dp)
                    .clip(CircleShape)
                    .background(
                        brush = Brush.radialGradient(
                            colors = if (castMember.isMainCharacter)
                                listOf(Gold.copy(alpha = 0.3f), DarkPurple)
                            else listOf(Maroon.copy(alpha = 0.3f), DarkSurfaceContainer)
                        )
                    )
                    .then(
                        if (castMember.isMainCharacter)
                            Modifier.border(2.dp, Gold, CircleShape)
                        else Modifier.border(1.dp, OutlineVariant, CircleShape)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = castMember.imageUrl.ifEmpty { "🎭" },
                    fontSize = 28.sp
                )
            }

            // Actor Info
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = castMember.actorName,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = castMember.roleName,
                    style = MaterialTheme.typography.bodyMedium,
                    color = GoldLight.copy(alpha = 0.85f),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            // Main character badge
            if (castMember.isMainCharacter) {
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = Gold.copy(alpha = 0.15f),
                    modifier = Modifier.border(
                        1.dp, Gold.copy(alpha = 0.4f), RoundedCornerShape(8.dp)
                    )
                ) {
                    Text(
                        text = "⭐ Lead",
                        style = MaterialTheme.typography.labelSmall,
                        color = GoldLight,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }
    }
}
