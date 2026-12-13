# Second Shift | Game design

**Pitch:** The station needs two people to restart it. You are one person. Clock in twice.

The station clock refuses to tick while you stand still. Walk or make a deliberate step and the room advances. On the first pass, leave a recording of your route and clock presses. Rewind, watch your echo retrace it, and do the other half of the job. The player should understand the joke before getting the explanation: they turn right, hear the left clock click, and realize the person they were waiting for was them.

## First room: clock handshake

- Two clock assemblies on opposite sides of a compact station bay. Both face a stable central console. Keep them visible from a comfortable seated starting position; use the space between them for the echo path.
- **Record:** Tap Port. The tape marks a clock press on beat 1. Each deliberate action advances one beat; looking around or taking a breath does not. Rewind resets the room and retains the tape.
- **Replay:** Tap Starboard on beat 1. The recorded Port press fires on the same beat. The two clocks receive distinct responses marked ECHO and LIVE; the center console lights up. Pressing the same clock twice does not count.
- **Twist:** Synchronize specifically on beat 3. Step twice before recording the first press, then replay the same two steps and press the other clock. Failure keeps the tape so the player can retry without redoing recording.
- **Prototype boundary:** The implemented time control is a discrete explicit Step input and clock presses, not bodily locomotion. It uses three SpatialView attachment panels in a volumetric window, not room-scale anchoring. No sound, mesh, hands-only control, procedural levels, or second simultaneous echo yet.

## Build next in this order

1. Run the two puzzle modes in the official PICO emulator. Check that the two clocks can be targeted independently and they remain legible at default placement. Fix layout or interaction before adding art.
2. Build a single Mixed Stage bay with original clock-face geometry and a clear echo silhouette. Keep the three-panel prototype as a small test mode until stage input is proven. Make visual and caption cues independent of color.
3. Replace or supplement Step with seated-safe locomotion. Use a deliberate controller input first, not head motion. Only add physical locomotion after verifying floor origin, tracking and comfort; do not require walking across a real room. Keep explicit Step as a fallback.
4. Add short positional ticks, a clear synchronization chord, and a reduced-motion mode. Honour volume and offer text feedback when sound is muted.
5. Record a first-time run. Acceptance: a new player links the first pair within 60 seconds without being told the solution. Then verify marked-beat success, failure, replay and reset before designing another room.

## Later puzzle experiments

- **Borrowed minute:** The echo holds a clock's latch while you work the far side. Test if one held input is readable before adding a longer tape.
- **Out of phase:** The two clock faces show different marks, but a common time rail shows exactly when they align. Teach it in one static example before adding a second timing condition.
- **Two shifts ago:** A third station needs two echoes plus the player. Keep this out of the submission unless one echo tests well and there is a clear way to inspect/edit tapes.

Design references for follow-up: the official [PICO samples index](https://github.com/Pico-Developer/PICO-Spatial-SDK-Samples), [Welcome Space](https://github.com/Pico-Developer/PICO-Spatial-SDK-Sample-WelcomeSpace) for Stage and scene composition, and [SpatialView API](https://developer.picoxr.com/spatial-api/6.3.4/spatialui/foundation/com.pico.spatial.ui.foundation.content/-spatial-view.html) for attachment entities. Movement-driven time is a design reference only; no third-party game assets or source are included.
