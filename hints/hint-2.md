Read only after you tried for 10 minutes.

# Hint 2: the approach

The four TODO steps, with the WPILib classes to look up:

1. Feedforward: build an `ArmFeedforward` from the four feedforward constants (kS, kG, kV, kA). It answers "how many volts does this motion need if the model were perfect?" Its gravity term is kG times the cosine of the angle, and the angle must be in radians.
2. Feedback: build a `ProfiledPIDController` from kP, kI and kD. Its last argument is a `TrapezoidProfile.Constraints` made from the maximum velocity and maximum acceleration constants. The profile turns a far-away goal into a smooth path.
3. Legal range: clamp the goal between the minimum and maximum goal constants before you give it to the controller. The legal range has a lower end and an upper end, and both matter.
4. Output: set the goal on the controller, ask it for its output with the encoder angle, and ask the feedforward for its volts using the angle and the velocity of the controller's current profile setpoint. Add the two and send the sum with `motor.setVoltage(...)`.

The profile setpoint is where the profile wants the arm to be right now. Use its position and velocity for the feedforward, so the gravity term follows the path.

After this works, tune kP, kD and the profile limits and watch the score table.
