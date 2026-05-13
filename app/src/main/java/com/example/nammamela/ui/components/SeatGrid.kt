package com.example.nammamela.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.nammamela.data.model.Seat
import com.example.nammamela.ui.theme.*

/**
 * Seat Grid Component.
 * Renders a theater-style seat layout with interactive seat selection.
 * Seats animate between states: Available (green), Selected (gold), Booked (grey).
 */
@Composable
fun SeatGrid(
    seats: List<Seat>,
    selectedSeatIds: Set<Int>,
    onSeatClick: (Seat) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // ── Stage Indicator ──
        Box(
            modifier = Modifier
                .width(240.dp)
                .height(36.dp)
                .clip(RoundedCornerShape(bottomStart = 50.dp, bottomEnd = 50.dp))
                .background(
                    brush = androidx.compose.ui.graphics.Brush.verticalGradient(
                        listOf(DeepOrange, Maroon)
                    )
                ),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "🎭 STAGE 🎭",
                style = MaterialTheme.typography.labelMedium,
                color = GoldLight,
                fontWeight = FontWeight.Bold,
                letterSpacing = 2.sp
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        // ── Seat Grid (5 rows × 8 columns) ──
        val rows = seats.groupBy { it.rowName }.toSortedMap()

        rows.forEach { (rowName, rowSeats) ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Row label
                Text(
                    text = rowName,
                    style = MaterialTheme.typography.labelMedium,
                    color = GoldLight,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.width(24.dp),
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.width(8.dp))

                // Seats in this row
                rowSeats.sortedBy { it.seatNumber }.forEach { seat ->
                    SeatItem(
                        seat = seat,
                        isSelected = seat.id in selectedSeatIds,
                        onClick = { onSeatClick(seat) }
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                }

                Spacer(modifier = Modifier.width(8.dp))

                // Row label (right side)
                Text(
                    text = rowName,
                    style = MaterialTheme.typography.labelMedium,
                    color = GoldLight,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.width(24.dp),
                    textAlign = TextAlign.Center
                )
            }
            Spacer(modifier = Modifier.height(6.dp))
        }

        Spacer(modifier = Modifier.height(20.dp))

        // ── Seat Legend ──
        SeatLegend()
    }
}

/**
 * Individual Seat Item.
 * Animates color based on state: Available, Selected, or Booked.
 */
@Composable
private fun SeatItem(
    seat: Seat,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    val backgroundColor by animateColorAsState(
        targetValue = when {
            seat.isBooked -> SeatBooked
            isSelected -> SeatSelected
            else -> SeatAvailable
        },
        animationSpec = tween(300),
        label = "seatColor"
    )

    val borderColor = when {
        seat.isBooked -> Color.Transparent
        isSelected -> Gold
        else -> Color.Transparent
    }

    Box(
        modifier = Modifier
            .size(34.dp)
            .clip(RoundedCornerShape(topStart = 8.dp, topEnd = 8.dp, bottomStart = 4.dp, bottomEnd = 4.dp))
            .background(backgroundColor)
            .then(
                if (isSelected) Modifier.border(
                    1.5.dp, borderColor,
                    RoundedCornerShape(topStart = 8.dp, topEnd = 8.dp, bottomStart = 4.dp, bottomEnd = 4.dp)
                ) else Modifier
            )
            .clickable(enabled = !seat.isBooked) { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = seat.seatNumber.toString(),
            style = MaterialTheme.typography.labelSmall,
            color = if (seat.isBooked) Color.White.copy(alpha = 0.5f)
            else Color.White,
            fontWeight = FontWeight.Bold,
            fontSize = 10.sp
        )
    }
}

/**
 * Seat Legend showing color codes for seat states.
 */
@Composable
fun SeatLegend(modifier: Modifier = Modifier) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(20.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        LegendItem(color = SeatAvailable, label = "Available")
        LegendItem(color = SeatSelected, label = "Selected")
        LegendItem(color = SeatBooked, label = "Booked")
    }
}

@Composable
private fun LegendItem(color: Color, label: String) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Box(
            modifier = Modifier
                .size(14.dp)
                .clip(RoundedCornerShape(3.dp))
                .background(color)
        )
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}
