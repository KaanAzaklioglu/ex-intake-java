// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

/**
 * Ports and the numbers you tune. The physical intake (motor, roller, piece, beam break) is simulated by the grader,
 * not by this project; its data sheet is in README.md. The roller speed is in radians per second of the roller
 * itself, and positive volts pull a piece in.
 */
public class Constants {
  public static final int MOTOR_PORT = 0;
  public static final int BEAM_CHANNEL = 0;
  public static final int JOYSTICK_PORT = 0;

  // Published feedforward numbers (they match the data sheet in README.md). A roller has no gravity and no friction
  // term, so only kV and kA are not zero.
  public static final double INTAKE_KS = 0.0; // volts (V)
  public static final double INTAKE_KG = 0.0; // volts (V)
  public static final double INTAKE_KV = 0.154; // volts per radian per second (V/(rad/s))
  public static final double INTAKE_KA = 0.0124; // volts per radian per second squared (V/(rad/s^2))

  // Numbers you are expected to tune.
  public static final double INTAKE_SPEED_RADPS = 40.0; // rad/s: roller speed while pulling a piece in
  public static final double EJECT_SPEED_RADPS = 40.0; // rad/s: roller speed (backwards) while ejecting
}
