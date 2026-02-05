package com.example.designsystem.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.unit.dp

internal val small = RoundedCornerShape(8.dp)
internal val medium = RoundedCornerShape(12.dp)
internal val large = RoundedCornerShape(16.dp)
internal val extraLarge = RoundedCornerShape(24.dp)

val shapes = Shapes(
    small = small,
    medium = medium,
    large = large,
    extraLarge = extraLarge,
)