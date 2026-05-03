/**
 * Main.java - Entry point for the On-Campus Societies Management System
 * 
 * This application implements a complete GUI-based societies management system
 * for universities with support for Students, Society Heads, and Administrators.
 * 
 * Features:
 * - FR-01: Student registration
 * - FR-02: Login system for all user types
 * - FR-03: View all societies
 * - FR-04: Send join society request
 * - FR-05: Society head approve membership
 * - FR-06: Society head reject membership
 * - FR-07: Society head create event
 * - FR-08: Society head update event
 * - FR-09: Society head delete event
 * - FR-10: Students view all events
 * - FR-11: Students register for events
 * - FR-12: Students cancel event registration
 * - FR-13: Society head manage member list
 * - FR-14: Society head remove members
 * - FR-15: Admin create society
 * - FR-16: Admin delete society
 * - FR-17: Admin assign society head
 * - FR-18: All users update profile
 * - FR-19: Automatic notifications on events
 * - FR-20: Admin view reports
 */

public class Main {
    public static void main(String[] args) {
        // Initialize DataStore (loads sample data)
        DataStore.getInstance();
        
        // Launch the application with login screen
        javax.swing.SwingUtilities.invokeLater(() -> new LoginGUI());
    }
}
