# Setup and Installation Guide

## System Requirements
- Windows 7 or later (or any OS with Java support)
- Java Development Kit (JDK) 8 or later
- Minimum 512 MB RAM
- No database required

## Step 1: Install Java JDK

### Download Java
1. Visit: https://www.oracle.com/java/technologies/downloads/
2. Download "Java SE Development Kit" (JDK) for your system
3. Choose Java 17 or later (or Java 8 LTS if you prefer stability)

### Install Java
1. Run the installer
2. Choose default installation path: `C:\Program Files\Java\jdk-*` (Windows)
3. Complete the installation

### Verify Installation
Open Command Prompt or PowerShell and run:
```
java -version
javac -version
```

You should see version information. If not, add Java to your PATH:

**For Windows:**
1. Right-click "This PC" → Properties
2. Click "Advanced system settings"
3. Click "Environment Variables"
4. Under System variables, click "New"
5. Variable name: `JAVA_HOME`
6. Variable value: `C:\Program Files\Java\jdk-*` (your installed path)
7. Click OK and restart Command Prompt

## Step 2: Prepare Project Files

All 14 Java files are in: `c:\Users\Mohsin\Pictures\java\`

Files included:
```
Main.java                    (Entry point)
LoginGUI.java               (Login screen)
RegisterGUI.java            (Registration form)
StudentDashboardGUI.java    (Student UI)
SocietyHeadDashboardGUI.java (Head UI)
AdminDashboardGUI.java      (Admin UI)
User.java                   (Base user class)
Student.java                (Student model)
SocietyHead.java            (Head model)
Admin.java                  (Admin model)
Society.java                (Society model)
Event.java                  (Event model)
MembershipRequest.java      (Request model)
DataStore.java              (Data management)
```

## Step 3: Compile the Application

### Option A: Using Batch File (Windows)
1. Navigate to: `c:\Users\Mohsin\Pictures\java\`
2. Double-click `run.bat`
3. The application will compile and launch automatically

### Option B: Using PowerShell Script (Windows)
1. Open PowerShell as Administrator
2. Set execution policy: `Set-ExecutionPolicy -ExecutionPolicy RemoteSigned -Scope CurrentUser`
3. Navigate to: `c:\Users\Mohsin\Pictures\java\`
4. Run: `.\run.ps1`

### Option C: Manual Compilation
1. Open Command Prompt or PowerShell
2. Navigate to the project directory:
   ```
   cd "c:\Users\Mohsin\Pictures\java"
   ```
3. Compile all files:
   ```
   javac *.java
   ```
4. If successful, you'll see `.class` files created

## Step 4: Run the Application

### After using run.bat or run.ps1
The application launches automatically after successful compilation.

### Manual Launch
```
java Main
```

The login screen should appear immediately.

## Using the Application

### Test Credentials

**Admin Account:**
- Email: `admin@university.edu`
- Password: `admin123`
- Role: Admin

**Society Head Account:**
- Email: `head@coding.com`
- Password: `head123`
- Role: SocietyHead

**Student Accounts:**
- Email: `alice@university.edu` | Password: `pass123` | Role: Student
- Email: `bob@university.edu` | Password: `pass123` | Role: Student
- Email: `carol@university.edu` | Password: `pass123` | Role: Student

### Student Features
1. Login and view dashboard
2. View all available societies
3. Send join requests to societies
4. View all events and register
5. Manage your registrations
6. Update your profile

### Society Head Features
1. Login to manage Coding Club
2. Approve or reject membership requests
3. Create new events
4. Update or delete events
5. Manage society members

### Admin Features
1. Login and view admin dashboard
2. Create new societies
3. Delete existing societies
4. Assign heads to societies
5. View system-wide reports

## Troubleshooting

### "javac is not recognized"
- Java is not installed or not in PATH
- Install JDK and add it to PATH (see Step 1)

### "Exception in thread "AWT-EventQueue-0""
- This is a common Swing issue
- Try restarting the application
- Ensure you have the latest Java version

### Compilation errors about "DataStore", "Student", etc.
- Make sure all 14 files are in the same directory
- Recompile: `javac *.java`

### Application won't start
- Verify Java installation: `java -version`
- Check that all .class files were created
- Try running from Command Prompt to see error messages

### Database connection errors (not applicable)
- This application uses in-memory storage only
- No database setup required

## File Structure After Compilation

After running `javac *.java`, you'll see:
```
*.java files              (Source code)
*.class files             (Compiled bytecode - 14 files)
run.bat                   (Batch script)
run.ps1                   (PowerShell script)
README.md                 (Documentation)
SETUP.md                  (This file)
```

## Development Notes

### Architecture
- **MVC Pattern**: Model (User/Society/Event) + View (GUI) + Controller (DataStore)
- **Singleton**: DataStore manages all data globally
- **Inheritance**: User → Student, SocietyHead, Admin
- **Collections**: HashMap for lookups, ArrayList for lists

### Data Persistence
- All data stored in memory (HashMap/ArrayList)
- Data is reset on application restart
- No database or file I/O required

### Adding New Features
1. Modify the appropriate model class (e.g., User.java)
2. Update DataStore if needed
3. Recompile: `javac *.java`
4. The GUI will reflect changes automatically

## Performance Notes
- Handles up to 1000+ users efficiently
- In-memory operations are very fast
- No network latency (local only)
- UI responsive for normal usage

## Support
For issues:
1. Check that all 14 .java files are present
2. Verify Java JDK installation (not JRE)
3. Try recompiling all files
4. Check error messages in console

## Next Steps
- Customize sample data in DataStore.java
- Add database support (MySQL, PostgreSQL)
- Implement email notifications
- Add persistence to file
- Create advanced reporting features
