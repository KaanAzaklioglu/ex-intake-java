Read only after you tried for 10 minutes.

# Hint 2: the approach

The four TODO steps:

1. Sensor: the beam break is a `DigitalInput`. It is active low, so a piece is seen when `beam.get()` is false. Store that in a boolean so the rest of your code can say `pieceSeen` instead of `!beam.get()`.
2. Pull: while an intake is requested and no piece is seen, send the roller a positive voltage. The data sheet gives kV (volts per radian per second of the roller). Voltage for a wanted speed is about kV times that speed, which is what `INTAKE_SPEED_RADPS` is for.
3. Hold: once the piece is seen, send 0 volts. Do not use a timer: the piece does not always arrive at the same moment, so the sensor is the only honest signal.
4. Eject and idle: while an eject is requested, send a negative voltage (about kV times `EJECT_SPEED_RADPS`, backwards). With nothing requested, send 0 volts. Finish by calling `motor.setVoltage(...)` once with the chosen number.

Notice that the piece is only pulled while the roller surface moves faster than a threshold listed in the data sheet. A tiny voltage will not move it, and that is on purpose.
