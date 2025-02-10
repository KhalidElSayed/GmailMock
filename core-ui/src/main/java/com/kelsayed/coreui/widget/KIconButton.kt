package com.kelsayed.coreui.widget

import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp

@Composable
fun KIconButton(onClick: () -> Unit = {},
                icon: ImageVector,
                modifier: Modifier = Modifier.size(30.dp),
                iconModifier: Modifier = Modifier.size(24.dp),
                tint: Color = Color.Unspecified
) {
    IconButton(
        onClick = onClick,
        modifier = modifier
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            modifier = iconModifier,
            tint = tint
        )
    }
}