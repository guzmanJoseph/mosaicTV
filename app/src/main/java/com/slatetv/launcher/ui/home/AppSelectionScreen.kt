package com.slatetv.launcher.ui.home

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.slatetv.launcher.apps.LaunchableApp

@Composable
fun AppSelectionScreen(
    apps: List<LaunchableApp>,
    selectedPackages: List<String>,
    onSelectionChanged: (List<String>) -> Unit,
    onRestoreDefault: () -> Unit,
) {
    val selected = remember(apps, selectedPackages) {
        mutableStateListOf<String>().also { it.addAll(selectedPackages) }
    }
    val firstFocus = remember { FocusRequester() }
    LaunchedEffect(apps) {
        if (apps.isNotEmpty()) firstFocus.requestFocus()
    }

    Column(
        Modifier.fillMaxSize()
            .background(Color(0xFF101114))
            .padding(horizontal = 72.dp, vertical = 34.dp),
    ) {
        Text("Settings  /  Apps", color = Color(0xFFBFC1C7), fontSize = 15.sp)
        Spacer(Modifier.height(12.dp))
        Row(verticalAlignment = Alignment.Bottom) {
            Text("Choose your apps", color = Color.White, fontSize = 30.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.width(18.dp))
            Text("${selected.size} of 8 selected", color = Color(0xFFB8BBC2), fontSize = 16.sp)
        }
        Spacer(Modifier.height(7.dp))
        Text(
            "Choose the installed TV apps shown on your home screen. Changes save automatically.",
            color = Color(0xFFA8ABB2), fontSize = 14.sp,
        )
        Spacer(Modifier.height(16.dp))
        Column(
            Modifier.weight(1f).fillMaxWidth().verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(7.dp),
        ) {
            apps.forEachIndexed { index, app ->
                val checked = app.packageName in selected
                var focused by remember(app.packageName) { androidx.compose.runtime.mutableStateOf(false) }
                Row(
                    Modifier.fillMaxWidth()
                        .then(if (index == 0) Modifier.focusRequester(firstFocus) else Modifier)
                        .onFocusChanged { focused = it.isFocused }
                        .tvAction {
                            if (checked) {
                                if (selected.size > 1) {
                                    selected.remove(app.packageName)
                                    onSelectionChanged(selected.toList())
                                }
                            } else if (selected.size < 8) {
                                selected.add(app.packageName)
                                onSelectionChanged(selected.toList())
                            }
                        }
                        .background(if (focused) Color(0xFF202126) else Color(0xFF17181C), RoundedCornerShape(11.dp))
                        .border(
                            if (focused) 2.dp else 1.dp,
                            if (focused) Color(0xFFFF5260) else Color(0xFF33353B),
                            RoundedCornerShape(11.dp),
                        )
                        .padding(horizontal = 18.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Column(Modifier.weight(1f)) {
                        Text(app.label, color = Color.White, fontSize = 17.sp, fontWeight = FontWeight.Medium)
                        Text(app.packageName, color = Color(0xFF92959D), fontSize = 11.sp)
                    }
                    Text(
                        when {
                            checked -> "✓  ADDED"
                            selected.size >= 8 -> "LIMIT 8"
                            else -> "ADD"
                        },
                        color = if (checked) Color(0xFF42FF91) else Color(0xFFB8BBC2),
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                    )
                }
            }
            if (apps.isEmpty()) {
                Text("No launchable TV apps found.", color = Color(0xFFB8BBC2), fontSize = 16.sp)
            }
        }
        Spacer(Modifier.height(12.dp))
        var resetFocused by remember { androidx.compose.runtime.mutableStateOf(false) }
        Row(
            Modifier.onFocusChanged { resetFocused = it.isFocused }
                .tvAction { onRestoreDefault() }
                .background(if (resetFocused) Color(0xFF26272D) else Color.Transparent, RoundedCornerShape(10.dp))
                .border(1.dp, if (resetFocused) Color.White else Color(0xFF555760), RoundedCornerShape(10.dp))
                .padding(horizontal = 17.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text("Restore default apps", color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
        }
        Spacer(Modifier.height(8.dp))
        Text("OK  Add or remove     BACK  Return to Settings", color = Color(0xFF92959D), fontSize = 12.sp)
    }
}
