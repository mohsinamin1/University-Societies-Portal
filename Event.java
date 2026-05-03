import java.util.*;

/**
 * Event class representing a society event
 */
import java.io.Serializable;

public class Event implements Serializable {
    private static final long serialVersionUID = 1L;
    private String eventId;
    private String title;
    private String date;
    private String venue;
    private int maxParticipants;
    private int currentParticipants;
    private String societyId;
    private List<String> registeredStudents; // studentIds

    public Event(String eventId, String title, String date, String venue, 
                 int maxParticipants, String societyId) {
        this.eventId = eventId;
        this.title = title;
        this.date = date;
        this.venue = venue;
        this.maxParticipants = maxParticipants;
        this.currentParticipants = 0;
        this.societyId = societyId;
        this.registeredStudents = new ArrayList<>();
    }

    /**
     * Register a student for the event
     * FR-11: Student registers for event
     */
    public boolean registerStudent(String studentId) {
        if (registeredStudents.contains(studentId)) {
            return false; // Already registered
        }
        if (currentParticipants >= maxParticipants) {
            return false; // Event is full
        }
        registeredStudents.add(studentId);
        currentParticipants++;
        return true;
    }

    /**
     * Cancel student registration
     * FR-12: Student cancels event registration
     */
    public boolean cancelRegistration(String studentId) {
        if (registeredStudents.remove(studentId)) {
            currentParticipants--;
            return true;
        }
        return false;
    }

    /**
     * Check if seats are available
     */
    public boolean isSeatAvailable() {
        return currentParticipants < maxParticipants;
    }

    // Getters and setters
    public String getEventId() {
        return eventId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getVenue() {
        return venue;
    }

    public void setVenue(String venue) {
        this.venue = venue;
    }

    public int getMaxParticipants() {
        return maxParticipants;
    }

    public void setMaxParticipants(int maxParticipants) {
        this.maxParticipants = maxParticipants;
    }

    public int getCurrentParticipants() {
        return currentParticipants;
    }

    public String getSocietyId() {
        return societyId;
    }

    public List<String> getRegisteredStudents() {
        return new ArrayList<>(registeredStudents);
    }

    public String getEventInfo() {
        return String.format("%s - %s (%d/%d participants) at %s", 
                           title, date, currentParticipants, maxParticipants, venue);
    }
}
