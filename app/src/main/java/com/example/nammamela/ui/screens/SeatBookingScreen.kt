package com.example.nammamela.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.nammamela.ui.components.GradientHeader
import com.example.nammamela.ui.components.SeatGrid
import com.example.nammamela.ui.components.StatCard
import com.example.nammamela.ui.theme.*
import com.example.nammamela.viewmodel.SeatBookingViewModel

/**
 * Seat Booking Screen — Reserve Your Spot.
 * Interactive theater-style seat layout with booking confirmation.
 */
@Composable
fun SeatBookingScreen(
    onNavigateBack: () -> Unit,
    onNavigateToPayment: () -> Unit,
    seatBookingViewModel: SeatBookingViewModel = viewModel()
) {
    // Collecting states using Lifecycle-aware collection
    val seats by seatBookingViewModel.seats.collectAsStateWithLifecycle()
    val selectedSeatIds by seatBookingViewModel.selectedSeatIds.collectAsStateWithLifecycle()
    
    // Corrected property names to match SeatBookingViewModel
    val totalSeats by seatBookingViewModel.totalSeatsCount.collectAsStateWithLifecycle()
    val bookedSeats by seatBookingViewModel.bookedSeatsCount.collectAsStateWithLifecycle()
    val availableSeats by seatBookingViewModel.availableSeatsCount.collectAsStateWithLifecycle()

    val bookingMessage by seatBookingViewModel.bookingMessage.collectAsStateWithLifecycle()
    val isLoading by seatBookingViewModel.isLoading.collectAsStateWithLifecycle()

    // Snackbar for booking messages
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(bookingMessage) {
        bookingMessage?.let { message ->
            snackbarHostState.showSnackbar(message)
            seatBookingViewModel.clearBookingMessage()
        }
    }

    // Booking name dialog
    var showNameDialog by remember { mutableStateOf(false) }
    var bookingName by remember { mutableStateOf("") }

    Scaffold(
        snackbarHost = {
            SnackbarHost(snackbarHostState) { data ->
                Snackbar(
                    snackbarData = data,
                    containerColor = DarkSurfaceHighest,
                    contentColor = GoldLight,
                    shape = RoundedCornerShape(12.dp)
                )
            }
        },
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
                    title = "🎟 Book Tickets",
                    subtitle = "Sathya Harishchandra — Select your seats"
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

            if (isLoading) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(400.dp),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(color = GoldLight)
                }
            } else {
                Column(modifier = Modifier.padding(20.dp)) {
                    // ── Seat Statistics ──
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        StatCard(
                            title = "Total",
                            value = totalSeats.toString(),
                            icon = Icons.Filled.EventSeat,
                            iconTint = GoldLight,
                            modifier = Modifier.weight(1f)
                        )
                        StatCard(
                            title = "Booked",
                            value = bookedSeats.toString(),
                            icon = Icons.Filled.BookOnline,
                            iconTint = SeatBooked,
                            modifier = Modifier.weight(1f)
                        )
                        StatCard(
                            title = "Free",
                            value = availableSeats.toString(),
                            icon = Icons.Filled.Chair,
                            iconTint = SeatAvailable,
                            modifier = Modifier.weight(1f)
                        )
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    // ── Seat Grid ──
                    Card(
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = DarkSurfaceContainer),
                        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            SeatGrid(
                                seats = seats,
                                selectedSeatIds = selectedSeatIds,
                                onSeatClick = { seat ->
                                    seatBookingViewModel.toggleSeatSelection(seat)
                                }
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    // ── Booking Summary ──
                    if (selectedSeatIds.isNotEmpty()) {
                        Card(
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(containerColor = DarkSurfaceHigh)
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Text(
                                    text = "📋 Booking Summary",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = GoldLight,
                                    fontWeight = FontWeight.Bold
                                )

                                Spacer(modifier = Modifier.height(12.dp))

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(
                                        text = "Selected Seats:",
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                    Text(
                                        text = "${selectedSeatIds.size} seat(s)",
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = GoldLight,
                                        fontWeight = FontWeight.Bold
                                    )
                                }

                                Spacer(modifier = Modifier.height(4.dp))

                                Text(
                                    text = seatBookingViewModel.getSelectedSeatLabels(),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = DeepOrangeLight
                                )

                                Spacer(modifier = Modifier.height(16.dp))

                                // Proceed to Payment Button
                                Button(
                                    onClick = { showNameDialog = true },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(50.dp),
                                    shape = RoundedCornerShape(12.dp),
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = DeepOrange
                                    ),
                                    elevation = ButtonDefaults.buttonElevation(
                                        defaultElevation = 4.dp
                                    )
                                ) {
                                    Icon(
                                        Icons.Filled.Payment,
                                        contentDescription = null,
                                        tint = GoldLight
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = "Proceed to Payment",
                                        style = MaterialTheme.typography.labelLarge,
                                        color = GoldLight,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(24.dp))
                }
            }
        }
    }

    // ── Name Input Dialog ──
    if (showNameDialog) {
        AlertDialog(
            onDismissRequest = { showNameDialog = false },
            containerColor = DarkSurfaceHigh,
            titleContentColor = GoldLight,
            textContentColor = MaterialTheme.colorScheme.onSurface,
            title = {
                Text(
                    text = "🎟 Confirm Name",
                    fontWeight = FontWeight.Bold
                )
            },
            text = {
                Column {
                    Text(
                        text = "Enter your name to continue to payment:",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    OutlinedTextField(
                        value = bookingName,
                        onValueChange = { bookingName = it },
                        label = { Text("Your Name") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth(),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = DeepOrange,
                            focusedLabelColor = DeepOrangeLight,
                            cursorColor = GoldLight
                        )
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        seatBookingViewModel.setBookingUserName(bookingName.ifBlank { "Guest" })
                        showNameDialog = false
                        onNavigateToPayment()
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = DeepOrange)
                ) {
                    Text("Continue", color = GoldLight)
                }
            },
            dismissButton = {
                TextButton(onClick = { showNameDialog = false }) {
                    Text("Cancel", color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        )
    }
}
