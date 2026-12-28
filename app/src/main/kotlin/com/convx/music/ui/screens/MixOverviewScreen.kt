package com.convx.music.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun MixOverviewScreen() {
    Column(Modifier.padding(16.dp)) {
        Text("Mix (AutoMix)")
        Spacer(Modifier.height(8.dp))
        Text("Queue tracks: BPM + key (demo)")
        Spacer(Modifier.height(8.dp))
        Row(Modifier.fillMaxWidth()) {
            Text("Track A  120 BPM  C#m")
            Spacer(Modifier.weight(1f))
            Text("Auto")
            Switch(checked = true, onCheckedChange = {})
        }
        Spacer(Modifier.height(16.dp))
        Text("Edit Transition")
        Spacer(Modifier.height(8.dp))
        Text("Dual waveform: outro | intro")
        Spacer(Modifier.height(8.dp))
        Text("Presets: Auto / Fade / Rise / Blend")
        Spacer(Modifier.height(8.dp))
        Text("Duration (bars): 2 / 4 / 8")
        Spacer(Modifier.height(8.dp))
        Text("Bass swap: on/off")
        Spacer(Modifier.height(8.dp))
        Button(onClick = {}) { Text("Preview transition") }
        Spacer(Modifier.height(8.dp))
        Button(onClick = {}) { Text("Save custom per song pair") }
    }
}
