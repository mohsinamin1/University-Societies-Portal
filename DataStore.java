import java.util.*;

/**
 * DataStore Singleton class
 * Manages all data in the system (users, societies, events, requests)
 */
import java.io.*;

public class DataStore implements Serializable {
    private static final long serialVersionUID = 1L;
    private static DataStore instance;
    private static final String DATA_FILE = "datastore.ser";
    private Map<String, User> users; // userId -> User
    private Map<String, Society> societies; // societyId -> Society
    private Map<String, Event> events; // eventId -> Event
    private Map<String, MembershipRequest> membershipRequests; // requestId -> MembershipRequest

    private DataStore() {
        this.users = new HashMap<>();
        this.societies = new HashMap<>();
        this.events = new HashMap<>();
        this.membershipRequests = new HashMap<>();
        initializeSampleData();
    }

    public static synchronized DataStore getInstance() {
        if (instance == null) {
            // Try to load from disk first
            DataStore loaded = loadFromFile();
            if (loaded != null) {
                instance = loaded;
            } else {
                instance = new DataStore();
            }
        }
        return instance;
    }

    private static DataStore loadFromFile() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(DATA_FILE))) {
            Object obj = ois.readObject();
            if (obj instanceof DataStore ds) {
                return ds;
            }
        } catch (Exception ignored) {
            // No saved data or failed to read — fall back to fresh data
        }
        return null;
    }

    private void saveToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(DATA_FILE))) {
            oos.writeObject(this);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Public helper for other classes to trigger a save after in-memory object mutations
    public void persist() {
        saveToFile();
    }

    /**
     * Initialize sample data for testing
     */
    private void initializeSampleData() {
        // Create Admin
        String adminId = UUID.randomUUID().toString();
        Admin admin = new Admin(adminId, "System Admin", "admin@university.edu", "admin123", 1);
        users.put(adminId, admin);

        // Create Societies
        String society1Id = UUID.randomUUID().toString();
        Society codingClub = new Society(society1Id, "Coding Club", "Learn programming and develop software projects", null);
        societies.put(society1Id, codingClub);

        String society2Id = UUID.randomUUID().toString();
        Society sportsClub = new Society(society2Id, "Sports Society", "Promote physical activity and sports", null);
        societies.put(society2Id, sportsClub);

        String society3Id = UUID.randomUUID().toString();
        Society musicClub = new Society(society3Id, "Music Club", "Explore music, singing, and instruments", null);
        societies.put(society3Id, musicClub);

        // Create Society Head for Coding Club
        String headId = UUID.randomUUID().toString();
        SocietyHead head = new SocietyHead(headId, "John Head", "head@coding.com", "head123", society1Id);
        users.put(headId, head);
        codingClub.setHeadId(headId);

        // Create Sample Students
        String student1Id = UUID.randomUUID().toString();
        Student student1 = new Student(student1Id, "STU001", "Alice Smith", "alice@university.edu", "pass123", "Computer Science");
        users.put(student1Id, student1);

        String student2Id = UUID.randomUUID().toString();
        Student student2 = new Student(student2Id, "STU002", "Bob Johnson", "bob@university.edu", "pass123", "Engineering");
        users.put(student2Id, student2);

        String student3Id = UUID.randomUUID().toString();
        Student student3 = new Student(student3Id, "STU003", "Carol White", "carol@university.edu", "pass123", "Business");
        users.put(student3Id, student3);

        // Add students to societies
        codingClub.addMember(student1Id);
        sportsClub.addMember(student2Id);
        musicClub.addMember(student3Id);
        
        student1.addJoinedSociety(society1Id);
        student2.addJoinedSociety(society2Id);
        student3.addJoinedSociety(society3Id);

        // Create Events for Coding Club
        String event1Id = UUID.randomUUID().toString();
        Event event1 = new Event(event1Id, "Web Development Workshop", "2026-05-15", "Room 301", 30, society1Id);
        events.put(event1Id, event1);
        codingClub.addEvent(event1Id);
        // register student directly on event and student's list to avoid calling DataStore.getInstance() during initialization
        event1.registerStudent(student1Id);
        student1.addRegisteredEvent(event1Id);

        String event2Id = UUID.randomUUID().toString();
        Event event2 = new Event(event2Id, "Hackathon 2026", "2026-06-20", "Main Hall", 100, society1Id);
        events.put(event2Id, event2);
        codingClub.addEvent(event2Id);

        // Create Events for Sports Society
        String event3Id = UUID.randomUUID().toString();
        Event event3 = new Event(event3Id, "Football Tournament", "2026-05-25", "Sports Ground", 50, society2Id);
        events.put(event3Id, event3);
        sportsClub.addEvent(event3Id);
        event3.registerStudent(student2Id);
        student2.addRegisteredEvent(event3Id);

        String event4Id = UUID.randomUUID().toString();
        Event event4 = new Event(event4Id, "Tennis Match", "2026-06-10", "Tennis Court", 20, society2Id);
        events.put(event4Id, event4);
        sportsClub.addEvent(event4Id);

        // Create Events for Music Club
        String event5Id = UUID.randomUUID().toString();
        Event event5 = new Event(event5Id, "Singing Competition", "2026-05-30", "Auditorium", 40, society3Id);
        events.put(event5Id, event5);
        musicClub.addEvent(event5Id);
        event5.registerStudent(student3Id);
        student3.addRegisteredEvent(event5Id);

        String event6Id = UUID.randomUUID().toString();
        Event event6 = new Event(event6Id, "Guitar Masterclass", "2026-06-05", "Music Room", 25, society3Id);
        events.put(event6Id, event6);
        musicClub.addEvent(event6Id);
    }

    // User operations
    public void addUser(User user) {
        users.put(user.getUserId(), user);
        saveToFile();
    }

    public User getUser(String userId) {
        return users.get(userId);
    }

    public User getUserByEmail(String email) {
        for (User user : users.values()) {
            if (user.getEmail().equals(email)) {
                return user;
            }
        }
        return null;
    }

    public List<User> getAllUsers() {
        return new ArrayList<>(users.values());
    }

    public boolean userExists(String email) {
        return getUserByEmail(email) != null;
    }

    public void updateUser(String userId, User user) {
        if (users.containsKey(userId)) {
            users.put(userId, user);
            saveToFile();
        }
    }

    // Society operations
    public void addSociety(Society society) {
        societies.put(society.getSocietyId(), society);
        saveToFile();
    }

    public Society getSociety(String societyId) {
        return societies.get(societyId);
    }

    public List<Society> getAllSocieties() {
        return new ArrayList<>(societies.values());
    }

    public void deleteSociety(String societyId) {
        societies.remove(societyId);
        // Also remove associated events
        List<String> eventIdsToRemove = new ArrayList<>();
        for (Event event : events.values()) {
            if (event.getSocietyId().equals(societyId)) {
                eventIdsToRemove.add(event.getEventId());
            }
        }
        for (String eventId : eventIdsToRemove) {
            events.remove(eventId);
        }
        saveToFile();
    }

    // Event operations
    public void addEvent(Event event) {
        events.put(event.getEventId(), event);
        Society society = getSociety(event.getSocietyId());
        if (society != null) {
            society.addEvent(event.getEventId());
        }
        saveToFile();
    }

    public Event getEvent(String eventId) {
        return events.get(eventId);
    }

    public List<Event> getAllEvents() {
        return new ArrayList<>(events.values());
    }

    public void updateEvent(String eventId, Event updatedEvent) {
        if (events.containsKey(eventId)) {
            events.put(eventId, updatedEvent);
            saveToFile();
        }
    }

    public void deleteEvent(String eventId) {
        Event event = events.get(eventId);
        if (event != null) {
            Society society = getSociety(event.getSocietyId());
            if (society != null) {
                society.removeEvent(eventId);
            }
            events.remove(eventId);
            saveToFile();
        }
    }

    // MembershipRequest operations
    public void addMembershipRequest(MembershipRequest request) {
        membershipRequests.put(request.getRequestId(), request);
        saveToFile();
    }

    public MembershipRequest getMembershipRequest(String requestId) {
        return membershipRequests.get(requestId);
    }

    public List<MembershipRequest> getAllMembershipRequests() {
        return new ArrayList<>(membershipRequests.values());
    }

    public void deleteMembershipRequest(String requestId) {
        membershipRequests.remove(requestId);
        saveToFile();
    }
}
