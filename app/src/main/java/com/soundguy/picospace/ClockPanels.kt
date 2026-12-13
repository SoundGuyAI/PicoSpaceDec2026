package com.soundguy.picospace

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.pico.spatial.ui.design.Button
import com.pico.spatial.ui.design.Text
import com.pico.spatial.ui.foundation.material.backgroundMaterial
import com.pico.spatial.ui.platform.Material

@Composable
internal fun ClockPanel(pad: Pad, loop: Loop, press: () -> Unit) {
    val name = if (pad == Pad.PORT) "PORT" else "STARBOARD"
    Column(
        modifier = Modifier.width(270.dp).backgroundMaterial(true, Material.Thin).padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Text("$name CLOCK", fontSize = 21.sp)
        Text("0${loop.beat} / 0${loop.mode.limit}", fontSize = 32.sp)
        Text(when {
            loop.liveAt(pad) && loop.echoAt(pad) -> "LIVE + ECHO"
            loop.liveAt(pad) -> "LIVE"
            loop.echoAt(pad) -> "ECHO"
            else -> "IDLE"
        })
        Button(onClick = press, enabled = loop.canAdvance()) { Text("Press $name") }
    }
}

@Composable
internal fun Console(loop: Loop, step: () -> Unit, rewind: () -> Unit, reset: () -> Unit, retry: () -> Unit, switchMode: () -> Unit) {
    Column(
        modifier = Modifier.width(610.dp).backgroundMaterial(true, Material.Thin).padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Text("SECOND SHIFT  /  ${loop.mode.caption}", fontSize = 23.sp)
        Text(when (loop.phase) {
            Phase.RECORD -> when {
                loop.mode.targetBeat != null && loop.beat >= loop.mode.targetBeat && !loop.canRewind() ->
                    "No clock on beat ${loop.mode.targetBeat}. Reset and press a clock on the marked beat."
                !loop.canAdvance() && !loop.canRewind() -> "No clock on the tape. Reset and record a clock press."
                loop.mode.targetBeat != null -> "Record one clock press on beat 3, then rewind."
                else -> "Press either clock, then rewind."
            }
            Phase.REPLAY -> "Take the other clock on the same beat as your echo."
            Phase.SYNCED -> "CLOCKS LINKED. Past you finally pulled their weight."
            Phase.MISSED -> "MISSED. Retry the echo or start a new recording."
        })
        val tape = (0 until loop.mode.limit).joinToString("    ") { index ->
            val signal = when (loop.recorded.getOrNull(index)) {
                Move.PORT -> "P"
                Move.STARBOARD -> "S"
                Move.STEP -> "+"
                null -> "."
            }
            "${index + 1}:$signal${if (loop.mode.targetBeat == index + 1) "*" else ""}"
        }
        Text("TAPE   $tape")
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = step, enabled = loop.canAdvance()) { Text("Step +1") }
            if (loop.phase == Phase.MISSED) {
                Button(onClick = retry) { Text("Retry tape") }
            } else {
                Button(onClick = rewind, enabled = loop.canRewind()) { Text("Rewind") }
            }
            Button(onClick = reset) { Text("Reset") }
            Button(onClick = switchMode) { Text("Change puzzle") }
        }
    }
}
