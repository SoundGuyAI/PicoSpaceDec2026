package com.soundguy.picospace

enum class Mode(val caption: String, val limit: Int, val targetBeat: Int?) {
    LINK("Link the clocks", 5, null),
    ALIGN("Hit the marked beat", 5, 3),
}
enum class Pad { PORT, STARBOARD }
enum class Move { PORT, STARBOARD, STEP }
enum class Phase { RECORD, REPLAY, MISSED, SYNCED }

data class Loop private constructor(
    val mode: Mode,
    val phase: Phase,
    val beat: Int,
    val recorded: List<Move>,
    val live: Move?,
    val echo: Move?,
) {
    fun advance(move: Move): Loop {
        if (phase != Phase.RECORD && phase != Phase.REPLAY) return this
        if (beat == mode.limit) return this
        val nextBeat = beat + 1
        if (phase == Phase.RECORD) return copy(beat = nextBeat, recorded = recorded + move, live = move)
        val past = recorded.getOrNull(beat)
        val both = (move == Move.PORT && past == Move.STARBOARD) ||
            (move == Move.STARBOARD && past == Move.PORT)
        val inTime = mode.targetBeat == null || mode.targetBeat == nextBeat
        val nextPhase = when {
            both && inTime -> Phase.SYNCED
            nextBeat == mode.limit || (mode.targetBeat != null && nextBeat >= mode.targetBeat) -> Phase.MISSED
            else -> Phase.REPLAY
        }
        return copy(phase = nextPhase, beat = nextBeat, live = move, echo = past)
    }

    fun rewind(): Loop = if (canRewind()) {
        copy(phase = Phase.REPLAY, beat = 0, live = null, echo = null)
    } else this

    fun retryReplay(): Loop = if (phase == Phase.MISSED) {
        copy(phase = Phase.REPLAY, beat = 0, live = null, echo = null)
    } else this

    fun canAdvance() = (phase == Phase.RECORD || phase == Phase.REPLAY) && beat < mode.limit
    fun canRewind(): Boolean = phase == Phase.RECORD && when (val mark = mode.targetBeat) {
        null -> recorded.any { it == Move.PORT || it == Move.STARBOARD }
        else -> recorded.getOrNull(mark - 1).let { it == Move.PORT || it == Move.STARBOARD }
    }
    fun liveAt(pad: Pad) = live?.name == pad.name
    fun echoAt(pad: Pad) = echo?.name == pad.name

    companion object {
        fun start(mode: Mode = Mode.LINK) = Loop(mode, Phase.RECORD, 0, emptyList(), null, null)
    }
}
