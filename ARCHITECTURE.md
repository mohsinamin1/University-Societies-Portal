# Architecture and Class Overview

## System Architecture Diagram

```
┌─────────────────────────────────────────────────────────────────┐
│                      Main Application                           │
│                        main()                                   │
└────────────────┬────────────────────────────────────────────────┘
                 │
                 ▼
         ┌─────────────────┐
         │   LoginGUI      │
         │  Entry Point    │
         └────────┬────────┘
                  │
         ┌────────┴────────────────┐
         │                         │
         ▼                         ▼
    ┌─────────────┐      ┌──────────────────┐
    │ RegisterGUI │      │ DataStore        │
    │  Register   │      │ (Singleton)      │
    │  Students   │      │ - Users Map      │
    └─────────────┘      │ - Societies Map  │
                         │ - Events Map     │
         │               │ - Requests Map   │
         └───────────────┤ - Sample Data    │
                         └────────┬─────────┘
                                  │
                  ┌───────────────┼────────────────┐
                  │               │                │
                  ▼               ▼                ▼
        ┌──────────────────┐  ┌─────────────────┐  ┌──────────────────┐
        │ StudentDashboard │  │ SocietyHead     │  │ AdminDashboard   │
        │  Multiple Tabs   │  │ Dashboard       │  │ Multiple Tabs    │
        │  - Societies     │  │ Multiple Tabs   │  │ - Create Society │
        │  - Events        │  │ - Requests      │  │ - Manage Society │
        │  - My Societies  │  │ - Members       │  │ - Assign Head    │
        │  - My Events     │  │ - Events        │  │ - View Reports   │
        │  - My Requests   │  │ - Create Event  │  │ - Profile        │
        │  - Profile       │  │ - Profile       │  │ - Profile        │
        └──────────────────┘  └─────────────────┘  └──────────────────┘
```

## Class Hierarchy

### User Inheritance Tree
```
┌─────────────────┐
│  User (abstract)│
│  - userId       │
│  - name         │
│  - email        │
│  - password     │
│  + login()      │
│  + updateProfile│
└────────┬────────┘
         │
    ┌────┴────┬──────────┐
    │          │          │
    ▼          ▼          ▼
┌──────────┐┌────────────┐┌─────────┐
│ Student  ││SocietyHead ││ Admin   │
│          ││            ││         │
│ Methods: ││Methods:    ││Methods: │
│-viewSoc()│|-approveMem()│-createSoc()│
│-joinSoc()│|-rejectMem() │-deleteSoc() │
│-viewEvts()│|-createEvt()│-assignHead()│
│-registerE()│|-updateEvt()│-viewReports()│
│-cancelEvt()│|-deleteEvt()│             │
│-getMySoc()│|-manageMem()│             │
│-getMyEvts()│|-removeMem()│             │
└──────────┘└────────────┘└─────────────┘
```

## Core Model Classes

### 1. User.java (Abstract Base Class)
```
User
├─ Attributes
│  ├─ userId: String
│  ├─ name: String
│  ├─ email: String
│  └─ password: String
├─ Methods
│  ├─ login(email, password): boolean
│  └─ updateProfile(name, email): void
└─ Getters/Setters
   ├─ getUserId(), getName(), getEmail()
   ├─ setPassword(), setName(), setEmail()
```

### 2. Student.java (extends User)
```
Student
├─ Additional Attributes
│  ├─ studentId: String
│  ├─ programme: String
│  ├─ joinedSocieties: List<String>
│  ├─ registeredEvents: List<String>
│  └─ pendingRequests: List<String>
├─ Key Methods (FR-*)
│  ├─ viewSocieties() (FR-03)
│  ├─ joinSociety() (FR-04)
│  ├─ viewAllEvents() (FR-10)
│  ├─ registerEvent() (FR-11)
│  ├─ cancelEvent() (FR-12)
│  ├─ viewMySocieties()
│  └─ viewMyEvents()
└─ Getter/Setter Methods
```

