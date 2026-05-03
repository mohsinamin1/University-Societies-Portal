import java.util.*;

/**
 * Student class extending User
 * Implements student-specific functionality
 */
public class Student extends User {
    private String studentId;
    private String programme;
    private List<String> joinedSocieties;
    private List<String> registeredEvents;
    private List<String> pendingRequests; // List of requestIds

    public Student(String userId, String studentId, String name, String email, String password, String programme) {
        super(userId, name, email, password);
        this.studentId = studentId;
        this.programme = programme;
        this.joinedSocieties = new ArrayList<>();
        this.registeredEvents = new ArrayList<>();
        this.pendingRequests = new ArrayList<>();
    }

    /**
     * FR-03: View all societies
     */
    public List<Society> viewSocieties() {
        return new ArrayList<>(DataStore.getInstance().getAllSocieties());
    }

    /**
     * FR-04: Send join society request
     */
    public void joinSociety(String societyId) {
        if (joinedSocieties.contains(societyId)) {
            throw new IllegalArgumentException("Already a member of this society");
        }
        for (String requestId : pendingRequests) {
            MembershipRequest existingRequest = DataStore.getInstance().getMembershipRequest(requestId);
            if (existingRequest != null && existingRequest.getSocietyId().equals(societyId)
                    && "PENDING".equals(existingRequest.getStatus())) {
                throw new IllegalArgumentException("A join request for this society is already pending");
            }
        }
        MembershipRequest request = new MembershipRequest(UUID.randomUUID().toString(),
                this.userId, societyId);
        DataStore.getInstance().addMembershipRequest(request);
        this.pendingRequests.add(request.getRequestId());
    }

    /**
     * FR-11: Register for an event
     */
    public void registerEvent(String eventId) {
        Event event = DataStore.getInstance().getEvent(eventId);
        if (event == null) {
            throw new IllegalArgumentException("Event not found");
        }
        if (registeredEvents.contains(eventId)) {
            throw new IllegalArgumentException("Already registered for this event");
        }
        if (!event.registerStudent(this.userId)) {
            throw new IllegalArgumentException("Event is full");
        }
        this.registeredEvents.add(eventId);
        DataStore.getInstance().persist();
    }

    /**
     * FR-12: Cancel event registration
     */
    public void cancelEvent(String eventId) {
        Event event = DataStore.getInstance().getEvent(eventId);
        if (event == null) {
            throw new IllegalArgumentException("Event not found");
        }
        if (!registeredEvents.contains(eventId)) {
            throw new IllegalArgumentException("Not registered for this event");
        }
        event.cancelRegistration(this.userId);
        this.registeredEvents.remove(eventId);
        DataStore.getInstance().persist();
    }

    /**
     * FR-10: View all events
     */
    public List<Event> viewAllEvents() {
        return new ArrayList<>(DataStore.getInstance().getAllEvents());
    }

    /**
     * View only my joined societies
     */
    public List<Society> viewMySocieties() {
        List<Society> mySocieties = new ArrayList<>();
        for (String societyId : joinedSocieties) {
            Society society = DataStore.getInstance().getSociety(societyId);
            if (society != null) {
                mySocieties.add(society);
            }
        }
        return mySocieties;
    }

    /**
     * View only my registered events
     */
    public List<Event> viewMyEvents() {
        List<Event> myEvents = new ArrayList<>();
        for (String eventId : registeredEvents) {
            Event event = DataStore.getInstance().getEvent(eventId);
            if (event != null) {
                myEvents.add(event);
            }
        }
        return myEvents;
    }

    public List<String> getPendingRequests() {
        return new ArrayList<>(pendingRequests);
    }

    public void removePendingRequest(String requestId) {
        pendingRequests.remove(requestId);
    }

    public void addJoinedSociety(String societyId) {
        if (!joinedSocieties.contains(societyId)) {
            joinedSocieties.add(societyId);
        }
    }

    public void removeJoinedSociety(String societyId) {
        joinedSocieties.remove(societyId);
    }

    public List<String> getJoinedSocieties() {
        return new ArrayList<>(joinedSocieties);
    }

    public boolean hasPendingRequestForSociety(String societyId) {
        for (String requestId : pendingRequests) {
            MembershipRequest request = DataStore.getInstance().getMembershipRequest(requestId);
            if (request != null && request.getSocietyId().equals(societyId)
                    && "PENDING".equals(request.getStatus())) {
                return true;
            }
        }
        return false;
    }

    // Getters
    public String getStudentId() {
        return studentId;
    }

    public String getProgramme() {
        return programme;
    }

    public List<String> getRegisteredEvents() {
        return new ArrayList<>(registeredEvents);
    }

    /**
     * Helper to add a registered event without going through DataStore (used during initialization)
     */
    public void addRegisteredEvent(String eventId) {
        if (!registeredEvents.contains(eventId)) {
            registeredEvents.add(eventId);
        }
    }
}
