package com.example.plants.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.plants.ui.theme.PlantGreenDark
import com.example.plants.ui.theme.PlantGreenLight
import com.example.plants.ui.theme.PlantWarning
import com.example.plants.ui.theme.PlantWarningLight

@Composable
fun WaterStatusBadge(
    needsWaterToday: Boolean,
    modifier: Modifier = Modifier
) {
    val backgroundColor = if (needsWaterToday) PlantWarningLight else PlantGreenLight
    val contentColor = if (needsWaterToday) PlantWarning else PlantGreenDark
    val text = if (needsWaterToday) "تحتاج للماء اليوم" else "تم الري"
    val icon = if (needsWaterToday) Icons.Default.Warning else Icons.Default.CheckCircle

    Row(
        modifier = modifier
            .background(color = backgroundColor, shape = RoundedCornerShape(16.dp))
            .padding(horizontal = 12.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = text,
            tint = contentColor,
            modifier = Modifier.size(16.dp)
        )
        Spacer(modifier = Modifier.width(6.dp))
        Text(
            text = text,
            color = contentColor,
            style = MaterialTheme.typography.labelSmall
        )
    }
}
