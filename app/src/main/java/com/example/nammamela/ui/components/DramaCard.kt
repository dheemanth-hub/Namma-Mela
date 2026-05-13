package com.example.nammamela.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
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
import com.example.nammamela.data.model.Play
import com.example.nammamela.ui.theme.*

/**
 * Drama Card — "Stage Card" component.
 * Inspired by Stitch MCP: Maroon background, rounded corners, thin Gold top-border.
 * Used for drama listings, tonight's play banner, and trending items.
 */
@Composable
fun DramaCard(
    play: Play,
    modifier: Modifier = Modifier,
    isFeatured: Boolean = false,
    onClick: () -> Unit = {}
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .then(
                if (isFeatured) Modifier.border(
                    width = 2.dp,
                    brush = Brush.horizontalGradient(listOf(Gold, DeepOrange)),
                    shape = RoundedCornerShape(16.dp)
                ) else Modifier
            ),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = DarkSurfaceHigh
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = if (isFeatured) 8.dp else 4.dp
        ),
        onClick = onClick
    ) {
        Column {
            // Gold top accent border
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(3.dp)
                    .background(
                        brush = Brush.horizontalGradient(
                            listOf(Gold, DeepOrange, Gold)
                        )
                    )
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.Top
            ) {
                // Play poster emoji/icon
                Box(
                    modifier = Modifier
                        .size(if (isFeatured) 80.dp else 64.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(
                            brush = Brush.verticalGradient(
                                listOf(MaroonDark, DarkPurple)
                            )
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = play.posterUrl.ifEmpty { "🎭" },
                        fontSize = if (isFeatured) 36.sp else 28.sp
                    )
                }

                Spacer(modifier = Modifier.width(16.dp))

                // Play details
                Column(modifier = Modifier.weight(1f)) {
                    // Genre chip
                    if (play.genre.isNotEmpty()) {
                        Surface(
                            shape = RoundedCornerShape(4.dp),
                            color = DeepOrange.copy(alpha = 0.2f)
                        ) {
                            Text(
                                text = play.genre,
                                style = MaterialTheme.typography.labelSmall,
                                color = DeepOrangeLight,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                    }

                    Text(
                        text = play.playName,
                        style = if (isFeatured) MaterialTheme.typography.headlineSmall
                        else MaterialTheme.typography.titleMedium,
                        color = GoldLight,
                        fontWeight = FontWeight.Bold,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    // Venue
                    Text(
                        text = "📍 ${play.venue}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Spacer(modifier = Modifier.height(4.dp))

                    // Timing & Duration
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Text(
                            text = "🕐 ${play.timing}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            text = "⏱ ${play.duration}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    // Description (only for featured)
                    if (isFeatured && play.description.isNotEmpty()) {
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = play.description,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.8f),
                            maxLines = 3,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }
        }
    }
}

/**
 * Compact Drama Card for trending/horizontal scroll sections.
 */
@Composable
fun CompactDramaCard(
    play: Play,
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {}
) {
    Card(
        modifier = modifier.width(180.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = DarkSurfaceHigh),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        onClick = onClick
    ) {
        Column {
            // Gold accent
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(2.dp)
                    .background(Gold)
            )

            Column(modifier = Modifier.padding(12.dp)) {
                // Poster
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(80.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(
                            brush = Brush.verticalGradient(listOf(MaroonDark, DarkPurple))
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(text = play.posterUrl.ifEmpty { "🎭" }, fontSize = 32.sp)
                }

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = play.playName,
                    style = MaterialTheme.typography.titleSmall,
                    color = GoldLight,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = play.timing,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                if (play.genre.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(4.dp))
                    Surface(
                        shape = RoundedCornerShape(4.dp),
                        color = DeepOrange.copy(alpha = 0.15f)
                    ) {
                        Text(
                            text = play.genre,
                            style = MaterialTheme.typography.labelSmall,
                            color = DeepOrangeLight,
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                        )
                    }
                }
            }
        }
    }
}
