package com.example.nammamela.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.nammamela.ui.components.*
import com.example.nammamela.ui.theme.*
import com.example.nammamela.viewmodel.HomeViewModel

/**
 * Home Screen — The Main Stage.
 * Displays tonight's play banner, action buttons, dashboard statistics,
 * and trending dramas carousel.
 */
@Composable
fun HomeScreen(
    onNavigateToCast: () -> Unit,
    onNavigateToSeats: () -> Unit,
    onNavigateToFeedback: () -> Unit,
    onNavigateToEditPlay: (Int) -> Unit,
    homeViewModel: HomeViewModel = viewModel()
) {
    val featuredPlay by homeViewModel.featuredPlay.collectAsState()
    val allPlays by homeViewModel.allPlays.collectAsState()
    val totalSeats by homeViewModel.totalSeats.collectAsState()
    val bookedSeats by homeViewModel.bookedSeats.collectAsState()
    val availableSeats by homeViewModel.availableSeats.collectAsState()
    val feedbackCount by homeViewModel.feedbackCount.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
    ) {
        // ── Gradient Header ──
        GradientHeader(
            title = "🎭 Namma Mela",
            subtitle = "Karnataka's Digital Theater Experience"
        )

        Column(
            modifier = Modifier.padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            Spacer(modifier = Modifier.height(4.dp))

            // ── Tonight's Play Section ──
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                SectionTitle(title = "🌟 Tonight's Play")
                
                featuredPlay?.let { play ->
                    IconButton(
                        onClick = { onNavigateToEditPlay(play.id) },
                        modifier = Modifier.size(32.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Edit,
                            contentDescription = "Edit Play",
                            tint = Gold,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            }

            featuredPlay?.let { play ->
                DramaCard(
                    play = play,
                    isFeatured = true
                )
            }

            // ── Action Buttons ──
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // View Cast Button
                ActionButton(
                    text = "View Cast",
                    icon = Icons.Filled.People,
                    containerColor = DarkPurple,
                    modifier = Modifier.weight(1f),
                    onClick = onNavigateToCast
                )
                // Book Tickets Button
                ActionButton(
                    text = "Book Tickets",
                    icon = Icons.Filled.ConfirmationNumber,
                    containerColor = DeepOrange,
                    modifier = Modifier.weight(1f),
                    onClick = onNavigateToSeats
                )
                // Feedback Button
                ActionButton(
                    text = "Feedback",
                    icon = Icons.Filled.RateReview,
                    containerColor = Maroon,
                    modifier = Modifier.weight(1f),
                    onClick = onNavigateToFeedback
                )
            }

            // ── Dashboard Statistics ──
            SectionTitle(title = "📊 Dashboard")

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                StatCard(
                    title = "Total Seats",
                    value = totalSeats.toString(),
                    icon = Icons.Filled.EventSeat,
                    iconTint = GoldLight,
                    modifier = Modifier.weight(1f)
                )
                StatCard(
                    title = "Booked",
                    value = bookedSeats.toString(),
                    icon = Icons.Filled.BookOnline,
                    iconTint = DeepOrangeLight,
                    modifier = Modifier.weight(1f)
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                StatCard(
                    title = "Available",
                    value = availableSeats.toString(),
                    icon = Icons.Filled.Chair,
                    iconTint = SeatAvailable,
                    modifier = Modifier.weight(1f)
                )
                StatCard(
                    title = "Feedback",
                    value = feedbackCount.toString(),
                    icon = Icons.Filled.ThumbUp,
                    iconTint = DarkPurpleLight,
                    modifier = Modifier.weight(1f)
                )
            }

            // ── Trending Dramas ──
            SectionTitle(title = "🔥 Trending Dramas")

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                allPlays.filter { !it.isFeatured }.forEach { play ->
                    CompactDramaCard(play = play)
                }
            }

            // ── Upcoming Events ──
            SectionTitle(title = "📅 Upcoming Events")

            allPlays.take(3).forEach { play ->
                DramaCard(play = play)
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

/**
 * Section Title with gold accent line.
 */
@Composable
private fun SectionTitle(title: String) {
    Column {
        Text(
            text = title,
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.onSurface,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(4.dp))
        Box(
            modifier = Modifier
                .width(48.dp)
                .height(3.dp)
                .background(
                    brush = Brush.horizontalGradient(listOf(Gold, DeepOrange)),
                    shape = RoundedCornerShape(2.dp)
                )
        )
    }
}

/**
 * Action Button with icon and gradient background.
 */
@Composable
private fun ActionButton(
    text: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    containerColor: androidx.compose.ui.graphics.Color,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        modifier = modifier.height(56.dp),
        shape = RoundedCornerShape(12.dp),
        colors = ButtonDefaults.buttonColors(containerColor = containerColor),
        elevation = ButtonDefaults.buttonElevation(defaultElevation = 4.dp)
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = text,
                modifier = Modifier.size(20.dp),
                tint = GoldLight
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = text,
                style = MaterialTheme.typography.labelSmall,
                color = GoldLight,
                fontWeight = FontWeight.SemiBold,
                fontSize = 9.sp
            )
        }
    }
}
