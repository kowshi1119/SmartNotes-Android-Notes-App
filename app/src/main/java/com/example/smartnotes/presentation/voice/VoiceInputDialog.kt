package com.example.smartnotes.presentation.voice

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.smartnotes.voice.VoiceToTextParser

@Composable
fun VoiceInputDialog(
    parser: VoiceToTextParser,
    onDismiss: () -> Unit,
    onResult: (String) -> Unit,
    onError: (String) -> Unit
) {
    var isListening by remember { mutableStateOf(false) }
    var textResult by remember { mutableStateOf("") }
    val animatedSize by animateFloatAsState(
        targetValue = if (isListening) 1f else 0f,
        animationSpec = tween(durationMillis = 500)
    )

    Dialog(
        onDismissRequest = {
            parser.stopListening()
            onDismiss()
        },
        properties = DialogProperties(
            dismissOnBackPress = true,
            dismissOnClickOutside = false
        )
    ) {
        Surface(
            shape = MaterialTheme.shapes.extraLarge,
            tonalElevation = 8.dp,
            color = MaterialTheme.colorScheme.surface
        ) {
            Column(
                modifier = Modifier.padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text(
                    text = if (isListening) "Listening…" else "Tap to speak",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier.size(120.dp)
                ) {
                    if (isListening) {
                        Icon(
                            imageVector = Icons.Default.Mic,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size((48 + animatedSize * 24).dp)
                        )
                    } else {
                        IconButton(
                            onClick = {
                                isListening = true
                                parser.startListening(
                                    onResult = { result ->
                                        textResult = result
                                        onResult(result)
                                        isListening = false
                                    },
                                    onError = { error ->
                                        onError(error)
                                        isListening = false
                                    }
                                )
                            },
                            modifier = Modifier.size(80.dp),
                            colors = IconButtonDefaults.iconButtonColors(
                                containerColor = MaterialTheme.colorScheme.primaryContainer,
                                contentColor = MaterialTheme.colorScheme.primary
                            )
                        ) {
                            Icon(
                                imageVector = Icons.Default.Mic,
                                contentDescription = "Start speaking",
                                modifier = Modifier.size(40.dp)
                            )
                        }
                    }
                }
                if (textResult.isNotEmpty()) {
                    Text(
                        text = textResult,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Spacer(modifier = Modifier.size(8.dp))
                TextButton(
                    onClick = {
                        parser.stopListening()
                        onDismiss()
                    },
                    colors = ButtonDefaults.textButtonColors(
                        contentColor = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                ) {
                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = "Cancel",
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.size(8.dp))
                    Text("Cancel")
                }
            }
        }
    }
}
