package com.soundguy.picospace

import org.junit.Assert.*
import org.junit.Test

class LoopTest {
    @Test fun timeOnlyMovesOnActionAndTapeStartsFromZero() {
        val start = Loop.start()
        assertSame(start, start.rewind())
        val recorded = start.advance(Move.STEP).advance(Move.PORT)
        assertEquals(2, recorded.beat)
        assertEquals(listOf(Move.STEP, Move.PORT), recorded.recorded)
        val replay = recorded.rewind()
        assertEquals(0, replay.beat)
        assertNull(replay.echo)
        assertSame(recorded.recorded, replay.recorded)
    }

    @Test fun oppositeClocksOnSameBeatLink() {
        val loop = Loop.start().advance(Move.PORT).rewind().advance(Move.STARBOARD)
        assertEquals(Phase.SYNCED, loop.phase)
        assertTrue(loop.liveAt(Pad.STARBOARD))
        assertTrue(loop.echoAt(Pad.PORT))
        assertSame(loop, loop.advance(Move.STEP))
    }

    @Test fun sameClockAndExpiredEchoDoNotLink() {
        val same = Loop.start().advance(Move.PORT).rewind().advance(Move.PORT)
        assertEquals(Phase.REPLAY, same.phase)
        val noEcho = same.advance(Move.STARBOARD)
        assertNull(noEcho.echo)
        assertEquals(Phase.MISSED, noEcho.advance(Move.STEP).advance(Move.STEP).advance(Move.STEP).phase)
    }

    @Test fun markedBeatModeAcceptsBeatThreeAndRejectsEarlyLink() {
        val replay = Loop.start(Mode.ALIGN).advance(Move.PORT).advance(Move.STEP).advance(Move.PORT).rewind()
        val early = replay.advance(Move.STARBOARD)
        assertEquals(Phase.REPLAY, early.phase)
        assertEquals(Phase.SYNCED, early.advance(Move.STEP).advance(Move.STARBOARD).phase)
        assertEquals(Phase.MISSED, early.advance(Move.STEP).advance(Move.STEP).phase)
    }

    @Test fun failedReplayCanRetryWithoutRerecording() {
        val replay = Loop.start(Mode.ALIGN).advance(Move.STEP).advance(Move.STEP).advance(Move.STARBOARD).rewind()
        val missed = replay.advance(Move.STEP).advance(Move.STEP).advance(Move.STEP)
        val again = missed.retryReplay()
        assertEquals(replay, again)
        assertEquals(Phase.SYNCED, again.advance(Move.STEP).advance(Move.STEP).advance(Move.PORT).phase)
    }

    @Test fun recordingCannotOverrunCapacityOrRewindAnAllStepTape() {
        val end = (1..5).fold(Loop.start()) { state, _ -> state.advance(Move.STEP) }
        assertFalse(end.canAdvance())
        assertFalse(end.canRewind())
        assertSame(end, end.advance(Move.PORT))
        assertSame(end, end.rewind())
    }

    @Test fun markedBeatRequiresAClockOnTheRecordedMark() {
        val early = Loop.start(Mode.ALIGN).advance(Move.PORT).advance(Move.STEP)
        assertFalse(early.canRewind())
        val missedMark = early.advance(Move.STEP).advance(Move.STARBOARD)
        assertSame(missedMark, missedMark.rewind())
        val clockOnMark = early.advance(Move.STARBOARD)
        assertTrue(clockOnMark.canRewind())
        assertEquals(Phase.REPLAY, clockOnMark.rewind().phase)
    }

}
