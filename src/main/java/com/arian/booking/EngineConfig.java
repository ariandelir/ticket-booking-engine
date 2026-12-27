package com.arian.booking;

/**
 * Immutable runtime configuration for the ticket booking engine.
 * Enforces all domain invariants via fail-fast constructor validation.
 */
public class EngineConfig {

    private final String engineName;
    private final String version;
    private final int maxSeatsPerBooking;

    public EngineConfig(String engineName, String version, int maxSeatsPerBooking) {
        // Short-circuit null checks prevent NullPointerException before calling isBlank()
        if (engineName == null || engineName.isBlank()) {
            throw new IllegalArgumentException("engineName must not be null or blank");
        }
        if (version == null || version.isBlank()) {
            throw new IllegalArgumentException("version must not be null or blank");
        }
        if (maxSeatsPerBooking <= 0 || maxSeatsPerBooking > 100) {
            throw new IllegalArgumentException(
                    "maxSeatsPerBooking must be between 1 and 100, got: " + maxSeatsPerBooking
            );
        }

        this.engineName = engineName;
        this.version = version;
        this.maxSeatsPerBooking = maxSeatsPerBooking;
    }

    public String getEngineName() {
        return engineName;
    }

    public String getVersion() {
        return version;
    }

    public int getMaxSeatsPerBooking() {
        return maxSeatsPerBooking;
    }
}