### 3. SocietyHead.java (extends User)
```
SocietyHead
├─ Additional Attributes
│  └─ assignedSociety: String
├─ Key Methods (FR-*)
│  ├─ approveMember(requestId) (FR-05)
│  ├─ rejectMember(requestId) (FR-06)
│  ├─ createEvent(event) (FR-07)
│  ├─ updateEvent(eventId, event) (FR-08)
│  ├─ deleteEvent(eventId) (FR-09)
│  ├─ manageMembership(): List<Student> (FR-13)
│  ├─ removeMember(studentId) (FR-14)
│  └─ viewPendingRequests()
└─ Getter/Setter Methods
```

### 4. Admin.java (extends User)
```
Admin
├─ Additional Attributes
│  └─ adminLevel: int
├─ Key Methods (FR-*)
│  ├─ createSociety(name, description) (FR-15)
│  ├─ deleteSociety(societyId) (FR-16)
│  ├─ assignHead(societyId, headUserId) (FR-17)
│  ├─ viewReports(): Map (FR-20)
│  └─ notifyUsers(message, recipientIds) (FR-19)
└─ Getter/Setter Methods
```

### 5. Society.java
```
Society
├─ Attributes
│  ├─ societyId: String
│  ├─ name: String
│  ├─ description: String
│  ├─ headId: String
│  ├─ members: List<String> (studentIds)
│  └─ events: List<String> (eventIds)
├─ Methods
│  ├─ getMembers(): List<Student>
│  ├─ getEvents(): List<Event>
│  ├─ addMember(studentId): void
│  ├─ removeMember(studentId): void
│  ├─ addEvent(eventId): void
│  └─ removeEvent(eventId): void
└─ Getter/Setter Methods
```

### 6. Event.java
```
Event
├─ Attributes
│  ├─ eventId: String
│  ├─ title: String
│  ├─ date: String
│  ├─ venue: String
│  ├─ maxParticipants: int
│  ├─ currentParticipants: int
│  ├─ societyId: String
│  └─ registeredStudents: List<String>
├─ Key Methods (FR-*)
│  ├─ registerStudent(studentId): boolean (FR-11)
│  ├─ cancelRegistration(studentId): boolean (FR-12)
│  └─ isSeatAvailable(): boolean
└─ Getter/Setter Methods
```

### 7. MembershipRequest.java
```
MembershipRequest
├─ Attributes
│  ├─ requestId: String
│  ├─ studentId: String
│  ├─ societyId: String
│  ├─ status: String (PENDING/APPROVED/REJECTED)
│  └─ requestDate: String
├─ Key Methods (FR-*)
│  ├─ approve() (FR-05)
│  └─ reject() (FR-06)
└─ Getter Methods
```

## Data Management

### 8. DataStore.java (Singleton Pattern)
```
DataStore (Singleton)
├─ Static Instance
│  └─ instance: DataStore
├─ Data Collections (private)
│  ├─ users: Map<String, User>
│  ├─ societies: Map<String, Society>
│  ├─ events: Map<String, Event>
│  └─ membershipRequests: Map<String, MembershipRequest>
├─ Initialization
│  └─ initializeSampleData()
│     ├─ 1 Admin (admin@university.edu)
│     ├─ 3 Societies (Coding, Sports, Music)
│     ├─ 1 Society Head (head@coding.com)
│     ├─ 3 Sample Students
│     ├─ 6 Events (2 per society)
│     └─ Sample memberships & registrations
├─ Singleton Method
│  └─ getInstance(): DataStore
├─ User Operations
│  ├─ addUser(user): void
│  ├─ getUser(userId): User
│  ├─ getUserByEmail(email): User
│  ├─ getAllUsers(): List<User>
│  ├─ userExists(email): boolean
│  └─ updateUser(userId, user): void
├─ Society Operations
│  ├─ addSociety(society): void
│  ├─ getSociety(societyId): Society
│  ├─ getAllSocieties(): List<Society>
│  └─ deleteSociety(societyId): void
├─ Event Operations
│  ├─ addEvent(event): void
│  ├─ getEvent(eventId): Event
│  ├─ getAllEvents(): List<Event>
│  ├─ updateEvent(eventId, event): void
│  └─ deleteEvent(eventId): void
└─ MembershipRequest Operations
   ├─ addMembershipRequest(request): void
   ├─ getMembershipRequest(requestId): MembershipRequest
   ├─ getAllMembershipRequests(): List<MembershipRequest>
   └─ deleteMembershipRequest(requestId): void
```

