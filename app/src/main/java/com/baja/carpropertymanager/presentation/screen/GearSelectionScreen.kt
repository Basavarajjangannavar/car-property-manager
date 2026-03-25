package com.baja.carpropertymanager.presentation.screen

import android.car.VehicleGear.GEAR_DRIVE
import android.car.VehicleGear.GEAR_NEUTRAL
import android.car.VehicleGear.GEAR_PARK
import android.car.VehicleGear.GEAR_REVERSE
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.baja.carpropertymanager.utils.VehicleUtils

/**
 * Gear selection indicator styled as a vertical PRND strip.
 * The selected gear is highlighted with a glowing bar that
 * animates (rotates) smoothly between positions.
 *
 * @param rawGear  Raw integer from VehiclePropertyIds.GEAR_SELECTION
 */
@Composable
fun GearSelectionScreen(
    modifier: Modifier = Modifier,
    rawGear: Int = GEAR_PARK,
) {
    val selectedIndex = VehicleUtils.gearToIndex(rawGear)
    val gearLabels = listOf("P", "R", "N", "D")

    val rotationTarget = selectedIndex * 30f
    val rotation by animateFloatAsState(
        targetValue = rotationTarget,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessMedium
        ),
        label = "gearRotation"
    )

    Box(
        modifier = modifier
    ) {
        // Outer container – dark pill
        Box(
            modifier = Modifier
                .width(56.dp)
                .clip(RoundedCornerShape(28.dp))
                .background(Color(0xFF1A1A1A))
                .padding(vertical = 6.dp),
            contentAlignment = Alignment.TopCenter
        ) {
            // Highlight bar – positioned behind labels
            val slotHeight = 56.dp
            val highlightOffset = selectedIndex * slotHeight.value

            Box(
                modifier = Modifier
                    .offset(y = highlightOffset.dp)
                    .size(width = 56.dp, height = slotHeight)
                    .clip(RoundedCornerShape(24.dp))
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                Color(0xFFFFD700),
                                Color(0xFFFFA500)
                            )
                        )
                    )
                    .rotate(rotation)
            )

            // Gear labels column
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                gearLabels.forEachIndexed { index, label ->
                    GearLabel(
                        label = label,
                        isSelected = index == selectedIndex,
                        modifier = Modifier.size(56.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun GearLabel(
    label: String,
    isSelected: Boolean,
    modifier: Modifier = Modifier
) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
    ) {
        Text(
            text = label,
            fontSize = 22.sp,
            fontWeight = if (isSelected) FontWeight.ExtraBold else FontWeight.Normal,
            color = if (isSelected) Color(0xFF1A1A1A) else Color(0xFF888888),
            letterSpacing = 1.sp
        )
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF111111)
@Composable
fun GearSelectionPreview_Park() {
    GearSelectionScreen(rawGear = GEAR_PARK)
}

@Preview(showBackground = true, backgroundColor = 0xFF111111)
@Composable
fun GearSelectionPreview_Reverse() {
    GearSelectionScreen(rawGear = GEAR_REVERSE)
}

@Preview(showBackground = true, backgroundColor = 0xFF111111)
@Composable
fun GearSelectionPreview_Neutral() {
    GearSelectionScreen(rawGear = GEAR_NEUTRAL)
}

@Preview(showBackground = true, backgroundColor = 0xFF111111)
@Composable
fun GearSelectionPreview_Drive() {
    GearSelectionScreen(rawGear = GEAR_DRIVE)
}


