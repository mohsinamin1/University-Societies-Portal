import java.util.*;

/**
 * Society class representing a student society
 */
import java.io.Serializable;

public class Society implements Serializable {
    private static final long serialVersionUID = 1L;
    private String societyId;
    private String name;
    private String description;
    private String headId;
    private List<String> members; // studentIds
    private List<String> events; // eventIds

    public Society(String societyId, String name, String description, String headId) {
        this.societyId = societyId;
        this.name = name;
        this.description = description;
        this.headId = headId;
        this.members = new ArrayList<>();
        this.events = new ArrayList<>();
    }

    /**
     * Get all members of the society
     */
    public List<Student> getMembers() {
        List<Student> memberList = new ArrayList<>();
        for (String studentId : members) {
            User user = DataStore.getInstance().getUser(studentId);
            if (user instanceof Student) {
                memberList.add((Student) user);
            }
        }
        return memberList;
    }

    /**
     * Get all events of the society
     */
    public List<Event> getEvents() {
        List<Event> eventList = new ArrayList<>();
        for (String eventId : events) {
            Event event = DataStore.getInstance().getEvent(eventId);
            if (event != null) {
                eventList.add(event);
            }
        }
        return eventList;
    }

    /**
     * Add member to the society
     */
    public void addMember(String studentId) {
        if (!members.contains(studentId)) {
            members.add(studentId);
        }
    }

    /**
     * Remove member from the society
     */
    public void removeMember(String studentId) {
        members.remove(studentId);
    }

    /**
     * Add event to the society
     */
    public void addEvent(String eventId) {
        if (!events.contains(eventId)) {
            events.add(eventId);
        }
    }

    /**
     * Remove event from the society
     */
    public void removeEvent(String eventId) {
        events.remove(eventId);
    }

    // Getters and setters
    public String getSocietyId() {
        return societyId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getHeadId() {
        return headId;
    }

    public void setHeadId(String headId) {
        this.headId = headId;
    }

    public List<String> getMemberIds() {
        return new ArrayList<>(members);
    }

    public List<String> getEventIds() {
        return new ArrayList<>(events);
    }

    public int getMemberCount() {
        return members.size();
    }

    @Override
    public String toString() {
        return name;
    }
}
