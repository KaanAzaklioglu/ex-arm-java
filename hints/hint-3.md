Read only after you tried for 10 minutes.

Pseudo-code for reachGoal. Plain steps, no gains: finding good values is your job.

1. Take the goal you were given and squeeze it into the legal range, so it is never below the lowest legal goal or above the highest one.
2. Hand that safe goal to the profiled controller.
3. Read the encoder angle (in radians) and ask the controller for its feedback output at that angle.
4. Read the position and the velocity of the controller's profile setpoint right now.
5. Ask the feedforward for the volts for that setpoint. Its gravity part is kG times the cosine of the angle, so it holds the arm up at every angle, not just one.
6. Add the feedback output and the feedforward volts.
7. Send that sum to the motor as a voltage.

Then tune: raise or lower the feedback gain and the profile limits one at a time and read the tips in the score table.
