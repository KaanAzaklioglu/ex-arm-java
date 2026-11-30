// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import frc.robot.subsystems.Arm;
import org.wpilib.driverstation.Joystick;
import org.wpilib.framework.TimedRobot;

/**
 * Scaffolding robot: hold the trigger to raise the arm to the setpoint, release it to go back to
 * horizontal. The grader does not use this class; it drives your Arm class directly.
 */
public class Robot extends TimedRobot {
  private final Joystick joystick = new Joystick(Constants.JOYSTICK_PORT);
  private final Arm arm = new Arm();

  public Robot() {}

  @Override
  public void teleopPeriodic() {
    if (joystick.getTrigger()) {
      arm.reachGoal(Constants.SETPOINT);
    } else {
      arm.reachGoal(0.0);
    }
  }

  @Override
  public void disabledInit() {
    arm.stop();
  }

  @Override
  public void close() {
    arm.close();
    super.close();
  }
}
