// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import frc.robot.subsystems.Intake;
import org.junit.jupiter.api.Test;
import org.wpilib.hardware.hal.HAL;
import org.wpilib.simulation.PWMMotorControllerSim;

/**
 * Visible smoke tests. They are a quick check before you ask for a score: the robot builds, the hardware is
 * released on close(), the roller is quiet with nothing requested, and an eject request turns it backwards.
 */
class IntakeSmokeTest {
  @Test
  void robotConstructsAndCloses() {
    HAL.initialize();
    Robot robot = assertDoesNotThrow(() -> new Robot());
    assertDoesNotThrow(robot::close);
  }

  @Test
  void constructCloseConstructAgain() {
    HAL.initialize();
    // If close() forgets the motor or the beam break, the second construction fails because the
    // port is still in use.
    Intake first = assertDoesNotThrow(() -> new Intake());
    assertDoesNotThrow(first::close);
    Intake second =
        assertDoesNotThrow(
            () -> new Intake(),
            "Building a second Intake failed: close() must release the motor and the beam break.");
    assertDoesNotThrow(second::close);
  }

  @Test
  void rollerIsQuietWhenNothingIsRequested() {
    HAL.initialize();
    try (Intake intake = new Intake()) {
      intake.update(false, false);
      double throttle = new PWMMotorControllerSim(Constants.MOTOR_PORT).getThrottle();
      assertEquals(0.0, throttle, 1e-9, "With nothing requested the roller must not be driven.");
    }
  }

  @Test
  void ejectRunsTheRollerBackwards() {
    HAL.initialize();
    try (Intake intake = new Intake()) {
      intake.update(false, true);
      double throttle = new PWMMotorControllerSim(Constants.MOTOR_PORT).getThrottle();
      assertTrue(
          throttle < 0.0,
          "TODO 4: an eject request does not turn the roller backwards yet. Add the logic and"
              + " send the result with motor.setVoltage(...).");
    }
  }
}
