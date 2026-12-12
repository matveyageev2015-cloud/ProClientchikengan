package com.proclient.chickengun

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.GpsFixed
import androidx.compose.material.icons.filled.Flight
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Bg = Color(0xFF09090C)
private val Panel = Color(0xFF17171D)
private val Red = Color(0xFFFF2638)
private val Muted = Color(0xFF9A9AA5)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { ProClientScreen() }
    }
}

@Composable
fun ProClientScreen() {
    var esp by remember { mutableStateOf(false) }
    var aimbot by remember { mutableStateOf(false) }
    var fly by remember { mutableStateOf(false) }
    var speed by remember { mutableStateOf(false) }

    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Red,
            background = Bg,
            surface = Panel,
            onBackground = Color.White,
            onSurface = Color.White
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Bg)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 28.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text("ANDROID • CONCEPT UI", color = Muted, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    Text("PRO CLIENT", color = Color.White, fontSize = 30.sp, fontWeight = FontWeight.Black)
                    Text("CHICKEN GUN THEME", color = Red, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                }
                Surface(color = Red.copy(alpha = 0.14f), shape = RoundedCornerShape(16.dp)) {
                    Text("PRO", color = Red, modifier = Modifier.padding(horizontal = 18.dp, vertical = 12.dp), fontWeight = FontWeight.Black)
                }
            }

            Spacer(Modifier.height(28.dp))
            Text("FEATURES", color = Muted, modifier = Modifier.fillMaxWidth(), fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(12.dp))

            FeatureRow("ESP", "Visual menu toggle (demo only)", Icons.Default.Visibility, esp) { esp = it }
            FeatureRow("AIMBOT", "Aim-assist menu toggle (demo only)", Icons.Default.GpsFixed, aimbot) { aimbot = it }
            FeatureRow("FLY", "Movement menu toggle (demo only)", Icons.Default.Flight, fly) { fly = it }
            FeatureRow("SPEED HACK", "Speed menu toggle (demo only)", Icons.Default.Speed, speed) { speed = it }

            Spacer(Modifier.height(22.dp))
            Surface(
                color = Color(0xFF260B10),
                shape = RoundedCornerShape(18.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(Modifier.padding(16.dp)) {
                    Text("DEMO MODE", color = Red, fontWeight = FontWeight.Black, fontSize = 14.sp)
                    Spacer(Modifier.height(6.dp))
                    Text(
                        "Переключатели меняют только состояние этого макета. Приложение не подключается к Chicken Gun и не влияет на игровой процесс.",
                        color = Color(0xFFD0D0D6),
                        fontSize = 13.sp,
                        lineHeight = 19.sp
                    )
                }
            }
            Spacer(Modifier.height(24.dp))
            Text("PRO CLIENT  •  ANDROID", color = Muted, fontSize = 11.sp, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
private fun FeatureRow(
    title: String,
    subtitle: String,
    icon: ImageVector,
    enabled: Boolean,
    onToggle: (Boolean) -> Unit
) {
    Surface(
        color = Panel,
        shape = RoundedCornerShape(16.dp),
        border = androidx.compose.foundation.BorderStroke(1.dp, if (enabled) Red else Color(0xFF34343D)),
        modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 15.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(icon, contentDescription = null, tint = Red, modifier = Modifier.size(28.dp))
            Spacer(Modifier.width(14.dp))
            Column(Modifier.weight(1f)) {
                Text(title, color = Color.White, fontWeight = FontWeight.Black, fontSize = 16.sp)
                Text(subtitle, color = Muted, fontSize = 11.sp)
            }
            Switch(
                checked = enabled,
                onCheckedChange = onToggle,
                colors = SwitchDefaults.colors(
                    checkedThumbColor = Color.White,
                    checkedTrackColor = Red,
                    uncheckedThumbColor = Muted,
                    uncheckedTrackColor = Color(0xFF3A3A43)
                )
            )
        }
    }
}
