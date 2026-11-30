// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

/**
 * Ports, limits and the numbers you tune. The physical arm (gearing, mass, motor) is simulated by
 * the grader, not by this project; its data sheet is in README.md. Every angle in this project is
 * in radians, with 0 pointing horizontally and a positive angle raising the arm.
 */
public class Constants {
  public static final int MOTOR_PORT = 0;
  public static final int ENCODER_A_CHANNEL = 0;
  public static final int ENCODER_B_CHANNEL = 1;
  public static final int JOYSTICK_PORT = 0;

  /** Lowest legal goal, in radians. The hard stop is a little lower; stay above this. */
  public static final double MIN_GOAL = -0.20;
  /** Highest legal goal, in radians. The hard stop is a little higher; stay below this. */
  public static final double MAX_GOAL = 1.85;

  // Published feedforward numbers (they match the data sheet in README.md).
  public static final double ARM_KS = 0.0; // volts (V)
  public static final double ARM_KG = 0.339; // volts (V) to hold the arm horizontal; less as it rises
  public static final double ARM_KV = 1.984; // volts per radian per second (V/(rad/s))
  public static final double ARM_KA = 0.0115; // volts per radian per second squared (V/(rad/s^2))

  // Numbers you are expected to tune.
  public static final double ARM_KP = 6.0; // volts per radian of error: how hard feedback pushes
  public static final double ARM_KI = 0.0; // volts per radian-second of accumulated error
  public static final double ARM_KD = 0.0; // volts per rad/s of error rate: damps the motion
  public static final double MAX_VELOCITY = 2.0; // rad/s: top speed of the motion profile
  public static final double MAX_ACCELERATION = 4.0; // rad/s^2: how quickly the profile speeds up

  /** Goal used by the scaffolding Robot class when the trigger is held, in radians. */
  public static final double SETPOINT = 1.20;

  // distance per pulse = (angle per revolution) / (pulses per revolution) = (2 * Pi) / ppr
  // The encoder sits on the arm shaft, so one revolution of the encoder is one turn of the arm.
  public static final double ARM_ENCODER_RAD_PER_PULSE = 2.0 * Math.PI / 4096;
}