## GUI Classes

### 9. LoginGUI.java
```
LoginGUI (JFrame)
├─ Components
│  ├─ emailField: JTextField
│  ├─ passwordField: JPasswordField
│  ├─ roleCombo: JComboBox<String>
│  ├─ loginButton: JButton
│  └─ registerButton: JButton
├─ Features (FR-*)
│  ├─ Email/Password validation
│  ├─ Role selection (Student/Head/Admin) (FR-02)
│  ├─ Route to appropriate dashboard
│  └─ Open registration window
└─ Error Handling
   ├─ Empty fields validation
   ├─ Invalid credentials
   └─ Role mismatch
```

### 10. RegisterGUI.java
```
RegisterGUI (JFrame)
├─ Components
│  ├─ nameField, emailField, passwordField
│  ├─ confirmPasswordField
│  ├─ studentIdField, programmeField
│  ├─ registerButton, cancelButton
├─ Features (FR-*)
│  └─ Complete student registration (FR-01)
└─ Validation
   ├─ Field requirement checks
   ├─ Password match & length
   ├─ Duplicate email prevention
   └─ Success confirmation
```

### 11. StudentDashboardGUI.java
```
StudentDashboardGUI (JFrame with JTabbedPane)
├─ Tabs (6 total)
│  ├─ "All Societies" (FR-03)
│  │  ├─ JTable with all societies
│  │  └─ "Join" button actions
│  ├─ "My Societies" 
│  │  └─ JTable with joined societies
│  ├─ "All Events" (FR-10)
│  │  ├─ JTable with all events
│  │  └─ Participant count display
│  ├─ "My Events" (FR-11, FR-12)
│  │  ├─ JTable with registered events
│  │  └─ "Cancel" button actions
│  ├─ "My Requests"
│  │  └─ JTable with pending requests
│  └─ "Profile" (FR-18)
│     ├─ User info fields
│     ├─ Password update
│     └─ Logout button
└─ Features
   ├─ View Societies (FR-03)
   ├─ Join Society (FR-04)
   ├─ View Events (FR-10)
   ├─ Register Events (FR-11)
   ├─ Cancel Events (FR-12)
   └─ Update Profile (FR-18)
```

### 12. SocietyHeadDashboardGUI.java
```
SocietyHeadDashboardGUI (JFrame with JTabbedPane)
├─ Tabs (6 total)
│  ├─ "Pending Requests" (FR-05, FR-06)
│  │  └─ Approve/Reject buttons
│  ├─ "Members" (FR-13, FR-14)
│  │  └─ Remove member button
│  ├─ "Events" (FR-07, FR-08, FR-09)
│  │  ├─ Event list table
│  │  └─ Update/Delete buttons
│  ├─ "Create Event" (FR-07)
│  │  ├─ Event form fields
│  │  └─ Create button
│  ├─ "Society Details"
│  │  └─ Read-only society info
│  └─ "Profile" (FR-18)
│     ├─ User info fields
│     └─ Logout button
└─ Features
   ├─ Approve Membership (FR-05)
   ├─ Reject Membership (FR-06)
   ├─ Create Events (FR-07)
   ├─ Update Events (FR-08)
   ├─ Delete Events (FR-09)
   ├─ Manage Members (FR-13)
   ├─ Remove Members (FR-14)
   └─ Update Profile (FR-18)
```

