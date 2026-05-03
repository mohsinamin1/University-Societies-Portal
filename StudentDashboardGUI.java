import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

/**
 * StudentDashboardGUI - modern sidebar dashboard for students
 * FR-03: View all societies, FR-04: Join society, FR-10: View events, FR-11: Register for events
 * FR-12: Cancel event registration, FR-18: Update profile
 */
public class StudentDashboardGUI extends JFrame {
    private final Student student;
    private final CardLayout cardLayout;
    private final JPanel contentPanel;
    private final JLabel pageTitleLabel;
    private final JLabel welcomeLabel;
    private final JPanel societiesGridPanel;
    private final JPanel eventsGridPanel;
    private final JPanel mySocietiesListPanel;
    private final JPanel myEventsListPanel;
    private final JPanel requestsListPanel;
    private final JPanel profilePanel;

    private JButton societiesNavButton;
    private JButton eventsNavButton;
    private JButton mySocietiesNavButton;
    private JButton myEventsNavButton;
    private JButton requestsNavButton;
    private JButton profileNavButton;

    private static final Color SIDEBAR_BG = new Color(245, 246, 252);
    private static final Color HEADER_BG = new Color(110, 94, 222);
    private static final Color ACCENT = new Color(106, 84, 200);
    private static final Color ACCENT_DARK = new Color(89, 69, 176);
    private static final Color TEXT_DARK = new Color(35, 35, 45);
    private static final Color MUTED = new Color(106, 106, 120);
    private static final Color CARD_BG = Color.WHITE;
    private static final Color PANEL_BG = new Color(245, 246, 252);

    public StudentDashboardGUI(Student student) {
        this.student = student;
        this.cardLayout = new CardLayout();
        this.contentPanel = new JPanel(cardLayout);
        this.pageTitleLabel = new JLabel("All Societies");
        this.welcomeLabel = new JLabel("Welcome, " + student.getName());
        this.societiesGridPanel = new JPanel(new GridLayout(0, 2, 18, 18));
        this.eventsGridPanel = new JPanel(new GridLayout(0, 2, 18, 18));
        this.mySocietiesListPanel = new JPanel();
        this.myEventsListPanel = new JPanel();
        this.requestsListPanel = new JPanel();
        this.profilePanel = new JPanel();

        setTitle("Student Portal");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1600, 900);
        setLocationRelativeTo(null);
        setMinimumSize(new Dimension(1300, 760));

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(PANEL_BG);
        root.add(createSidebar(), BorderLayout.WEST);
        root.add(createMainArea(), BorderLayout.CENTER);
        setContentPane(root);

