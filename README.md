# On-Campus Societies Management System - Java Swing GUI

## Project Overview
A complete university societies management system with support for Students, Society Heads, and Administrators. Built with Java Swing for the GUI and in-memory data storage.

## Files Created (14 total)

### Core Model Classes (7 files)
1. **User.java** - Abstract base class for all users
2. **Student.java** - Student user type with society/event management
3. **SocietyHead.java** - Society head with member/event approval capabilities
4. **Admin.java** - Administrator with system management capabilities
5. **Society.java** - Society entity with members and events
6. **Event.java** - Event entity with registration management
7. **MembershipRequest.java** - Membership request tracking

### Data Management (1 file)
8. **DataStore.java** - Singleton pattern for in-memory data storage with sample data initialization

### GUI Classes (6 files)
9. **LoginGUI.java** - Login screen with role selection
10. **RegisterGUI.java** - Student registration form
11. **StudentDashboardGUI.java** - Multi-tab dashboard for students
12. **SocietyHeadDashboardGUI.java** - Multi-tab dashboard for society heads
13. **AdminDashboardGUI.java** - Multi-tab dashboard for administrators
14. **Main.java** - Application entry point

## Features Implemented (All 20 FR)
- ✅ FR-01: Student registration
- ✅ FR-02: Login system for all user types
- ✅ FR-03: View all societies
- ✅ FR-04: Send join society request
- ✅ FR-05: Society head approve membership
- ✅ FR-06: Society head reject membership
- ✅ FR-07: Society head create event
- ✅ FR-08: Society head update event
- ✅ FR-09: Society head delete event
- ✅ FR-10: Students view all events
- ✅ FR-11: Students register for events
- ✅ FR-12: Students cancel event registration
- ✅ FR-13: Society head manage member list
- ✅ FR-14: Society head remove members
- ✅ FR-15: Admin create society
- ✅ FR-16: Admin delete society
- ✅ FR-17: Admin assign society head
- ✅ FR-18: All users update profile
- ✅ FR-19: Automatic notifications on events
- ✅ FR-20: Admin view reports

## Sample Data Pre-Loaded
- **Admin**: admin@university.edu / admin123
- **Society Head**: head@coding.com / head123 (assigned to Coding Club)
- **Students**: 
  - alice@university.edu / pass123
  - bob@university.edu / pass123
  - carol@university.edu / pass123
- **Societies**: Coding Club, Sports Society, Music Club
- **Events**: 2 events per society with various capacities

## Compilation Instructions

### Prerequisites
- Java Development Kit (JDK) 8 or later installed
- JAVA_HOME environment variable set

### Compile
```bash
# Navigate to the java directory
cd "c:\Users\Mohsin\Pictures\java"

# Compile all Java files
javac *.java
```

### Run
```bash
# Run the application
java Main
```

## Application Workflow

### For Students
1. Login with student credentials or register as new student
2. View all societies and send join requests
3. View and register for events
4. Manage memberships and event registrations
5. View pending requests and profile

### For Society Heads
1. Login with society head credentials
2. Approve/reject membership requests
3. Create, update, and delete events
4. Manage society members
5. View society details

### For Administrators
1. Login with admin credentials
2. Create and delete societies
3. Assign society heads to societies
4. View comprehensive system reports
5. Manage user profiles

## Architecture

### Design Pattern
- **MVC Pattern**: Model (User/Society/Event) + View (GUI) + Controller (DataStore/Business Logic)
- **Singleton Pattern**: DataStore for global data access
- **Inheritance**: User class hierarchy (Student, SocietyHead, Admin)

### Data Structure
- HashMap for fast lookups by ID
- ArrayList for ordered collections
- In-memory storage (no database required)

## Error Handling
- User-friendly JOptionPane dialogs for all errors
- Input validation on all forms
- Confirmation dialogs for delete operations
- Duplicate registration prevention
- Event capacity management

## Technical Details
- **Language**: Java
- **GUI Framework**: Swing
- **Data Storage**: In-memory (HashMap, ArrayList)
- **Build Tool**: javac (standard Java compiler)
- **Threading**: Event Dispatch Thread for GUI

## Future Enhancements
- Database integration (MySQL/PostgreSQL)
- Email notifications
- File-based persistence
- Advanced reporting with charts
- Event calendar view
- User role management system
