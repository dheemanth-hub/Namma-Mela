package com.example.nammamela.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.automirrored.filled.StarHalf
import androidx.compose.material.icons.outlined.StarOutline
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.nammamela.ui.theme.GoldLight
import com.example.nammamela.ui.theme.OutlineVariant

/**
 * Rating Bar Component.
 * Interactive star rating input (1-5 stars) with half-star display.
 * Uses gold color for filled stars matching the theater theme.
 */
@Composable
fun RatingBar(
    rating: Float,
    onRatingChanged: (Float) -> Unit,
    modifier: Modifier = Modifier,
    starCount: Int = 5,
    starSize: Dp = 36.dp
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        for (i in 1..starCount) {
            val icon = when {
                i <= rating -> Icons.Filled.Star
                i - 0.5f <= rating -> Icons.AutoMirrored.Filled.StarHalf
                else -> Icons.Outlined.StarOutline
            }

            Icon(
                imageVector = icon,
                contentDescription = "Star $i",
                tint = if (i <= rating || i - 0.5f <= rating) GoldLight else OutlineVariant,
                modifier = Modifier
                    .size(starSize)
                    .clickable { onRatingChanged(i.toFloat()) }
            )
        }

        Spacer(modifier = Modifier.width(8.dp))

        // Rating text
        if (rating > 0f) {
            Text(
                text = String.format("%.1f", rating),
                style = MaterialTheme.typography.titleMedium,
                color = GoldLight
            )
        }
    }
}
