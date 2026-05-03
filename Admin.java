import java.util.*;

/**
 * Admin class extending User
 * Manages system-wide operations
 */
import java.io.Serializable;

public class Admin extends User implements Serializable {
    private static final long serialVersionUID = 1L;
    private int adminLevel;

    public Admin(String userId, String name, String email, String password, int adminLevel) {
        super(userId, name, email, password);
        this.adminLevel = adminLevel;
    }

    /**
     * FR-15: Create new society
     */
    public void createSociety(String name, String description) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Society name cannot be empty");
        }
        String societyId = UUID.randomUUID().toString();
        Society society = new Society(societyId, name, description, null);
        DataStore.getInstance().addSociety(society);
    }

    /**
     * FR-16: Delete society
     */
    public void deleteSociety(String societyId) {
        Society society = DataStore.getInstance().getSociety(societyId);
        if (society == null) {
            throw new IllegalArgumentException("Society not found");
        }
        DataStore.getInstance().deleteSociety(societyId);
    }

    /**
     * FR-17: Assign society head to a society
     */
    public void assignHead(String societyId, String headUserId) {
        Society society = DataStore.getInstance().getSociety(societyId);
        if (society == null) {
            throw new IllegalArgumentException("Society not found");
        }
        
        User user = DataStore.getInstance().getUser(headUserId);
        if (user == null) {
            throw new IllegalArgumentException("User not found");
        }

        // If the selected user is already a SocietyHead, assign directly
        if (user instanceof SocietyHead) {
            SocietyHead head = (SocietyHead) user;
            head.setAssignedSociety(societyId);
            society.setHeadId(headUserId);
            return;
        }

        // If the selected user is a Student, promote them to SocietyHead
        if (user instanceof Student) {
            Student student = (Student) user;
            SocietyHead newHead = new SocietyHead(student.getUserId(), student.getName(), student.getEmail(), student.getPassword(), societyId);
            // Replace user in datastore
            DataStore.getInstance().updateUser(newHead.getUserId(), newHead);
            society.setHeadId(newHead.getUserId());
            return;
        }

        throw new IllegalArgumentException("User is not eligible to be a Society Head");
    }

    /**
     * FR-20: View reports
     */
    public Map<String, Object> viewReports() {
        Map<String, Object> reports = new HashMap<>();
        
        List<Society> societies = DataStore.getInstance().getAllSocieties();
        reports.put("totalSocieties", societies.size());
        
        Map<String, Integer> memberCounts = new HashMap<>();
        for (Society society : societies) {
            memberCounts.put(society.getName(), society.getMembers().size());
        }
        reports.put("memberCounts", memberCounts);
        
        List<Event> events = DataStore.getInstance().getAllEvents();
        reports.put("totalEvents", events.size());
        
        Map<String, Integer> eventParticipation = new HashMap<>();
        for (Event event : events) {
            eventParticipation.put(event.getTitle(), event.getCurrentParticipants());
        }
        reports.put("eventParticipation", eventParticipation);
        
        List<User> allUsers = DataStore.getInstance().getAllUsers();
        int studentCount = 0;
        int headCount = 0;
        for (User u : allUsers) {
            if (u instanceof Student) studentCount++;
            else if (u instanceof SocietyHead) headCount++;
        }
        reports.put("studentCount", studentCount);
        reports.put("societyHeadCount", headCount);
        
        return reports;
    }

    /**
     * FR-19: Send notifications to users
     */
    public void notifyUsers(String message, List<String> recipientIds) {
        // In a real system, this would store notifications in a database or send emails
        // For now, we'll just create a simple notification storage
        for (String userId : recipientIds) {
            User user = DataStore.getInstance().getUser(userId);
            if (user != null) {
                // Notification would be logged/stored
            }
        }
    }

    public int getAdminLevel() {
        return adminLevel;
    }

    public void setAdminLevel(int adminLevel) {
        this.adminLevel = adminLevel;
    }
}
