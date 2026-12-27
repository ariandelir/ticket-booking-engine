package com.arian.booking;

/**
 * JVM entry point responsible for bootstrapping the ticket booking engine
 * and printing its initial runtime configuration.
 */
public class Application {

    public static void main(String[] args) {
        EngineConfig config = new EngineConfig("ticket-booking-engine", "0.1.0-SNAPSHOT", 6);

        System.out.println("=== Ticket Booking Engine Boot ===");
        System.out.println("Engine Name           : " + config.getEngineName());
        System.out.println("Engine Version        : " + config.getVersion());
        System.out.println("Max Seats Per Booking : " + config.getMaxSeatsPerBooking());
        System.out.println("Java Runtime          : " + Runtime.version());
    }
}