        refreshAllViews();
        setVisible(true);
    }

    private JPanel createSidebar() {
        JPanel sidebar = new JPanel();
        sidebar.setPreferredSize(new Dimension(250, 0));
        sidebar.setBackground(Color.WHITE);
        sidebar.setLayout(new BorderLayout());
        sidebar.setBorder(BorderFactory.createMatteBorder(0, 0, 0, 1, new Color(232, 233, 240)));

        JPanel brandPanel = new JPanel();
        brandPanel.setOpaque(false);
        brandPanel.setBorder(new EmptyBorder(26, 18, 18, 18));
        brandPanel.setLayout(new BoxLayout(brandPanel, BoxLayout.Y_AXIS));

        JLabel icon = new JLabel("\uD83C\uDF93", SwingConstants.CENTER);
        icon.setFont(new Font("SansSerif", Font.PLAIN, 42));
        icon.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel title = new JLabel("Student Portal", SwingConstants.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 20));
        title.setForeground(TEXT_DARK);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel("Societies & Events", SwingConstants.CENTER);
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 12));
        subtitle.setForeground(MUTED);
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        brandPanel.add(icon);
        brandPanel.add(Box.createVerticalStrut(8));
        brandPanel.add(title);
        brandPanel.add(Box.createVerticalStrut(4));
        brandPanel.add(subtitle);

        JPanel navPanel = new JPanel();
        navPanel.setOpaque(false);
        navPanel.setLayout(new BoxLayout(navPanel, BoxLayout.Y_AXIS));
        navPanel.setBorder(new EmptyBorder(10, 14, 14, 14));

        societiesNavButton = createNavButton("All Societies", e -> showCard("societies", "All Societies"));
        eventsNavButton = createNavButton("All Events", e -> showCard("events", "All Events"));
        mySocietiesNavButton = createNavButton("My Societies", e -> showCard("mySocieties", "My Societies"));
        myEventsNavButton = createNavButton("My Events", e -> showCard("myEvents", "My Events"));
        requestsNavButton = createNavButton("My Requests", e -> showCard("requests", "My Requests"));
        profileNavButton = createNavButton("Profile", e -> showCard("profile", "Profile"));
        JButton logoutButton = createNavButton("Logout", e -> {
            dispose();
            new LoginGUI();
        });
        logoutButton.setForeground(new Color(190, 70, 70));

        navPanel.add(societiesNavButton);
        navPanel.add(Box.createVerticalStrut(8));
        navPanel.add(eventsNavButton);
        navPanel.add(Box.createVerticalStrut(8));
        navPanel.add(mySocietiesNavButton);
        navPanel.add(Box.createVerticalStrut(8));
        navPanel.add(myEventsNavButton);
        navPanel.add(Box.createVerticalStrut(8));
        navPanel.add(requestsNavButton);
        navPanel.add(Box.createVerticalStrut(8));
        navPanel.add(profileNavButton);
        navPanel.add(Box.createVerticalGlue());
        navPanel.add(Box.createVerticalStrut(18));
        navPanel.add(logoutButton);

        sidebar.add(brandPanel, BorderLayout.NORTH);
        sidebar.add(navPanel, BorderLayout.CENTER);
        return sidebar;
    }

    private JPanel createMainArea() {
        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(PANEL_BG);
        main.setBorder(new EmptyBorder(18, 18, 18, 18));

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(PANEL_BG);
        header.setBorder(new EmptyBorder(0, 0, 18, 0));

        JPanel headerCard = new RoundedPanel(24, CARD_BG);
        headerCard.setLayout(new BorderLayout());
        headerCard.setBorder(new EmptyBorder(18, 24, 18, 24));

        pageTitleLabel.setFont(new Font("SansSerif", Font.BOLD, 22));
        pageTitleLabel.setForeground(TEXT_DARK);

        welcomeLabel.setFont(new Font("SansSerif", Font.PLAIN, 14));
        welcomeLabel.setForeground(MUTED);

        JPanel titleBlock = new JPanel();
        titleBlock.setOpaque(false);
        titleBlock.setLayout(new BoxLayout(titleBlock, BoxLayout.Y_AXIS));
        titleBlock.add(pageTitleLabel);
        titleBlock.add(Box.createVerticalStrut(4));
        titleBlock.add(welcomeLabel);

        JLabel avatar = new JLabel("\uD83D\uDC64", SwingConstants.CENTER);
        avatar.setOpaque(true);
        avatar.setBackground(new Color(233, 229, 255));
        avatar.setForeground(ACCENT);
        avatar.setFont(new Font("SansSerif", Font.PLAIN, 22));
        avatar.setPreferredSize(new Dimension(52, 52));
        avatar.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        avatar.setHorizontalAlignment(SwingConstants.CENTER);
        avatar.setVerticalAlignment(SwingConstants.CENTER);

        JPanel avatarWrap = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        avatarWrap.setOpaque(false);
        avatarWrap.add(avatar);

        headerCard.add(titleBlock, BorderLayout.WEST);
        headerCard.add(avatarWrap, BorderLayout.EAST);
        header.add(headerCard, BorderLayout.CENTER);

        contentPanel.setOpaque(false);
        contentPanel.add(wrapSection(societiesGridPanel), "societies");
        contentPanel.add(wrapSection(eventsGridPanel), "events");
        contentPanel.add(wrapSection(mySocietiesListPanel), "mySocieties");
        contentPanel.add(wrapSection(myEventsListPanel), "myEvents");
        contentPanel.add(wrapSection(requestsListPanel), "requests");
        contentPanel.add(wrapSection(profilePanel), "profile");

        main.add(header, BorderLayout.NORTH);
        main.add(contentPanel, BorderLayout.CENTER);
        return main;
    }

    private JPanel wrapSection(JPanel inner) {
        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setOpaque(false);
        wrapper.add(inner, BorderLayout.CENTER);
        return wrapper;
    }

    private JButton createNavButton(String text, java.awt.event.ActionListener listener) {
        JButton button = new JButton(text);
        button.setAlignmentX(Component.LEFT_ALIGNMENT);
        button.setFocusPainted(false);
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        button.setBackground(Color.WHITE);
        button.setForeground(TEXT_DARK);
        button.setFont(new Font("SansSerif", Font.PLAIN, 15));
        button.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(230, 231, 238), 1, true),
                BorderFactory.createEmptyBorder(12, 14, 12, 14)));
        button.addActionListener(listener);
        button.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));
        return button;
    }

    private void showCard(String cardName, String title) {
        pageTitleLabel.setText(title);
        cardLayout.show(contentPanel, cardName);
        refreshVisibleCard();
        highlightNav(cardName);
    }

    private void highlightNav(String activeCard) {
        resetNav(societiesNavButton);
        resetNav(eventsNavButton);
        resetNav(mySocietiesNavButton);
        resetNav(myEventsNavButton);
        resetNav(requestsNavButton);
        resetNav(profileNavButton);

        JButton active = switch (activeCard) {
            case "events" -> eventsNavButton;
            case "mySocieties" -> mySocietiesNavButton;
            case "myEvents" -> myEventsNavButton;
            case "requests" -> requestsNavButton;
            case "profile" -> profileNavButton;
            default -> societiesNavButton;
        };
        active.setBackground(new Color(233, 229, 255));
        active.setForeground(ACCENT_DARK);
        active.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(210, 200, 255), 1, true),
                BorderFactory.createEmptyBorder(12, 14, 12, 14)));
    }

    private void resetNav(JButton button) {
        button.setBackground(Color.WHITE);
        button.setForeground(TEXT_DARK);
        button.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(230, 231, 238), 1, true),
                BorderFactory.createEmptyBorder(12, 14, 12, 14)));
    }

    private void refreshAllViews() {
        rebuildSocietiesView();
        rebuildEventsView();
        rebuildMySocietiesView();
        rebuildMyEventsView();
        rebuildRequestsView();
        rebuildProfileView();
        showCard("societies", "All Societies");
    }

    private void refreshVisibleCard() {
        String title = pageTitleLabel.getText();
        if ("All Societies".equals(title)) {
            rebuildSocietiesView();
        } else if ("All Events".equals(title)) {
            rebuildEventsView();
        } else if ("My Societies".equals(title)) {
            rebuildMySocietiesView();
        } else if ("My Events".equals(title)) {
            rebuildMyEventsView();
        } else if ("My Requests".equals(title)) {
            rebuildRequestsView();
        } else if ("Profile".equals(title)) {
            rebuildProfileView();
        }
    }

    private void rebuildSocietiesView() {
        societiesGridPanel.removeAll();
        societiesGridPanel.setBackground(PANEL_BG);
        List<Society> societies = student.viewSocieties();
        for (Society society : societies) {
            societiesGridPanel.add(createSocietyCard(society));
        }
        societiesGridPanel.revalidate();
        societiesGridPanel.repaint();
    }

    private void rebuildEventsView() {
        eventsGridPanel.removeAll();
        eventsGridPanel.setBackground(PANEL_BG);
        List<Event> events = student.viewAllEvents();
        for (Event event : events) {
            eventsGridPanel.add(createEventCard(event));
        }
        eventsGridPanel.revalidate();
        eventsGridPanel.repaint();
    }

    private void rebuildMySocietiesView() {
        rebuildListView(mySocietiesListPanel, student.viewMySocieties(), "You have not joined any societies yet");
    }

    private void rebuildMyEventsView() {
        rebuildListView(myEventsListPanel, student.viewMyEvents(), "You are not registered for any events yet");
    }

    private void rebuildRequestsView() {
        requestsListPanel.removeAll();
        requestsListPanel.setLayout(new BorderLayout());
        requestsListPanel.setBackground(PANEL_BG);

        List<String> pendingRequests = student.getPendingRequests();
        if (pendingRequests.isEmpty()) {
            requestsListPanel.add(createEmptyState("No pending requests", "Your membership requests will appear here."), BorderLayout.CENTER);
        } else {
            JPanel list = new JPanel();
            list.setOpaque(false);
            list.setLayout(new BoxLayout(list, BoxLayout.Y_AXIS));
            for (String requestId : pendingRequests) {
                MembershipRequest request = DataStore.getInstance().getMembershipRequest(requestId);
                if (request != null) {
                    Society society = DataStore.getInstance().getSociety(request.getSocietyId());
                    list.add(createRequestCard(request, society != null ? society.getName() : "Unknown society"));
                    list.add(Box.createVerticalStrut(14));
                }
            }
            JScrollPane scroll = createScrollPane(list);
            requestsListPanel.add(scroll, BorderLayout.CENTER);
        }
        requestsListPanel.revalidate();
        requestsListPanel.repaint();
    }

    private void rebuildProfileView() {
        profilePanel.removeAll();
        profilePanel.setLayout(new BorderLayout());
        profilePanel.setBackground(PANEL_BG);
        profilePanel.add(createProfileCard(), BorderLayout.NORTH);
        profilePanel.revalidate();
        profilePanel.repaint();
    }

    private void rebuildListView(JPanel targetPanel, List<?> items, String emptyMessage) {
        targetPanel.removeAll();
        targetPanel.setLayout(new BorderLayout());
        targetPanel.setBackground(PANEL_BG);
        if (items.isEmpty()) {
            targetPanel.add(createEmptyState("Nothing here yet", emptyMessage), BorderLayout.CENTER);
        } else {
            JPanel list = new JPanel();
            list.setOpaque(false);
            list.setLayout(new BoxLayout(list, BoxLayout.Y_AXIS));
            for (Object item : items) {
                if (item instanceof Society society) {
                    list.add(createCompactSocietyCard(society, false));
                } else if (item instanceof Event event) {
                    list.add(createCompactEventCard(event, false));
                }
                list.add(Box.createVerticalStrut(12));
            }
            targetPanel.add(createScrollPane(list), BorderLayout.CENTER);
        }
        targetPanel.revalidate();
        targetPanel.repaint();
    }

    private JScrollPane createScrollPane(JPanel inner) {
        JScrollPane scrollPane = new JScrollPane(inner);
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(14);
        scrollPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.getViewport().setBackground(PANEL_BG);
        scrollPane.setBackground(PANEL_BG);
        return scrollPane;
    }

    private JComponent createSocietyCard(Society society) {
        return createCompactSocietyCard(society, true);
    }

    private JComponent createCompactSocietyCard(Society society, boolean showJoinAction) {
        RoundedPanel card = new RoundedPanel(24, CARD_BG);
        card.setLayout(new BorderLayout());
        card.setBorder(new EmptyBorder(18, 18, 18, 18));
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 190));

        JPanel top = new JPanel(new BorderLayout());
        top.setOpaque(false);
        JLabel name = new JLabel(society.getName());
        name.setFont(new Font("SansSerif", Font.BOLD, 18));
        name.setForeground(TEXT_DARK);

        JLabel badge = createBadge(society.getMemberCount() + " members");
        top.add(name, BorderLayout.WEST);
        top.add(badge, BorderLayout.EAST);

        JTextArea description = new JTextArea(society.getDescription());
        description.setWrapStyleWord(true);
        description.setLineWrap(true);
        description.setEditable(false);
        description.setOpaque(false);
        description.setForeground(MUTED);
        description.setFont(new Font("SansSerif", Font.PLAIN, 13));

        JLabel idLabel = new JLabel("Society ID: " + society.getSocietyId().substring(0, 8));
        idLabel.setForeground(new Color(140, 140, 155));
        idLabel.setFont(new Font("SansSerif", Font.PLAIN, 12));

        JPanel footer = new JPanel(new BorderLayout());
        footer.setOpaque(false);
        footer.add(idLabel, BorderLayout.WEST);

        if (showJoinAction) {
            JButton actionButton = new JButton(student.getJoinedSocieties().contains(society.getSocietyId())
                    ? "Joined"
                    : student.hasPendingRequestForSociety(society.getSocietyId())
                    ? "Pending"
                    : "Join");
            actionButton.setFocusPainted(false);
            actionButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            actionButton.setFont(new Font("SansSerif", Font.BOLD, 13));
            actionButton.setBorder(BorderFactory.createEmptyBorder(10, 18, 10, 18));
            actionButton.setOpaque(true);
            actionButton.setBackground(ACCENT);
            actionButton.setForeground(Color.WHITE);

            if (student.getJoinedSocieties().contains(society.getSocietyId())) {
                actionButton.setBackground(new Color(92, 169, 102));
                actionButton.setEnabled(false);
            } else if (student.hasPendingRequestForSociety(society.getSocietyId())) {
                actionButton.setBackground(new Color(245, 167, 66));
                actionButton.setEnabled(false);
            } else {
                actionButton.addActionListener(e -> {
                    try {
                        int confirm = JOptionPane.showConfirmDialog(this,
                                "Send a join request to " + society.getName() + "?",
                                "Confirm Join", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
                        if (confirm != JOptionPane.YES_OPTION) {
                            return;
                        }
                        student.joinSociety(society.getSocietyId());
                        JOptionPane.showMessageDialog(this,
                                "Membership request sent. The society head will review it shortly.",
                                "Request Sent", JOptionPane.INFORMATION_MESSAGE);
                        refreshAllViews();
                        showCard("requests", "My Requests");
                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(this, ex.getMessage(), "Join Failed", JOptionPane.ERROR_MESSAGE);
                    }
                });
            }
            footer.add(actionButton, BorderLayout.EAST);
        }

        card.add(top, BorderLayout.NORTH);
        card.add(Box.createVerticalStrut(10), BorderLayout.CENTER);
        card.add(description, BorderLayout.CENTER);
        card.add(footer, BorderLayout.SOUTH);
        return card;
    }

    private JComponent createEventCard(Event event) {
        return createCompactEventCard(event, true);
    }

    private JComponent createCompactEventCard(Event event, boolean showAction) {
        RoundedPanel card = new RoundedPanel(24, CARD_BG);
        card.setLayout(new BorderLayout());
        card.setBorder(new EmptyBorder(18, 18, 18, 18));
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 190));

        JLabel title = new JLabel(event.getTitle());
        title.setFont(new Font("SansSerif", Font.BOLD, 18));
        title.setForeground(TEXT_DARK);

        JLabel details = new JLabel("Date: " + event.getDate() + "   |   Venue: " + event.getVenue());
        details.setForeground(MUTED);
        details.setFont(new Font("SansSerif", Font.PLAIN, 13));

        JLabel badge = createBadge(event.getCurrentParticipants() + "/" + event.getMaxParticipants() + " seats");

        JTextArea subtitle = new JTextArea("Society ID: " + event.getSocietyId().substring(0, 8));
        subtitle.setWrapStyleWord(true);
        subtitle.setLineWrap(true);
        subtitle.setEditable(false);
        subtitle.setOpaque(false);
        subtitle.setForeground(new Color(140, 140, 155));
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 12));

        JPanel top = new JPanel(new BorderLayout());
        top.setOpaque(false);
        top.add(title, BorderLayout.WEST);
        top.add(badge, BorderLayout.EAST);

        JPanel footer = new JPanel(new BorderLayout());
        footer.setOpaque(false);
        footer.add(subtitle, BorderLayout.WEST);

        if (showAction) {
            JButton actionButton = new JButton(student.getRegisteredEvents().contains(event.getEventId())
                    ? "Registered"
                    : event.isSeatAvailable() ? "Register" : "Full");
            actionButton.setFocusPainted(false);
            actionButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            actionButton.setFont(new Font("SansSerif", Font.BOLD, 13));
            actionButton.setBorder(BorderFactory.createEmptyBorder(10, 18, 10, 18));
            actionButton.setOpaque(true);

            if (student.getRegisteredEvents().contains(event.getEventId())) {
                actionButton.setBackground(new Color(92, 169, 102));
                actionButton.setForeground(Color.WHITE);
                actionButton.setEnabled(false);
            } else if (!event.isSeatAvailable()) {
                actionButton.setBackground(new Color(211, 216, 225));
                actionButton.setForeground(new Color(120, 120, 130));
                actionButton.setEnabled(false);
            } else {
                actionButton.setBackground(ACCENT);
                actionButton.setForeground(Color.WHITE);
                actionButton.addActionListener(e -> {
                    try {
                        int confirm = JOptionPane.showConfirmDialog(this,
                                "Register for \"" + event.getTitle() + "\"?",
                                "Confirm Registration", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
                        if (confirm != JOptionPane.YES_OPTION) {
                            return;
                        }
                        student.registerEvent(event.getEventId());
                        JOptionPane.showMessageDialog(this,
                                "You have successfully registered for the event.",
                                "Registered", JOptionPane.INFORMATION_MESSAGE);
                        refreshAllViews();
                        showCard("myEvents", "My Events");
                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(this, ex.getMessage(), "Registration Failed", JOptionPane.ERROR_MESSAGE);
                    }
                });
            }
            footer.add(actionButton, BorderLayout.EAST);
        }

        JPanel center = new JPanel();
        center.setOpaque(false);
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));
        center.add(Box.createVerticalStrut(8));
        center.add(details);
        center.add(Box.createVerticalStrut(8));
        center.add(subtitle);

        card.add(top, BorderLayout.NORTH);
        card.add(center, BorderLayout.CENTER);
        card.add(footer, BorderLayout.SOUTH);
        return card;
    }

    private JComponent createRequestCard(MembershipRequest request, String societyName) {
        RoundedPanel card = new RoundedPanel(22, CARD_BG);
        card.setLayout(new BorderLayout());
        card.setBorder(new EmptyBorder(18, 18, 18, 18));

        JLabel title = new JLabel(societyName);
        title.setFont(new Font("SansSerif", Font.BOLD, 17));
        title.setForeground(TEXT_DARK);

        JLabel status = createBadge(request.getStatus());
        if ("PENDING".equals(request.getStatus())) {
            status.setForeground(new Color(192, 123, 0));
            status.setBackground(new Color(255, 243, 214));
        }

        JTextArea info = new JTextArea("Requested on " + request.getRequestDate());
        info.setWrapStyleWord(true);
        info.setLineWrap(true);
        info.setOpaque(false);
        info.setEditable(false);
        info.setForeground(MUTED);

        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        header.add(title, BorderLayout.WEST);
        header.add(status, BorderLayout.EAST);

        card.add(header, BorderLayout.NORTH);
        card.add(info, BorderLayout.CENTER);
        return card;
    }

    private JLabel createBadge(String text) {
        JLabel badge = new JLabel(text);
        badge.setOpaque(true);
        badge.setBackground(new Color(235, 239, 255));
        badge.setForeground(ACCENT_DARK);
        badge.setBorder(BorderFactory.createEmptyBorder(6, 12, 6, 12));
        badge.setFont(new Font("SansSerif", Font.BOLD, 12));
        return badge;
    }

    private JComponent createEmptyState(String title, String message) {
        RoundedPanel panel = new RoundedPanel(26, CARD_BG);
        panel.setLayout(new GridBagLayout());
        panel.setBorder(new EmptyBorder(36, 32, 36, 32));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 20));
        titleLabel.setForeground(TEXT_DARK);
        panel.add(titleLabel, gbc);
        gbc.gridy = 1;
        gbc.insets = new Insets(10, 0, 0, 0);
        JLabel messageLabel = new JLabel(message);
        messageLabel.setForeground(MUTED);
        messageLabel.setFont(new Font("SansSerif", Font.PLAIN, 13));
        panel.add(messageLabel, gbc);
        return panel;
    }

    private JComponent createProfileCard() {
        RoundedPanel card = new RoundedPanel(24, CARD_BG);
        card.setLayout(new GridBagLayout());
        card.setBorder(new EmptyBorder(24, 24, 24, 24));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;
        gbc.gridy = 0;

        JLabel header = new JLabel("Profile Information");
        header.setFont(new Font("SansSerif", Font.BOLD, 20));
        header.setForeground(TEXT_DARK);
        gbc.gridwidth = 2;
        card.add(header, gbc);

        gbc.gridwidth = 1;
        gbc.gridy++;
        addProfileRow(card, gbc, "Student ID", new JTextField(student.getStudentId()));
        gbc.gridy++;
        addProfileRow(card, gbc, "Name", new JTextField(student.getName()));
        gbc.gridy++;
        addProfileRow(card, gbc, "Email", new JTextField(student.getEmail()));
        gbc.gridy++;
        addProfileRow(card, gbc, "Programme", new JTextField(student.getProgramme()));

        JTextField studentIdField = getTextField(card, "Student ID");
        JTextField nameField = getTextField(card, "Name");
        JTextField emailField = getTextField(card, "Email");
        JTextField programmeField = getTextField(card, "Programme");
        studentIdField.setEditable(false);
        programmeField.setEditable(false);

        gbc.gridy++;
        JLabel passwordLabel = new JLabel("New Password (optional)");
        passwordLabel.setFont(new Font("SansSerif", Font.PLAIN, 13));
        passwordLabel.setForeground(TEXT_DARK);
        card.add(passwordLabel, gbc);
        gbc.gridx = 1;
        JPasswordField passwordField = new JPasswordField();
        styleTextField(passwordField);
        card.add(passwordField, gbc);

        JButton saveButton = new JButton("Save Changes");
        saveButton.setBackground(ACCENT);
        saveButton.setForeground(Color.WHITE);
        saveButton.setFocusPainted(false);
        saveButton.setFont(new Font("SansSerif", Font.BOLD, 13));
        saveButton.setBorder(BorderFactory.createEmptyBorder(12, 18, 12, 18));
        saveButton.addActionListener(e -> {
            try {
                String newName = nameField.getText().trim();
                String newEmail = emailField.getText().trim();
                String newPassword = new String(passwordField.getPassword());

                if (newName.isEmpty() || newEmail.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Name and email cannot be empty.", "Profile Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                if (!newPassword.isEmpty() && newPassword.length() < 6) {
                    JOptionPane.showMessageDialog(this, "Password must be at least 6 characters.", "Profile Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                student.updateProfile(newName, newEmail);
                if (!newPassword.isEmpty()) {
                    student.setPassword(newPassword);
                }
                welcomeLabel.setText("Welcome, " + student.getName());
                JOptionPane.showMessageDialog(this, "Profile updated successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
                refreshAllViews();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Profile Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        JButton cancelButton = new JButton("Reset");
        cancelButton.setBackground(new Color(233, 239, 250));
        cancelButton.setForeground(TEXT_DARK);
        cancelButton.setFocusPainted(false);
        cancelButton.setFont(new Font("SansSerif", Font.BOLD, 13));
        cancelButton.setBorder(BorderFactory.createEmptyBorder(12, 18, 12, 18));
        cancelButton.addActionListener(e -> {
            nameField.setText(student.getName());
            emailField.setText(student.getEmail());
            passwordField.setText("");
        });

        gbc.gridx = 0;
        gbc.gridy++;
        gbc.gridwidth = 2;
        JPanel actionRow = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 0));
        actionRow.setOpaque(false);
        actionRow.add(cancelButton);
        actionRow.add(saveButton);
        card.add(actionRow, gbc);
        return card;
    }

    private void addProfileRow(JPanel parent, GridBagConstraints gbc, String label, JTextField field) {
        JLabel jLabel = new JLabel(label);
        jLabel.setForeground(TEXT_DARK);
        jLabel.setFont(new Font("SansSerif", Font.PLAIN, 13));
        parent.add(jLabel, gbc);
        gbc.gridx = 1;
        styleTextField(field);
        parent.add(field, gbc);
        field.setName(label);
        gbc.gridx = 0;
    }

    private JTextField getTextField(JPanel parent, String name) {
        for (Component component : parent.getComponents()) {
            if (component instanceof JTextField textField && name.equals(textField.getName())) {
                return textField;
            }
        }
        return new JTextField();
    }

    private void styleTextField(JTextField field) {
        field.setFont(new Font("SansSerif", Font.PLAIN, 13));
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(225, 227, 235)),
                BorderFactory.createEmptyBorder(10, 12, 10, 12)));
        field.setBackground(new Color(252, 252, 255));
        field.setForeground(TEXT_DARK);
        field.setCaretColor(TEXT_DARK);
        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
    }

    private static class RoundedPanel extends JPanel {
        private final int arc;
        private final Color fillColor;

        RoundedPanel(int arc, Color fillColor) {
            this.arc = arc;
            this.fillColor = fillColor;
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(fillColor);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), arc, arc);
            g2.dispose();
            super.paintComponent(g);
        }
    }
}
