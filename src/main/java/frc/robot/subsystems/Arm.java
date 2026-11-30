// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import frc.robot.Constants;
import org.wpilib.drivers.motor.PWMSparkMax;
import org.wpilib.hardware.rotation.Encoder;

/**
 * Arm subsystem. Your job: fill in the four TODO markers below so the arm reaches a goal angle and
 * holds it. Angles are in radians: 0 is horizontal and a positive angle raises the arm. Gravity
 * pulls hardest when the arm is horizontal and not at all when it points straight up, so the
 * holding voltage changes with the angle. Run {@code ./gradlew test} for a quick check and {@code
 * ./gradlew grade} for a score.
 */
public class Arm implements AutoCloseable {
  // TODO(1) Build an ArmFeedforward from the four feedforward constants in Constants
  //         (ARM_KS, ARM_KG, ARM_KV, ARM_KA) and keep it in a field here.

  // TODO(2) Build a ProfiledPIDController from ARM_KP, ARM_KI and ARM_KD, with
  //         TrapezoidProfile.Constraints made from MAX_VELOCITY and MAX_ACCELERATION, and keep it
  //         in a field here.

  private final Encoder encoder =
      new Encoder(Constants.ENCODER_A_CHANNEL, Constants.ENCODER_B_CHANNEL);
  private final PWMSparkMax motor = new PWMSparkMax(Constants.MOTOR_PORT);

  /** Subsystem constructor. */
  public Arm() {
    // The encoder reports radians: every pulse is a small part of one turn.
    encoder.setDistancePerPulse(Constants.ARM_ENCODER_RAD_PER_PULSE);
  }

  /**
   * Run the control loop for one 20 ms step: move toward the goal and hold it there. The grader
   * calls this every step with the current goal.
   *
   * @param goalRad the angle to reach, in radians (0 is horizontal, positive raises the arm)
   */
  public void reachGoal(double goalRad) {
    // TODO(3) Keep the goal inside the legal range (Constants.MIN_GOAL to Constants.MAX_GOAL)
    //         before you use it. A clamp does this in one line.

    // TODO(4) Ask your profiled controller for its output at the encoder angle, add the
    //         feedforward for the profile's current angle and velocity, and send the sum to the
    //         motor with motor.setVoltage(...).

    // Placeholder so the project compiles: commands 0 volts until you finish the last step.
    motor.setVoltage(0.0);
  }

  /** Stop the motor output. */
  public void stop() {
    motor.setThrottle(0.0);
  }

  /** Already done for you: frees the motor and encoder so the grader can build a fresh Arm. */
  @Override
  public void close() {
    encoder.close();
    motor.close();
  }
}
