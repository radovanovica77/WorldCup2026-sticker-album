package com.example.worldcup2026.presentation.common

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.worldcup2026.domain.model.Sticker
import com.example.worldcup2026.domain.model.StickerType

@Composable
fun StickerActionDialog(
    sticker: Sticker,
    onDismiss: () -> Unit,
    onAdd: () -> Unit,
    onRemove: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = Color(0xFF0F1A70),  // tamno plava, potpuno neprovidan
        titleContentColor = Color.White,
        textContentColor = Color(0xFFBBCCEE),
        title = {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = when (sticker.type) {
                        StickerType.BADGE -> "🏅 "
                        StickerType.PHOTO -> "📸 "
                        StickerType.SPECIAL -> "⭐ "
                        StickerType.PLAYER -> "👤 "
                    }
                )
                Text(sticker.name, fontWeight = FontWeight.Bold)
            }
        },
        text = {
            Column {
                Text(
                    "Kod: ${sticker.code}",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color(0xFF8899CC)
                )
                Spacer(Modifier.height(8.dp))
                if (sticker.isOwned) {
                    Text(
                        "Trenutno imaš: ${sticker.quantity} kom",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.White
                    )
                } else {
                    Text(
                        "Nemate ovu sličicu",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color(0xFF8899CC)
                    )
                }
            }
        },
        confirmButton = {
            Button(
                onClick = { onAdd(); onDismiss() },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFCC1F3A)
                )
            ) {
                Text(if (!sticker.isOwned) "➕ Dodaj" else "➕ Dodaj još")
            }
        },
        dismissButton = {
            Row {
                if (sticker.isOwned) {
                    OutlinedButton(
                        onClick = { onRemove(); onDismiss() },
                        colors = ButtonDefaults.outlinedButtonColors(
                            contentColor = Color(0xFFCF6679)
                        )
                    ) {
                        Text(if (sticker.quantity > 1) "➖ Ukloni jedan" else "🗑 Ukloni")
                    }
                    Spacer(Modifier.width(8.dp))
                }
                TextButton(
                    onClick = onDismiss,
                    colors = ButtonDefaults.textButtonColors(
                        contentColor = Color(0xFFBBCCEE)
                    )
                ) { Text("Otkaži") }
            }
        }
    )
}