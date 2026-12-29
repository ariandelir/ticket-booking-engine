package com.arian.booking;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class EngineConfigTest {

    @Test
    @DisplayName("Should create EngineConfig when all arguments are valid")
    void shouldCreateValidEngineConfig() {
        // Arrange
        String engineName = "ticket-booking-engine";
        String version = "0.1.0-SNAPSHOT";
        int maxSeatsPerBooking = 6;

        // Act
        EngineConfig engineConfig = new EngineConfig(engineName, version, maxSeatsPerBooking);

        // Assert
        assertThat(engineConfig.getEngineName()).isEqualTo("ticket-booking-engine");
        assertThat(engineConfig.getVersion()).isEqualTo("0.1.0-SNAPSHOT");
        assertThat(engineConfig.getMaxSeatsPerBooking()).isEqualTo(6);
    }

    @Test
    @DisplayName("Should accept minimum boundary maxSeatsPerBooking of 1")
    void shouldAcceptMinimumBoundaryMaxSeats() {
        // Arrange
        String engineName = "ticket-booking-engine";
        String version = "0.1.0-SNAPSHOT";
        int maxSeatsPerBooking = 1;

        // Act
        EngineConfig engineConfig = new EngineConfig(engineName, version, maxSeatsPerBooking);

        // Assert
        assertThat(engineConfig.getEngineName()).isEqualTo("ticket-booking-engine");
        assertThat(engineConfig.getVersion()).isEqualTo("0.1.0-SNAPSHOT");
        assertThat(engineConfig.getMaxSeatsPerBooking()).isEqualTo(1);
    }

    @Test
    @DisplayName("Should accept maximum boundary maxSeatsPerBooking of 100")
    void shouldAcceptMaximumBoundaryMaxSeats() {
        // Arrange
        String engineName = "ticket-booking-engine";
        String version = "0.1.0-SNAPSHOT";
        int maxSeatsPerBooking = 100;

        // Act
        EngineConfig engineConfig = new EngineConfig(engineName, version, maxSeatsPerBooking);

        // Assert
        assertThat(engineConfig.getEngineName()).isEqualTo("ticket-booking-engine");
        assertThat(engineConfig.getVersion()).isEqualTo("0.1.0-SNAPSHOT");
        assertThat(engineConfig.getMaxSeatsPerBooking()).isEqualTo(100);
    }

    @Test
    @DisplayName("Should reject null engineName with IllegalArgumentException")
    void shouldRejectNullEngineName() {
        // Arrange & Act & Assert
        assertThatThrownBy(() -> new EngineConfig(null, "0.1.0-SNAPSHOT", 6))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("engineName");
    }

    @Test
    @DisplayName("Should reject blank engineName containing only whitespace")
    void shouldRejectBlankEngineName() {
        // Arrange & Act & Assert
        assertThatThrownBy(() -> new EngineConfig("   ", "0.1.0-SNAPSHOT", 6))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("engineName");
    }

    @Test
    @DisplayName("Should reject null version with IllegalArgumentException")
    void shouldRejectNullVersion() {
        // Arrange & Act & Assert
        assertThatThrownBy(() -> new EngineConfig("ticket-booking-engine", null, 6))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("version");
    }

    @Test
    @DisplayName("Should reject empty or blank version")
    void shouldRejectBlankVersion() {
        // Arrange & Act & Assert
        assertThatThrownBy(() -> new EngineConfig("ticket-booking-engine", "   ", 6))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("version");
    }

    @Test
    @DisplayName("Should reject zero maxSeatsPerBooking")
    void shouldRejectZeroMaxSeats() {
        // Arrange
        int invalidMaxSeats = 0;

        // Act & Assert
        assertThatThrownBy(() -> new EngineConfig("ticket-booking-engine", "0.1.0-SNAPSHOT", invalidMaxSeats))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("maxSeatsPerBooking")
                .hasMessageContaining("0");
    }

    @Test
    @DisplayName("Should reject negative maxSeatsPerBooking")
    void shouldRejectNegativeMaxSeats() {
        // Arrange
        int invalidMaxSeats = -5;

        // Act & Assert
        assertThatThrownBy(() -> new EngineConfig("ticket-booking-engine", "0.1.0-SNAPSHOT", invalidMaxSeats))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("maxSeatsPerBooking")
                .hasMessageContaining("-5");
    }

    @Test
    @DisplayName("Should reject maxSeatsPerBooking greater than 100")
    void shouldRejectMaxSeatsAboveHundred() {
        // Arrange
        int invalidMaxSeats = 101;

        // Act & Assert
        assertThatThrownBy(() -> new EngineConfig("ticket-booking-engine", "0.1.0-SNAPSHOT", invalidMaxSeats))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("maxSeatsPerBooking")
                .hasMessageContaining("101");
    }
}