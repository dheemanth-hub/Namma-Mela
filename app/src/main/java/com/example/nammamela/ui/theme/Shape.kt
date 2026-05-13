package com.example.nammamela.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.unit.dp

/**
 * Namma Mela Shape System.
 * Organic, welcoming rounded shapes inspired by Stitch MCP design system.
 * Standard rounded corners softening the "tech" feel for a cultural app.
 */
val NammaMelaShapes = Shapes(
    // Extra Small — Chips, small badges
    extraSmall = RoundedCornerShape(4.dp),

    // Small — Input fields, small cards
    small = RoundedCornerShape(8.dp),

    // Medium — Standard cards, containers
    medium = RoundedCornerShape(12.dp),

    // Large — Feature cards, bottom sheets
    large = RoundedCornerShape(16.dp),

    // Extra Large — Main feature cards, dialogs
    extraLarge = RoundedCornerShape(24.dp)
)
