# Arm (Java)

Arm CAD: Codeblvd Arm (self-made), CC BY 4.0 (creativecommons.org/licenses/by/4.0/)

## Goal

Make a simulated arm swing to a goal angle and hold it there. You write the control code in `Arm.reachGoal`; a hidden grader drives it through several situations and gives you a score out of 100. All angles are in radians: 0 is horizontal and a positive angle raises the arm.

## The real game

The replay CAD is a single-jointed arm from FRC 2023 CHARGED UP. Its claw holds a Cone, and a slice of the Grid stands in front of it: the hybrid floor, the mid and high Cone poles (34 in and 46 in tall) and the two Cube shelves (23.5 in and 35.5 in up).

| Named angle | Goal | Where the wrist is on the CAD |
| ----------- | ---- | ----------------------------- |
| STOW | 0 rad | level with the pivot, 0.70 m up |
| MID | about 0.35 rad | level with the top of the mid Cone pole |
| HIGH | about 1.2 rad | level with the top of the high Cone pole |

The Grid in the picture is the real size, and a real robot needs an extending arm to reach across it. The grader picks its own goals. The names are only for you.

## What is in this project

| Path | What it is |
| ---- | ---------- |
| `src/main/java/frc/robot/subsystems/Arm.java` | The class you finish. Four numbered `TODO` markers. `close()` is already done. |
| `src/main/java/frc/robot/Constants.java` | Ports, legal goal range, the published feedforward numbers, and the numbers you tune. |
| `src/main/java/frc/robot/Robot.java` | Scaffolding robot (trigger raises the arm). The grader does not use it. |
| `src/test/java/frc/robot/ArmSmokeTest.java` | Four quick checks you can run any time. |
| `hints/` | Three hints, from a small nudge to a near-solution. |
| `CREDITS.md` | Where the CAD and the code come from. |

There is no physics model in this project. The simulated mechanism lives in the grader, so your code only talks to
motors and sensors, like on a real robot.

## Data sheet

| Item | Value |
| ---- | ----- |
| Motor | one NEO |
| Gearing | 100 to 1 |
| Arm length | 0.5 m |
| Arm mass | 3.0 kg |
| Travel | -0.35 to 2.05 rad, with hard stops |
| Legal goals | -0.20 to 1.85 rad |
| Start | 0 rad (horizontal) |
| Feedforward | kS 0, kG 0.339, kV 1.984, kA 0.0115 |
| Loop time | 20 ms |
| Motor | PWM channel 0 |
| Encoder | DIO channels 0 and 1 |

`kG` is the volts that hold the arm up when it is horizontal. Gravity pulls less as the arm rises, so what you send for gravity has to change with the angle.

## What is scored

Each item below is worth part of the 100 points. The grader tells you what it measured, never the limits it compares against.

- Reaches each goal.
- Does not overshoot the goal.
- Settles in a reasonable time.
- Stays inside both soft limits, the lower one and the upper one.
- Holds still without chatter in the motor command.
- Still works when the weight, the length or the drive strength changes.
- Does not draw absurd current.

A score of 85 or more out of 100 is a green. If the arm never gets near the goal, the other checks are not scored, so start by making it move to the goal.

## How to run it

1. `./gradlew test` runs the four smoke tests. On the starter exactly one is red and its message names the step to do next. Make that one green first.
2. `./gradlew grade` downloads the grader (once), runs your `Arm` through the scenarios and prints a score table
   with a short tip for every check that lost points. Run it as often as you like.

The grade also writes two files under `build/codeblvd/`:

- `score.json`: the table in machine-readable form.
- `trace.json`: the recorded run of the practice scenario (angle, goal, velocity, voltage, current over time). The Codeblvd viewer plays it back (see "See your run" below).

A line per grade is added to `.codeblvd/history.jsonl` in this project so you can see your own progress. It stays on your computer.

## See your run

1. `./gradlew grade` writes `build/codeblvd/trace.json`.
2. Get the file. On your own computer it is already in the project folder. In a Codespace, open `build/codeblvd`,
   right-click `trace.json` in the Explorer and choose Download. If you do not see Download, open the file, copy all
   its text and use the paste box in step 3.
3. Open the Codeblvd site, open the Arm page and choose "Watch a run on the real CAD". Then choose the file or
   drop it on the page, or open "Paste the file text" and paste it.
4. The score shown there comes from your file and is not verified. The real score is the one `./gradlew grade` prints
   and `score.json` holds.

## Hints

Try on your own for ten minutes first. Then open `hints/hint-1.md`. Still stuck? `hint-2.md`, then `hint-3.md`.

## A simplified model

This is a simplified simulation. A real robot also needs SysId to measure its feedforward numbers and tuning on the hardware: friction, backlash, a real center of gravity and battery sag all add effects that this exercise leaves out.

## Optional note

Write one line for yourself: what happened to the arm when you used a constant holding voltage instead of one that follows the angle?
