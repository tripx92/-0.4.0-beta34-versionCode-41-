package com.minidaw.app

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
private fun MasterOptionRow(
    items: List<String>,
    selectedIndex: Int,
    accent: Color,
    onSelect: (Int) -> Unit
) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        items.forEachIndexed { index, label ->
            val active = index == selectedIndex
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(4.dp))
                    .background(if (active) accent.copy(alpha = 0.28f) else Color(0xFF1F242D))
                    .border(
                        width = 1.dp,
                        color = if (active) accent else Color(0xFF394252),
                        shape = RoundedCornerShape(4.dp)
                    )
                    .clickable { onSelect(index) }
                    .padding(horizontal = 7.dp, vertical = 4.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = label,
                    color = if (active) Color.White else Color(0xFFB8C2D4),
                    fontSize = 10.sp,
                    fontWeight = if (active) FontWeight.Bold else FontWeight.Medium,
                    maxLines = 1
                )
            }
        }
    }
}

@Composable
fun ClipperPanel(
    enabled: Boolean,
    drive: Float,
    ceiling: Float,
    mix: Float,
    mode: Int,
    oversample: Int,
    onToggle: (Boolean) -> Unit,
    onDrive: (Float) -> Unit,
    onCeiling: (Float) -> Unit,
    onMix: (Float) -> Unit,
    onMode: (Int) -> Unit,
    onOversample: (Int) -> Unit
) {
    val accent = Color(0xFFFF8A3D)
    Column(
        modifier = Modifier
            .width(248.dp)
            .clip(RoundedCornerShape(6.dp))
            .background(Color(0xFF171B22))
            .border(1.dp, if (enabled) accent.copy(alpha = 0.7f) else Color(0xFF2E3542), RoundedCornerShape(6.dp))
            .padding(8.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "MASTER CLIPPER",
                color = if (enabled) accent else Color(0xFF8C96A8),
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold
            )
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(4.dp))
                    .background(if (enabled) accent else Color(0xFF2A313D))
                    .clickable { onToggle(!enabled) }
                    .padding(horizontal = 8.dp, vertical = 3.dp)
            ) {
                Text(
                    text = if (enabled) "ON" else "BYP",
                    color = if (enabled) Color.Black else Color(0xFFB8C2D4),
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        MasterOptionRow(
            items = listOf("Soft", "Hard", "Cubic", "Tape"),
            selectedIndex = mode.coerceIn(0, 3),
            accent = accent,
            onSelect = onMode
        )

        MasterOptionRow(
            items = listOf("1x OS", "2x OS", "4x OS"),
            selectedIndex = oversample.coerceIn(0, 2),
            accent = accent,
            onSelect = onOversample
        )

        Spacer(Modifier.height(2.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Knob(
                label = "Drive",
                value = drive,
                range = 0f..1f,
                accent = accent,
                format = { "${"%.1f".format(it * 24f)} dB" },
                onChange = onDrive
            )
            Knob(
                label = "Ceiling",
                value = ceiling,
                range = 0f..1f,
                accent = accent,
                format = { "${"%.1f".format(-12f + it * 12f)} dB" },
                onChange = onCeiling
            )
            Knob(
                label = "Mix",
                value = mix,
                range = 0f..1f,
                accent = accent,
                format = { "${(it * 100).toInt()}%" },
                onChange = onMix
            )
        }
    }
}

@Composable
fun LimiterPanel(
    enabled: Boolean,
    gain: Float,
    ceiling: Float,
    release: Float,
    lookahead: Float,
    truePeak: Boolean,
    onToggle: (Boolean) -> Unit,
    onGain: (Float) -> Unit,
    onCeiling: (Float) -> Unit,
    onRelease: (Float) -> Unit,
    onLookahead: (Float) -> Unit,
    onTruePeak: (Boolean) -> Unit
) {
    val accent = Color(0xFFFF4D6D)
    Column(
        modifier = Modifier
            .width(292.dp)
            .clip(RoundedCornerShape(6.dp))
            .background(Color(0xFF171B22))
            .border(1.dp, if (enabled) accent.copy(alpha = 0.7f) else Color(0xFF2E3542), RoundedCornerShape(6.dp))
            .padding(8.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "MASTER LIMITER",
                color = if (enabled) accent else Color(0xFF8C96A8),
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold
            )
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(4.dp))
                        .background(if (truePeak) Color(0xFF2563EB) else Color(0xFF2A313D))
                        .clickable { onTruePeak(!truePeak) }
                        .padding(horizontal = 7.dp, vertical = 3.dp)
                ) {
                    Text(
                        text = if (truePeak) "ISP ON" else "ISP OFF",
                        color = Color.White,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(4.dp))
                        .background(if (enabled) accent else Color(0xFF2A313D))
                        .clickable { onToggle(!enabled) }
                        .padding(horizontal = 8.dp, vertical = 3.dp)
                ) {
                    Text(
                        text = if (enabled) "ON" else "BYP",
                        color = if (enabled) Color.White else Color(0xFFB8C2D4),
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        Spacer(Modifier.height(2.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Knob(
                label = "Gain",
                value = gain,
                range = 0f..1f,
                accent = accent,
                format = { "+${"%.1f".format(it * 24f)} dB" },
                onChange = onGain
            )
            Knob(
                label = "Ceiling",
                value = ceiling,
                range = 0f..1f,
                accent = accent,
                format = { "${"%.1f".format(-6f + it * 6f)} dB" },
                onChange = onCeiling
            )
            Knob(
                label = "Release",
                value = release,
                range = 0f..1f,
                accent = accent,
                format = { "${(10 + it * 490).toInt()} ms" },
                onChange = onRelease
            )
            Knob(
                label = "Lookahead",
                value = lookahead,
                range = 0f..1f,
                accent = accent,
                format = { "${"%.1f".format(it * 5f)} ms" },
                onChange = onLookahead
            )
        }
    }
}
plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("org.jetbrains.kotlin.plugin.compose")
}

android {
    namespace = "com.minidaw.app"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.minidaw.app"
        minSdk = 26
        targetSdk = 35
        versionCode = 42
        versionName = "0.4.0-beta35"

        ndk {
            abiFilters += listOf("arm64-v8a")
        }
        externalNativeBuild {
            cmake {
                cppFlags += listOf("-std=c++20", "-O3", "-ffast-math", "-Wall")
                arguments += listOf("-DANDROID_STL=c++_shared")
            }
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = false
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions {
        jvmTarget = "17"
    }
    buildFeatures {
        compose = true
        prefab = true
    }
    externalNativeBuild {
        cmake {
            path = file("src/main/cpp/CMakeLists.txt")
            version = "3.22.1"
        }
    }
    packaging {
        jniLibs {
            useLegacyPackaging = true
        }
    }
}

dependencies {
    val composeBom = platform("androidx.compose:compose-bom:2024.12.01")
    implementation(composeBom)
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.material3:material3")
    implementation("androidx.compose.foundation:foundation")
    implementation("androidx.activity:activity-compose:1.9.3")
    implementation("androidx.core:core-ktx:1.15.0")
    implementation("com.google.oboe:oboe:1.9.0")
}
