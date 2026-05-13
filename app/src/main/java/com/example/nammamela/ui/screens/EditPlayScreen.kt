package com.example.nammamela.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.nammamela.data.model.Play
import com.example.nammamela.ui.components.GradientHeader
import com.example.nammamela.ui.theme.*
import com.example.nammamela.viewmodel.HomeViewModel

/**
 * Edit Play Screen — Manager Update System.
 * Allows managers to update details of the featured or selected play.
 */
@Composable
fun EditPlayScreen(
    playId: Int,
    onNavigateBack: () -> Unit,
    homeViewModel: HomeViewModel = viewModel()
) {
    val playState by homeViewModel.getPlayById(playId).collectAsState(initial = null)
    val isUpdating by homeViewModel.isUpdating.collectAsState()

    var name by remember { mutableStateOf("") }
    var venue by remember { mutableStateOf("") }
    var timing by remember { mutableStateOf("") }
    var duration by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var posterUrl by remember { mutableStateOf("") }

    // Initialize fields when play data is loaded
    LaunchedEffect(playState) {
        playState?.let {
            name = it.playName
            venue = it.venue
            timing = it.timing
            duration = it.duration
            description = it.description
            posterUrl = it.posterUrl
        }
    }

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
        ) {
            // ── Header ──
            Box {
                GradientHeader(
                    title = "✍️ Edit Play",
                    subtitle = "Manager Access — Update show details"
                )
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
            }

            Column(
                modifier = Modifier
                    .padding(20.dp)
                    .fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text(
                    text = "Update Information",
                    style = MaterialTheme.typography.titleLarge,
                    color = GoldLight,
                    fontWeight = FontWeight.Bold
                )

                // ── Input Fields ──
                EditTextField(value = name, onValueChange = { name = it }, label = "Play Name")
                EditTextField(value = venue, onValueChange = { venue = it }, label = "Venue")
                
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    EditTextField(value = timing, onValueChange = { timing = it }, label = "Timing", modifier = Modifier.weight(1f))
                    EditTextField(value = duration, onValueChange = { duration = it }, label = "Duration", modifier = Modifier.weight(1f))
                }

                EditTextField(
                    value = description, 
                    onValueChange = { description = it }, 
                    label = "Description",
                    minLines = 3
                )

                EditTextField(value = posterUrl, onValueChange = { posterUrl = it }, label = "Poster URL / Image Path")

                Spacer(modifier = Modifier.height(24.dp))

                // ── Action Buttons ──
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // Cancel Button
                    OutlinedButton(
                        onClick = onNavigateBack,
                        modifier = Modifier.weight(1f).height(50.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = GoldLight),
                        border = ButtonDefaults.outlinedButtonBorder(true).copy(brush = androidx.compose.ui.graphics.SolidColor(Gold))
                    ) {
                        Text("Cancel")
                    }

                    // Save Button
                    Button(
                        onClick = {
                            playState?.let {
                                val updatedPlay = it.copy(
                                    playName = name,
                                    venue = venue,
                                    timing = timing,
                                    duration = duration,
                                    description = description,
                                    posterUrl = posterUrl
                                )
                                homeViewModel.updatePlayDetails(updatedPlay) {
                                    onNavigateBack()
                                }
                            }
                        },
                        modifier = Modifier.weight(1f).height(50.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = DeepOrange),
                        enabled = !isUpdating
                    ) {
                        if (isUpdating) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(20.dp),
                                color = GoldLight,
                                strokeWidth = 2.dp
                            )
                        } else {
                            Icon(Icons.Default.Save, contentDescription = null, modifier = Modifier.size(20.dp))
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Save Changes", color = GoldLight, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun EditTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    modifier: Modifier = Modifier,
    minLines: Int = 1
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        modifier = modifier.fillMaxWidth(),
        minLines = minLines,
        shape = RoundedCornerShape(12.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = Gold,
            unfocusedBorderColor = OutlineVariant,
            focusedLabelColor = GoldLight,
            unfocusedLabelColor = MaterialTheme.colorScheme.onSurfaceVariant,
            cursorColor = GoldLight
        )
    )
}
