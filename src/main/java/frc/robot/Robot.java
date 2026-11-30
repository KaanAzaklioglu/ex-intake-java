// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import frc.robot.subsystems.Intake;
import org.wpilib.driverstation.Joystick;
import org.wpilib.framework.TimedRobot;

/**
 * Scaffolding robot: hold the trigger to pull a piece in, hold button 2 to eject it. The grader does not use this
 * class; it drives your Intake class directly.
 */
public class Robot extends TimedRobot {
  private final Joystick joystick = new Joystick(Constants.JOYSTICK_PORT);
  private final Intake intake = new Intake();

  public Robot() {}

  @Override
  public void teleopPeriodic() {
    intake.update(joystick.getTrigger(), joystick.getRawButton(2));
  }

  @Override
  public void disabledInit() {
    intake.stop();
  }

  @Override
  public void close() {
    intake.close();
    super.close();
  }
}
