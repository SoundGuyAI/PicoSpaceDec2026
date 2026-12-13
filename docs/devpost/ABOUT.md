# Space and time | Devpost About draft

*Second Shift is the starter’s working title. Draft describes the prototype source; the Android build and PICO emulator playthrough still need verification.*

**Tagline:** Clock in twice. Your past self is the crew you didn't have.

## Inspiration

A space station asks for two crew members to restart it. What if a station with one person could borrow a second person from a few seconds ago? Second Shift turns that idea into a puzzle: the first time through, you leave one half of the solution. The second time, you meet it.

## What it does

Start at a console between two station clocks. Press one clock to leave a mark on your tape, then rewind. On the next pass, the mark replays on the beat you recorded it. Press the opposite clock on that beat to link the pair. The second puzzle adds an appointment: the link has to happen on beat three. Time only advances on a clock press or an explicit step, so you can look between clocks and plan your next move.

## How it was built

The starter uses Kotlin and the native PICO Spatial SDK. The Port clock, Starboard clock and console are separate panels inside a volumetric spatial window. The puzzle rules live outside the view code so beats, recorded actions and retries can be tested without the emulator.

The starter was prepared with AI coding assistance. The final Devpost entry should list the tools and model names actually used and explain what they contributed.

## Challenges

The key design problem is making two versions of the same player easy to tell apart. Each clock labels the actor that touched it, and the tape shows where the echo will act next. A missed beat does not delete the original recording: replay remains something you can practice, not a penalty that makes you start over.

## What's next

Turn the prototype's controls into physical-looking clock faces on the walls of a small station bay. Add positional ticks and a visible echo path, then test a movement control that can advance time without requiring the player to walk around their room.