### 13. AdminDashboardGUI.java
```
AdminDashboardGUI (JFrame with JTabbedPane)
├─ Tabs (5 total)
│  ├─ "Create Society" (FR-15)
│  │  ├─ Name & description form
│  │  └─ Create button
│  ├─ "Manage Societies" (FR-16)
│  │  └─ Delete button
│  ├─ "Assign Head" (FR-17)
│  │  ├─ Society combo
│  │  ├─ Head combo
│  │  └─ Assign button
│  ├─ "Reports" (FR-20)
│  │  ├─ Member statistics
│  │  ├─ Event statistics
│  │  └─ User count reports
│  └─ "Profile" (FR-18)
│     ├─ User info fields
│     └─ Logout button
└─ Features
   ├─ Create Society (FR-15)
   ├─ Delete Society (FR-16)
   ├─ Assign Society Head (FR-17)
   ├─ View System Reports (FR-20)
   └─ Update Profile (FR-18)
```

### 14. Main.java
```
Main
└─ main(String[] args)
   ├─ Initialize DataStore (loads sample data)
   └─ Launch LoginGUI on Event Dispatch Thread
```

## Functional Requirements Mapping

| FR# | Requirement | Class | Method |
|-----|-------------|-------|--------|
| FR-01 | Student registration | RegisterGUI | handleRegistration() |
| FR-02 | Login system | LoginGUI, User | login(), handleLogin() |
| FR-03 | View societies | StudentDashboardGUI | createAllSocietiesPanel() |
| FR-04 | Send join request | Student | joinSociety() |
| FR-05 | Approve membership | SocietyHead | approveMember() |
| FR-06 | Reject membership | SocietyHead | rejectMember() |
| FR-07 | Create event | SocietyHead | createEvent() |
| FR-08 | Update event | SocietyHead | updateEvent() |
| FR-09 | Delete event | SocietyHead | deleteEvent() |
| FR-10 | View all events | Student | viewAllEvents() |
| FR-11 | Register for events | Student, Event | registerEvent(), registerStudent() |
| FR-12 | Cancel registration | Student, Event | cancelEvent(), cancelRegistration() |
| FR-13 | Manage members | SocietyHead | manageMembership() |
| FR-14 | Remove members | SocietyHead | removeMember() |
| FR-15 | Create society | Admin | createSociety() |
| FR-16 | Delete society | Admin | deleteSociety() |
| FR-17 | Assign head | Admin | assignHead() |
| FR-18 | Update profile | User, GUIs | updateProfile(), various GUI panels |
| FR-19 | Notifications | Admin | notifyUsers() |
| FR-20 | View reports | Admin | viewReports() |

## Design Patterns Used

1. **Singleton Pattern**: DataStore
2. **Inheritance Pattern**: User → Student, SocietyHead, Admin
3. **MVC Pattern**: Models (User/Society/Event), Views (GUIs), Controller (DataStore)
4. **Observer Pattern**: Event listeners on GUI buttons

## Data Flow Example: Student Registration → Join Society → Approval

```
1. RegisterGUI.handleRegistration()
   ↓
2. DataStore.addUser(new Student(...))
   ↓
3. LoginGUI receives credentials
   ↓
4. DataStore.getUserByEmail() + User.login()
   ↓
5. Opens StudentDashboardGUI
   ↓
6. Student clicks "Join" on society
   ↓
7. Student.joinSociety(societyId)
   ↓
8. DataStore.addMembershipRequest(new MembershipRequest(...))
   ↓
9. Message: "Request sent, awaiting approval"
   ↓
10. SocietyHead opens SocietyHeadDashboardGUI
    ↓
11. Sees pending request in "Pending Requests" tab
    ↓
12. SocietyHead.approveMember(requestId)
    ↓
13. Society.addMember(studentId)
    ↓
14. Student.addJoinedSociety(societyId)
    ↓
15. Request status → "APPROVED"
```

## Error Handling Strategy

All GUI classes implement try-catch blocks with user-friendly error dialogs:
- Validation errors → JOptionPane.showMessageDialog()
- Confirmation dialogs for destructive operations
- Status messages for successful operations
- Input validation before data modification

This architecture ensures:
✓ Clean separation of concerns
✓ Reusable components
✓ Easy to extend functionality
✓ All 20 requirements implemented
✓ Proper error handling
✓ User-friendly interface
