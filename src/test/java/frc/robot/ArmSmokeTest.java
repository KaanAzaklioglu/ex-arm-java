// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertTrue;

import frc.robot.subsystems.Arm;
import org.junit.jupiter.api.Test;
import org.wpilib.hardware.hal.HAL;
import org.wpilib.simulation.PWMMotorControllerSim;

/**
 * Visible smoke tests. They are a quick check before you ask for a score: the robot builds, the
 * output is a real number, the hardware is released on close(), and the motor is being driven.
 */
class ArmSmokeTest {
  @Test
  void robotConstructsAndCloses() {
    HAL.initialize();
    Robot robot = assertDoesNotThrow(() -> new Robot());
    assertDoesNotThrow(robot::close);
  }

  @Test
  void outputIsFiniteForGoalZero() {
    HAL.initialize();
    try (Arm arm = new Arm()) {
      arm.reachGoal(0.0);
      double throttle = new PWMMotorControllerSim(Constants.MOTOR_PORT).getThrottle();
      assertTrue(Double.isFinite(throttle), "The motor output must be a finite number.");
    }
  }

  @Test
  void constructCloseConstructAgain() {
    HAL.initialize();
    // If close() forgets the motor or the encoder, the second construction fails because the
    // port is still in use.
    Arm first = assertDoesNotThrow(() -> new Arm());
    assertDoesNotThrow(first::close);
    Arm second =
        assertDoesNotThrow(
            () -> new Arm(),
            "Building a second Arm failed: close() must release the motor and the encoder.");
    assertDoesNotThrow(second::close);
  }

  @Test
  void motorIsDrivenTowardTheGoal() {
    HAL.initialize();
    try (Arm arm = new Arm()) {
      arm.reachGoal(1.0);
      double throttle = new PWMMotorControllerSim(Constants.MOTOR_PORT).getThrottle();
      assertTrue(
          throttle > 0.0,
          "TODO 4: the motor is not being driven yet. Add the controller output and the"
              + " feedforward and send the sum with motor.setVoltage(...).");
    }
  }
}
