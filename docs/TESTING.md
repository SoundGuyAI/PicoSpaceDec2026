# Emulator checks | Pending

1. Build from a clean checkout with the documented SDK/JDK. Select the official PICO emulator and note its release version, app commit, APK checksum and successful install/launch.
2. Check the Port and Starboard clocks and console all render, show readable labels, and accept separate ray clicks. Check small text and button clipping. Wait ten seconds and confirm the beat stays put. Inspect actual screenshots rather than treating launch as visual verification.
3. Press Port, Rewind, then Starboard. Both clocks must signal distinct participants and freeze on a successful beat. Reset; press Port, Rewind, then Port. No win. Repeat reversed to confirm symmetry.
4. Change puzzle. Step twice, press Starboard, Rewind, Step twice, press Port. Beat 3 wins. Repeat, but miss beat 3; Retry tape retains the original sequence. Reset clears all labels and the tape. Switch puzzles again to verify mode reset.
5. Exit and reopen. Verify no crashes or persistent duplicate attachment panels. Check the full judge click path from a clean install before recording footage.

A pure Kotlin/JVM run has passed all seven tests in `LoopTest.kt`, covering synchronization, wrong target, wrong beat, rewind, retry and tape bounds. This does not verify Android assembly, SDK linkage, panel layout, or spatial pointer behavior.
