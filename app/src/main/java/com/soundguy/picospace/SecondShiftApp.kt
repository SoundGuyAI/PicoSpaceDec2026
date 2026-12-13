package com.soundguy.picospace

import android.app.Application
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.pico.spatial.core.ecs.TransformComponent
import com.pico.spatial.core.math.Vector3
import com.pico.spatial.ui.design.PicoTheme
import com.pico.spatial.ui.foundation.content.SpatialView
import com.pico.spatial.ui.foundation.dsl.DefaultWindowContainer
import com.pico.spatial.ui.foundation.dsl.SpatialAppScope
import com.pico.spatial.ui.foundation.dsl.launch
import com.pico.spatial.ui.platform.stub.SpatialLaunchActivity

class LaunchActivity : SpatialLaunchActivity()

class SecondShiftApp : Application() {
    override fun onCreate() {
        super.onCreate()
        launch(::secondShift)
    }
}

private fun secondShift(scope: SpatialAppScope) = with(scope) {
    DefaultWindowContainer { PicoTheme { Chamber() } }
}

@Composable
private fun Chamber() {
    var loop by remember { mutableStateOf(Loop.start()) }
    SpatialView(
        modifier = Modifier.size(1280.dp, 900.dp),
        initial = { content, attachments ->
            placements.forEach { (id, position) ->
                attachments.entity(id)?.let { entity ->
                    entity.components.get<TransformComponent>()?.setPosition(position)
                    content.addEntity(entity)
                }
            }
        },
        attachments = {
            AttachmentPanel(id = "port") { PicoTheme { ClockPanel(Pad.PORT, loop) { loop = loop.advance(Move.PORT) } } }
            AttachmentPanel(id = "starboard") { PicoTheme { ClockPanel(Pad.STARBOARD, loop) { loop = loop.advance(Move.STARBOARD) } } }
            AttachmentPanel(id = "console") {
                PicoTheme {
                    Console(loop,
                        step = { loop = loop.advance(Move.STEP) },
                        rewind = { loop = loop.rewind() },
                        reset = { loop = Loop.start(loop.mode) },
                        retry = { loop = loop.retryReplay() },
                        switchMode = { loop = Loop.start(if (loop.mode == Mode.LINK) Mode.ALIGN else Mode.LINK) },
                    )
                }
            }
        },
    )
}

private val placements = mapOf(
    "port" to Vector3(-0.31f, 0.12f, 0.0f),
    "starboard" to Vector3(0.31f, 0.12f, 0.08f),
    "console" to Vector3(0f, -0.21f, 0.15f),
)
