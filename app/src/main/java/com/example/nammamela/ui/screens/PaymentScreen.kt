package com.example.nammamela.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Payments
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.nammamela.ui.components.GradientHeader
import com.example.nammamela.ui.theme.*
import com.example.nammamela.viewmodel.SeatBookingViewModel

/**
 * Payment Screen — Dummy Payment Gateway.
 * Displays booking summary and theatrical-themed payment options.
 */
@Composable
fun PaymentScreen(
    onNavigateBack: () -> Unit,
    onPaymentSuccess: () -> Unit,
    seatBookingViewModel: SeatBookingViewModel
) {
    // ── Reactive State Collection from Shared ViewModel ──
    val selectedSeatIds by seatBookingViewModel.selectedSeatIds.collectAsStateWithLifecycle()
    val seats by seatBookingViewModel.seats.collectAsStateWithLifecycle()
    val userName by seatBookingViewModel.tempUserName.collectAsStateWithLifecycle()
    val isLoading by seatBookingViewModel.isLoading.collectAsStateWithLifecycle()

    // ── Price Calculation (50rs per ticket as requested) ──
    val pricePerSeat = 50
    val selectedCount = selectedSeatIds.size
    val totalAmount = selectedCount * pricePerSeat

    // ── Seat Labels ──
    val seatLabels = remember(selectedSeatIds, seats) {
        seats.filter { it.id in selectedSeatIds }
            .sortedBy { it.rowName + it.seatNumber }
            .joinToString(", ") { "${it.rowName}${it.seatNumber}" }
    }

    var selectedMethod by remember { mutableStateOf("UPI") }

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
                    title = "💳 Payment",
                    subtitle = "Secure your seats for the show"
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

            Column(modifier = Modifier.padding(20.dp)) {
                // ── Booking Summary Card ──
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = DarkSurfaceContainer),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {
                        Text(
                            text = "Ticket Summary",
                            style = MaterialTheme.typography.titleMedium,
                            color = GoldLight,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        
                        SummaryRow("Guest Name", userName.ifBlank { "Guest" })
                        SummaryRow("Selected Seats", if (seatLabels.isBlank()) "None" else seatLabels)
                        SummaryRow("Ticket Count", selectedCount.toString())
                        
                        HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp), color = OutlineVariant)
                        
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text("Total Amount", style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.onSurface)
                            Text("₹$totalAmount", style = MaterialTheme.typography.titleLarge, color = DeepOrangeLight, fontWeight = FontWeight.ExtraBold)
                        }
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                // ── Payment Methods ──
                Text(
                    text = "Select Payment Method",
                    style = MaterialTheme.typography.titleMedium,
                    color = GoldLight,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(12.dp))

                PaymentMethodItem("UPI", Icons.Default.Payments, selectedMethod == "UPI") { selectedMethod = "UPI" }
                PaymentMethodItem("Credit / Debit Card", Icons.Default.Payments, selectedMethod == "Card") { selectedMethod = "Card" }
                PaymentMethodItem("Net Banking", Icons.Default.Payments, selectedMethod == "NetBanking") { selectedMethod = "NetBanking" }
                PaymentMethodItem("Wallet", Icons.Default.Payments, selectedMethod == "Wallet") { selectedMethod = "Wallet" }

                Spacer(modifier = Modifier.height(32.dp))

                // ── Action Button ──
                Button(
                    onClick = {
                        seatBookingViewModel.processPaymentAndBook {
                            onPaymentSuccess()
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = DeepOrange),
                    enabled = !isLoading && selectedCount > 0
                ) {
                    if (isLoading) {
                        CircularProgressIndicator(modifier = Modifier.size(24.dp), color = GoldLight, strokeWidth = 2.dp)
                    } else {
                        Text(
                            text = "Proceed to Pay ₹$totalAmount",
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.Bold,
                            color = GoldLight
                        )
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                TextButton(
                    onClick = onNavigateBack,
                    modifier = Modifier.fillMaxWidth(),
                    enabled = !isLoading
                ) {
                    Text("Cancel Transaction", color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        }
    }
}

@Composable
private fun SummaryRow(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(text = label, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text(text = value, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurface, fontWeight = FontWeight.Medium)
    }
}

@Composable
private fun PaymentMethodItem(
    name: String,
    icon: ImageVector,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isSelected) DarkSurfaceHigh else DarkSurface
        ),
        border = if (isSelected) androidx.compose.foundation.BorderStroke(1.dp, Gold) else null
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(imageVector = icon, contentDescription = null, tint = if (isSelected) GoldLight else Outline)
            Spacer(modifier = Modifier.width(16.dp))
            Text(
                text = name,
                modifier = Modifier.weight(1f),
                color = if (isSelected) GoldLight else MaterialTheme.colorScheme.onSurface
            )
            RadioButton(
                selected = isSelected,
                onClick = onClick,
                colors = RadioButtonDefaults.colors(selectedColor = Gold, unselectedColor = OutlineVariant)
            )
        }
    }
}
