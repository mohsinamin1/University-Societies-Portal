import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * MembershipRequest class for handling society membership requests
 */
import java.io.Serializable;

public class MembershipRequest implements Serializable {
    private static final long serialVersionUID = 1L;
    private String requestId;
    private String studentId;
    private String societyId;
    private String status; // PENDING, APPROVED, REJECTED
    private String requestDate;

    public MembershipRequest(String requestId, String studentId, String societyId) {
        this.requestId = requestId;
        this.studentId = studentId;
        this.societyId = societyId;
        this.status = "PENDING";
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        this.requestDate = LocalDateTime.now().format(formatter);
    }

    /**
     * Approve the membership request
     * FR-05: Society head approve membership
     */
    public void approve() {
        this.status = "APPROVED";
    }

    /**
     * Reject the membership request
     * FR-06: Society head reject membership
     */
    public void reject() {
        this.status = "REJECTED";
    }

    // Getters
    public String getRequestId() {
        return requestId;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getSocietyId() {
        return societyId;
    }

    public String getStatus() {
        return status;
    }

    public String getRequestDate() {
        return requestDate;
    }

    @Override
    public String toString() {
        return String.format("Request #%s - Student: %s, Society: %s, Status: %s, Date: %s",
                           requestId.substring(0, 8), studentId.substring(0, 8), 
                           societyId.substring(0, 8), status, requestDate);
    }
}
