package com.alex.afteralexstudio

import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Keyboard
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.VideoLibrary
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.key.*
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val StudioBg = Color(0xFF0B0D12)
private val Panel = Color(0xFF151922)
private val Accent = Color(0xFFE5394F)
private val Muted = Color(0xFF9AA4B2)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { StudioApp() }
    }
}

@Composable
private fun StudioApp() {
    var shortcutsOpen by remember { mutableStateOf(false) }
    var selectedVideo by remember { mutableStateOf<Uri?>(null) }
    val picker = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) {
        selectedVideo = it
    }

    MaterialTheme(colorScheme = darkColorScheme(primary = Accent, background = StudioBg, surface = Panel)) {
        Surface(
            modifier = Modifier.fillMaxSize().onPreviewKeyEvent { event ->
                if (event.type == KeyEventType.KeyUp && event.isCtrlPressed && event.key == Key.Slash) {
                    shortcutsOpen = true
                    true
                } else false
            },
            color = StudioBg
        ) {
            Column(Modifier.fillMaxSize().padding(22.dp)) {
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Column {
                        Text("AFTER ALEX", color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Black, letterSpacing = 1.5.sp)
                        Text("STUDIO  •  CREATIVE WORKSPACE", color = Muted, fontSize = 10.sp, letterSpacing = 1.5.sp)
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        HeaderIcon(Icons.Default.Keyboard, "Keyboard shortcuts") { shortcutsOpen = true }
                        HeaderIcon(Icons.Default.Settings, "Settings") { }
                    }
                }
                Spacer(Modifier.height(30.dp))
                Text("Your creative space", color = Color.White, fontSize = 28.sp, fontWeight = FontWeight.Bold)
                Text("Make something extraordinary.", color = Muted)
                Spacer(Modifier.height(22.dp))
                Card(colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(22.dp)) {
                    Column(Modifier.fillMaxWidth().padding(22.dp)) {
                        Text("Start a new project", color = Color.White, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(5.dp))
                        Text("Choose a video to begin your workflow", color = Muted, fontSize = 12.sp)
                        Spacer(Modifier.height(18.dp))
                        Button(
                            onClick = { picker.launch(arrayOf("video/*")) },
                            modifier = Modifier.fillMaxWidth().height(50.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Accent),
                            shape = RoundedCornerShape(13.dp)
                        ) {
                            Icon(Icons.Default.Add, contentDescription = null)
                            Spacer(Modifier.width(8.dp))
                            Text("NEW PROJECT", fontWeight = FontWeight.Bold)
                        }
                    }
                }
                Spacer(Modifier.height(26.dp))
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("STUDIO MODULES", color = Color.White, fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
                    Text("PHASE 1", color = Accent, fontSize = 11.sp)
                }
                Spacer(Modifier.height(12.dp))
                val modules = listOf(
                    "Video Editor" to "Timeline editing workspace",
                    "Motion Studio" to "Keyframes and animation",
                    "Effects Studio" to "Visual effects and compositing",
                    "Color Studio" to "Professional color controls",
                    "Audio Studio" to "Mixing and sound design",
                    "AI Studio" to "Assisted creative tools"
                )
                LazyVerticalGrid(
                    columns = GridCells.Adaptive(155.dp),
                    modifier = Modifier.weight(1f),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(modules) { (title, subtitle) ->
                        Card(colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(16.dp)) {
                            Column(Modifier.padding(16.dp)) {
                                Icon(Icons.Default.VideoLibrary, contentDescription = null, tint = Accent)
                                Spacer(Modifier.height(12.dp))
                                Text(title, color = Color.White, fontWeight = FontWeight.SemiBold)
                                Text(subtitle, color = Muted, fontSize = 11.sp)
                                Spacer(Modifier.height(10.dp))
                                Text("COMING IN DEVELOPMENT", color = Muted, fontSize = 8.sp)
                            }
                        }
                    }
                }
                Text("VERSION 0.1.0 • FOUNDATION", color = Muted, fontSize = 10.sp)
            }
        }
    }

    if (shortcutsOpen) ShortcutDialog { shortcutsOpen = false }
    if (selectedVideo != null) {
        AlertDialog(
            onDismissRequest = { selectedVideo = null },
            title = { Text("Video selected") },
            text = { Text("Media picker is connected. Timeline import and project saving are planned for the next development phases.") },
            confirmButton = { TextButton(onClick = { selectedVideo = null }) { Text("OK") } }
        )
    }
}

@Composable
private fun HeaderIcon(icon: androidx.compose.ui.graphics.vector.ImageVector, label: String, onClick: () -> Unit) {
    Box(Modifier.size(42.dp).background(Panel, RoundedCornerShape(12.dp)).clickable(onClick = onClick), contentAlignment = Alignment.Center) {
        Icon(icon, contentDescription = label, tint = Color.White)
    }
}

@Composable
private fun ShortcutDialog(onClose: () -> Unit) {
    val items = listOf(
        "Space" to "Play / pause",
        "J / K / L" to "Reverse / pause / forward",
        "I / O" to "Set in / out points",
        "Ctrl + Z" to "Undo",
        "Ctrl + Shift + Z" to "Redo",
        "Ctrl + S" to "Save project",
        "Ctrl + C / V" to "Copy / paste",
        "Ctrl + X" to "Cut",
        "S" to "Split at playhead",
        "Delete" to "Delete selected clip",
        "Arrow keys" to "Frame stepping",
        "+ / -" to "Timeline zoom",
        "M" to "Add marker",
        "F" to "Full-screen preview",
        "G" to "Toggle snapping",
        "V / H" to "Selection / hand tool"
    )
    AlertDialog(
        onDismissRequest = onClose,
        title = { Text("Keyboard shortcuts") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items.forEach { (key, action) ->
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text(action, fontSize = 12.sp)
                        Text(key, color = Color(0xFFFF8995), fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    }
                }
                Text("Shortcut reference only in Phase 1; actions will be connected as editor tools are implemented.", color = Muted, fontSize = 10.sp)
            }
        },
        confirmButton = { TextButton(onClick = onClose) { Text("Close") } }
    )
}
