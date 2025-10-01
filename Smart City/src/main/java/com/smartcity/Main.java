package com.smartcity;

/**
 * Main entry point for Smart City IoT Command Center
 * Now launches the interactive version
 */
public class Main {
    public static void main(String[] args) {
        // Launch interactive command center instead of static demo
        new InteractiveCommandCenter().start();
    }
}