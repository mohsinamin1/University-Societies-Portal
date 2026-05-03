import java.util.*;

/**
 * SocietyHead class extending User
 * Manages society-specific operations
 */
public class SocietyHead extends User {
    private String assignedSociety; // societyId they manage

    public SocietyHead(String userId, String name, String email, String password, String assignedSociety) {
        super(userId, name, email, password);
        this.assignedSociety = assignedSociety;
    }

    /**
     * FR-05: Approve membership request
     */
    public void approveMember(String requestId) {
        MembershipRequest request = DataStore.getInstance().getMembershipRequest(requestId);
        if (request == null) {
            throw new IllegalArgumentException("Request not found");
        }
        if (!request.getSocietyId().equals(this.assignedSociety)) {
            throw new IllegalArgumentException("Not authorized to approve this request");
        }

        request.approve();
        Society society = DataStore.getInstance().getSociety(this.assignedSociety);
        Student student = (Student) DataStore.getInstance().getUser(request.getStudentId());
        
        if (society != null && student != null) {
            society.addMember(request.getStudentId());
            student.addJoinedSociety(this.assignedSociety);
            student.removePendingRequest(requestId);
            DataStore.getInstance().persist();
        }
    }

    /**
     * FR-06: Reject membership request
     */
    public void rejectMember(String requestId) {
        MembershipRequest request = DataStore.getInstance().getMembershipRequest(requestId);
        if (request == null) {
            throw new IllegalArgumentException("Request not found");
        }
        if (!request.getSocietyId().equals(this.assignedSociety)) {
            throw new IllegalArgumentException("Not authorized to reject this request");
        }

        request.reject();
        Student student = (Student) DataStore.getInstance().getUser(request.getStudentId());
        if (student != null) {
            student.removePendingRequest(requestId);
            DataStore.getInstance().persist();
        }
    }

    /**
     * FR-07: Create event
     */
    public void createEvent(Event event) {
        if (!event.getSocietyId().equals(this.assignedSociety)) {
            throw new IllegalArgumentException("Can only create events for your society");
        }
        DataStore.getInstance().addEvent(event);
    }

    /**
     * FR-08: Update event
     */
    public void updateEvent(String eventId, Event updatedEvent) {
        Event event = DataStore.getInstance().getEvent(eventId);
        if (event == null) {
            throw new IllegalArgumentException("Event not found");
        }
        if (!event.getSocietyId().equals(this.assignedSociety)) {
            throw new IllegalArgumentException("Not authorized to update this event");
        }
        event.setTitle(updatedEvent.getTitle());
        event.setDate(updatedEvent.getDate());
        event.setVenue(updatedEvent.getVenue());
        event.setMaxParticipants(updatedEvent.getMaxParticipants());
        DataStore.getInstance().updateEvent(eventId, event);
    }

    /**
     * FR-09: Delete event
     */
    public void deleteEvent(String eventId) {
        Event event = DataStore.getInstance().getEvent(eventId);
        if (event == null) {
            throw new IllegalArgumentException("Event not found");
        }
        if (!event.getSocietyId().equals(this.assignedSociety)) {
            throw new IllegalArgumentException("Not authorized to delete this event");
        }
        DataStore.getInstance().deleteEvent(eventId);
    }

    /**
     * FR-13: Manage membership - view members of the society
     */
    public List<Student> manageMembership() {
        Society society = DataStore.getInstance().getSociety(this.assignedSociety);
        if (society == null) {
            return new ArrayList<>();
        }
        return society.getMembers();
    }

    /**
     * FR-14: Remove member from society
     */
    public void removeMember(String studentId) {
        Society society = DataStore.getInstance().getSociety(this.assignedSociety);
        if (society == null) {
            throw new IllegalArgumentException("Society not found");
        }
        society.removeMember(studentId);
        
        Student student = (Student) DataStore.getInstance().getUser(studentId);
        if (student != null) {
            student.removeJoinedSociety(this.assignedSociety);
            DataStore.getInstance().persist();
        }
    }

    /**
     * FR-05: View pending membership requests
     */
    public List<MembershipRequest> viewPendingRequests() {
        List<MembershipRequest> pending = new ArrayList<>();
        for (MembershipRequest request : DataStore.getInstance().getAllMembershipRequests()) {
            if (request.getSocietyId().equals(this.assignedSociety) && 
                request.getStatus().equals("PENDING")) {
                pending.add(request);
            }
        }
        return pending;
    }

    public String getAssignedSociety() {
        return assignedSociety;
    }

    public void setAssignedSociety(String societyId) {
        this.assignedSociety = societyId;
    }

    public Society getSocietyDetails() {
        return DataStore.getInstance().getSociety(this.assignedSociety);
    }
}
