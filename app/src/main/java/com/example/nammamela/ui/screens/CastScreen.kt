package com.example.nammamela.ui.screens

import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.nammamela.ui.components.CastCard
import com.example.nammamela.ui.components.GradientHeader
import com.example.nammamela.ui.theme.*
import com.example.nammamela.viewmodel.CastViewModel

/**
 * Cast Screen — The Performers.
 * Displays a scrollable list of cast members with their roles.
 * A single manager option in the header allows switching to management mode.
 */
@Composable
fun CastScreen(
    onNavigateBack: () -> Unit,
    onNavigateToCastManagement: () -> Unit,
    castViewModel: CastViewModel = viewModel()
) {
    val castMembers by castViewModel.castMembers.collectAsState()
    val isLoading by castViewModel.isLoading.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        // ── Gradient Header with Single Edit/Manage Option ──
        Box {
            GradientHeader(
                title = "🎭 Cast & Crew",
                subtitle = "Sathya Harishchandra — The Performers"
            )

            // Back button
            IconButton(
                onClick = onNavigateBack,
                modifier = Modifier
                    .padding(top = 8.dp, start = 4.dp)
                    .align(Alignment.TopStart)
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Back",
                    tint = GoldLight
                )
            }

            // Manager access — One central edit option for all
            IconButton(
                onClick = onNavigateToCastManagement,
                modifier = Modifier
                    .padding(top = 8.dp, end = 4.dp)
                    .align(Alignment.TopEnd)
            ) {
                Icon(
                    imageVector = Icons.Default.Settings,
                    contentDescription = "Manage Cast",
                    tint = Gold
                )
            }
        }

        // ── Cast List ──
        if (isLoading) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(color = GoldLight)
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(horizontal = 20.dp, vertical = 16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Lead Cast
                item {
                    Text(
                        text = "⭐ Lead Cast",
                        style = MaterialTheme.typography.titleMedium,
                        color = GoldLight,
                        modifier = Modifier.padding(bottom = 4.dp)
                    )
                }

                val mainCast = castMembers.filter { it.isMainCharacter }
                itemsIndexed(mainCast) { _, member ->
                    CastCard(castMember = member)
                }

                // Supporting Cast
                item {
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "🎪 Supporting Cast",
                        style = MaterialTheme.typography.titleMedium,
                        color = DeepOrangeLight,
                        modifier = Modifier.padding(bottom = 4.dp)
                    )
                }

                val supportingCast = castMembers.filter { !it.isMainCharacter }
                itemsIndexed(supportingCast) { _, member ->
                    CastCard(castMember = member)
                }

                item {
                    Spacer(modifier = Modifier.height(16.dp))
                }
            }
        }
    }
}
