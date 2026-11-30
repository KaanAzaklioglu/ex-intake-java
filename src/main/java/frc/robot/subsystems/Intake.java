// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import frc.robot.Constants;
import org.wpilib.drivers.motor.PWMSparkMax;
import org.wpilib.hardware.discrete.DigitalInput;

/**
 * Intake subsystem. Your job: fill in the four TODO markers below so the roller pulls a piece in, stops when the
 * beam break sees it, holds it, and ejects it on request. There is no encoder: the beam break is your only sensor.
 * Positive volts pull a piece in and negative volts push it out. Run {@code ./gradlew test} for a quick check and
 * {@code ./gradlew grade} for a score.
 */
public class Intake implements AutoCloseable {
  private final DigitalInput beam = new DigitalInput(Constants.BEAM_CHANNEL);
  private final PWMSparkMax motor = new PWMSparkMax(Constants.MOTOR_PORT);

  /** Subsystem constructor. */
  public Intake() {}

  /**
   * Run the logic for one 20 ms step. The grader calls this every step with the two requests.
   *
   * @param intakeRequested true while the driver wants a piece pulled in
   * @param ejectRequested true while the driver wants the held piece pushed out
   */
  public void update(boolean intakeRequested, boolean ejectRequested) {
    // TODO(1) Read the beam break. The sensor is active low: beam.get() is false while a piece blocks
    //         it. Keep the answer in a boolean such as pieceSeen so the rest of the code reads clearly.

    // TODO(2) While an intake is requested and no piece is seen yet, run the roller forward. Pick the
    //         volts from the roller speed you want: kV times INTAKE_SPEED_RADPS is a good start.

    // TODO(3) As soon as the piece is seen, stop the roller and keep it stopped, so the piece is held
    //         and the roller does not push it against the end stop.

    // TODO(4) While an eject is requested, run the roller backwards (it wins over an intake request).
    //         With nothing requested the roller stays off. Send the result with motor.setVoltage(...).

    // Placeholder so the project compiles: commands 0 volts until you finish the last step.
    motor.setVoltage(0.0);
  }

  /** Stop the motor output. */
  public void stop() {
    motor.setThrottle(0.0);
  }

  /** Already done for you: frees the motor and the beam break so the grader can build a fresh Intake. */
  @Override
  public void close() {
    beam.close();
    motor.close();
  }
}
