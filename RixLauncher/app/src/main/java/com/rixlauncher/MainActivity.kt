package com.rixlauncher

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Red = Color(0xFFD62828)
private val Ink = Color(0xFF242424)
private val Silver = Color(0xFFF1F2F4)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { RixTheme { RixApp() } }
    }
}

@Composable
fun RixTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = lightColorScheme(
            primary = Red,
            background = Color.White,
            surface = Color.White,
            onSurface = Ink
        ),
        content = content
    )
}

@Composable
fun RixApp() {
    var page by remember { mutableStateOf("home") }

    Column(
        Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(20.dp)
    ) {
        Row(
            Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                "RIX",
                fontSize = 27.sp,
                fontWeight = FontWeight.Black,
                color = Red
            )
            Text(
                "LAUNCHER",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = Ink
            )
            Spacer(Modifier.weight(1f))
            IconButton(onClick = { page = "settings" }) {
                Icon(Icons.Default.Settings, "Settings")
            }
        }

        Spacer(Modifier.height(20.dp))

        when (page) {
            "settings" -> SettingsPage { page = "home" }
            "overlay" -> OverlayPreview { page = "home" }
            else -> HomePage(
                onSettings = { page = "settings" },
                onOverlay = { page = "overlay" }
            )
        }
    }
}

@Composable
fun HomePage(onSettings: () -> Unit, onOverlay: () -> Unit) {
    Text("Minecraft Launcher", color = Color.Gray, fontSize = 13.sp)
    Spacer(Modifier.height(16.dp))

    Row(
        Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Column(
            Modifier.weight(1f),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                Modifier
                    .fillMaxWidth()
                    .height(220.dp)
                    .background(Silver, RoundedCornerShape(22.dp)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    "SKIN",
                    fontSize = 30.sp,
                    fontWeight = FontWeight.Black,
                    color = Color.LightGray
                )
            }

            Spacer(Modifier.height(12.dp))

            Text(
                "R",
                fontSize = 42.sp,
                fontWeight = FontWeight.Black,
                color = Red
            )

            Button(
                onClick = { },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Red
                )
            ) {
                Icon(Icons.Default.PlayArrow, null)
                Text("  OYNA")
            }
        }

        Column(Modifier.weight(1f)) {
            Text(
                "SÜRÜMLER",
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp
            )
            Spacer(Modifier.height(10.dp))

            listOf("1.21.11", "1.21.10", "1.20.1").forEach {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 10.dp)
                        .clickable { },
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Silver
                    )
                ) {
                    Column(Modifier.padding(14.dp)) {
                        Text(
                            it,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            "Minecraft Java",
                            color = Color.Gray,
                            fontSize = 11.sp
                        )
                    }
                }
            }

            OutlinedButton(
                onClick = onSettings,
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(Icons.Default.Settings, null)
                Text(" Ayarlar")
            }
        }
    }

    Spacer(Modifier.height(18.dp))
    OutlinedButton(
        onClick = onOverlay,
        modifier = Modifier.fillMaxWidth()
    ) {
        Text("Oyun içi panel önizlemesi")
    }
}

@Composable
fun SettingsPage(onBack: () -> Unit) {
    var tab by remember { mutableStateOf("Launcher") }
    val tabs = listOf(
        "Renderer", "Game", "Control",
        "Gamepad", "Launcher", "Java", "About"
    )

    Row(verticalAlignment = Alignment.CenterVertically) {
        IconButton(onClick = onBack) {
            Icon(Icons.Default.ArrowBack, "Back")
        }
        Text(
            "Ayarlar",
            fontSize = 23.sp,
            fontWeight = FontWeight.Bold
        )
    }

    Row(
        Modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        tabs.forEach { item ->
            FilterChip(
                selected = tab == item,
                onClick = { tab = item },
                label = { Text(item) }
            )
        }
    }

    Spacer(Modifier.height(16.dp))

    Column(
        Modifier
            .fillMaxSize()
            .background(Silver, RoundedCornerShape(18.dp))
            .padding(16.dp)
    ) {
        Text(
            "$tab Settings",
            fontSize = 19.sp,
            fontWeight = FontWeight.Bold
        )
        Spacer(Modifier.height(12.dp))

        when (tab) {
            "Renderer" -> {
                SettingSwitch("Vulkan renderer", false)
                SettingSwitch("OpenGL renderer", true)
            }
            "Game" -> {
                SettingSwitch("Tam ekran", true)
                SettingSwitch("FPS göstergesi", true)
                SettingSwitch("RAM göstergesi", true)
            }
            "Control" -> {
                SettingSwitch("Dokunmatik kontroller", true)
                SettingSwitch("Fare desteği", true)
            }
            "Gamepad" -> {
                SettingSwitch("Gamepad desteği", true)
            }
            "Launcher" -> {
                SettingSwitch("Otomatik güncelleme", true)
                SettingSwitch("Beyaz tema", true)
            }
            "Java" -> {
                Text("Java yönetimi altyapısı hazırlanacak.")
            }
            else -> {
                Icon(Icons.Default.Info, null)
                Text("RixLauncher 0.1.0")
                Text("RixStudios")
            }
        }
    }
}

@Composable
fun SettingSwitch(label: String, initial: Boolean) {
    var enabled by remember { mutableStateOf(initial) }
    Row(
        Modifier
            .fillMaxWidth()
            .heightIn(min = 52.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(label, Modifier.weight(1f))
        Switch(
            checked = enabled,
            onCheckedChange = { enabled = it }
        )
    }
}

@Composable
fun OverlayPreview(onBack: () -> Unit) {
    var selected by remember { mutableStateOf("Genel") }
    val tabs = listOf(
        "Genel", "Ekran", "Kayıt",
        "Kontrol", "Performans", "Durum"
    )

    Row(verticalAlignment = Alignment.CenterVertically) {
        IconButton(onClick = onBack) {
            Icon(Icons.Default.ArrowBack, "Back")
        }
        Text(
            "Oyun içi panel",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )
    }

    Row(
        Modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        tabs.forEach {
            FilterChip(
                selected = selected == it,
                onClick = { selected = it },
                label = { Text(it) }
            )
        }
    }

    Spacer(Modifier.height(14.dp))

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = Silver
        )
    ) {
        Column(Modifier.padding(18.dp)) {
            Text(
                selected,
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp
            )
            Spacer(Modifier.height(12.dp))
            SettingSwitch("FPS göstergesi", true)
            SettingSwitch("RAM göstergesi", true)
            SettingSwitch("Hotbar algılama", false)
            SettingSwitch("Jiroskop", false)
            Text(
                "Bu ekran şimdilik arayüz önizlemesidir.",
                color = Color.Gray,
                fontSize = 12.sp
            )
        }
    }
}
