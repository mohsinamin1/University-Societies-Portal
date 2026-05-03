import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.List;
import java.util.UUID;

/**
 * Modern dashboard for society heads.
 */
public class SocietyHeadDashboardGUI extends JFrame {
    private final SocietyHead head;
    private final CardLayout cardLayout = new CardLayout();
    private final JPanel contentPanel = new JPanel(cardLayout);
    private final JLabel pageTitleLabel = new JLabel("Pending Requests");
    private final JLabel welcomeLabel;

    private final JPanel requestsPanel = new JPanel();
    private final JPanel membersPanel = new JPanel();
    private final JPanel eventsPanel = new JPanel();
    private final JPanel createEventPanel = new JPanel();
    private final JPanel detailsPanel = new JPanel();
    private final JPanel profilePanel = new JPanel();

    private JButton requestsNav;
    private JButton membersNav;
    private JButton eventsNav;
    private JButton createEventNav;
    private JButton detailsNav;
    private JButton profileNav;

    private static final Color PANEL_BG = new Color(245, 246, 252);
    private static final Color CARD_BG = Color.WHITE;
    private static final Color PRIMARY = new Color(111, 95, 222);
    private static final Color TEXT = new Color(34, 34, 45);
    private static final Color MUTED = new Color(106, 106, 122);

    public SocietyHeadDashboardGUI(SocietyHead head) {
        this.head = head;
        this.welcomeLabel = new JLabel("Welcome, " + head.getName());

        setTitle("Society Head Portal");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(1500, 860));
        setSize(1500, 860);
        setLocationRelativeTo(null);

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(PANEL_BG);
        root.add(createSidebar(), BorderLayout.WEST);
        root.add(createMainArea(), BorderLayout.CENTER);
        setContentPane(root);

        refreshAll();
        setVisible(true);
    }

    private JPanel createSidebar() {
        JPanel sidebar = new JPanel(new BorderLayout());
        sidebar.setPreferredSize(new Dimension(260, 0));
        sidebar.setBackground(Color.WHITE);
        sidebar.setBorder(BorderFactory.createMatteBorder(0, 0, 0, 1, new Color(232, 233, 240)));

        JPanel brand = new JPanel();
        brand.setOpaque(false);
        brand.setBorder(new EmptyBorder(28, 18, 18, 18));
        brand.setLayout(new BoxLayout(brand, BoxLayout.Y_AXIS));

        JLabel icon = new JLabel("\uD83D\uDC68\u200D\uD83C\uDF93", SwingConstants.CENTER);
        icon.setFont(new Font("SansSerif", Font.PLAIN, 38));
        icon.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel title = new JLabel("Society Head", SwingConstants.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 20));
        title.setForeground(TEXT);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel("Manage your society", SwingConstants.CENTER);
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 12));
        subtitle.setForeground(MUTED);
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        brand.add(icon);
        brand.add(Box.createVerticalStrut(8));
        brand.add(title);
        brand.add(Box.createVerticalStrut(4));
        brand.add(subtitle);

        JPanel nav = new JPanel();
        nav.setOpaque(false);
        nav.setLayout(new BoxLayout(nav, BoxLayout.Y_AXIS));
        nav.setBorder(new EmptyBorder(10, 14, 14, 14));

        requestsNav = navButton("Pending Requests", e -> showCard("requests", "Pending Requests"));
        membersNav = navButton("Members", e -> showCard("members", "Members"));
        eventsNav = navButton("Events", e -> showCard("events", "Events"));
        createEventNav = navButton("Create Event", e -> showCard("create", "Create Event"));
        detailsNav = navButton("Society Details", e -> showCard("details", "Society Details"));
        profileNav = navButton("Profile", e -> showCard("profile", "Profile"));
        JButton logout = navButton("Logout", e -> {
            dispose();
            new LoginGUI();
        });
        logout.setForeground(new Color(190, 70, 70));

        nav.add(requestsNav);
        nav.add(Box.createVerticalStrut(8));
        nav.add(membersNav);
        nav.add(Box.createVerticalStrut(8));
        nav.add(eventsNav);
        nav.add(Box.createVerticalStrut(8));
        nav.add(createEventNav);
        nav.add(Box.createVerticalStrut(8));
        nav.add(detailsNav);
        nav.add(Box.createVerticalStrut(8));
        nav.add(profileNav);
        nav.add(Box.createVerticalGlue());
        nav.add(Box.createVerticalStrut(16));
        nav.add(logout);

        sidebar.add(brand, BorderLayout.NORTH);
        sidebar.add(nav, BorderLayout.CENTER);
        return sidebar;
    }

    private JPanel createMainArea() {
        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(PANEL_BG);
        main.setBorder(new EmptyBorder(18, 18, 18, 18));

        RoundedPanel header = new RoundedPanel(24, CARD_BG);
        header.setLayout(new BorderLayout());
        header.setBorder(new EmptyBorder(18, 24, 18, 24));

        pageTitleLabel.setFont(new Font("SansSerif", Font.BOLD, 22));
        pageTitleLabel.setForeground(TEXT);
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
        avatar.setForeground(PRIMARY);
        avatar.setFont(new Font("SansSerif", Font.PLAIN, 22));
        avatar.setPreferredSize(new Dimension(52, 52));

        JPanel avatarWrap = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        avatarWrap.setOpaque(false);
        avatarWrap.add(avatar);

        header.add(titleBlock, BorderLayout.WEST);
        header.add(avatarWrap, BorderLayout.EAST);

        contentPanel.setOpaque(false);
        contentPanel.add(wrap(requestsPanel), "requests");
        contentPanel.add(wrap(membersPanel), "members");
        contentPanel.add(wrap(eventsPanel), "events");
        contentPanel.add(wrap(createEventPanel), "create");
        contentPanel.add(wrap(detailsPanel), "details");
        contentPanel.add(wrap(profilePanel), "profile");

        main.add(header, BorderLayout.NORTH);
        main.add(contentPanel, BorderLayout.CENTER);
        return main;
    }

    private JPanel wrap(JPanel panel) {
        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setOpaque(false);
        wrapper.add(panel, BorderLayout.CENTER);
        return wrapper;
    }

    private JButton navButton(String text, java.awt.event.ActionListener actionListener) {
        JButton button = new JButton(text);
        button.setAlignmentX(Component.LEFT_ALIGNMENT);
        button.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));
        button.setFocusPainted(false);
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        button.setBackground(Color.WHITE);
        button.setForeground(TEXT);
        button.setFont(new Font("SansSerif", Font.PLAIN, 15));
        button.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(230, 231, 238), 1, true),
                BorderFactory.createEmptyBorder(12, 14, 12, 14)));
        button.addActionListener(actionListener);
        return button;
    }

    private void showCard(String card, String title) {
        pageTitleLabel.setText(title);
        cardLayout.show(contentPanel, card);
        refreshVisible();
        highlight(card);
    }

    private void highlight(String active) {
        JButton[] buttons = {requestsNav, membersNav, eventsNav, createEventNav, detailsNav, profileNav};
        for (JButton button : buttons) {
            button.setBackground(Color.WHITE);
            button.setForeground(TEXT);
            button.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(230, 231, 238), 1, true),
                    BorderFactory.createEmptyBorder(12, 14, 12, 14)));
        }
        JButton activeButton = switch (active) {
            case "members" -> membersNav;
            case "events" -> eventsNav;
            case "create" -> createEventNav;
            case "details" -> detailsNav;
            case "profile" -> profileNav;
            default -> requestsNav;
        };
        activeButton.setBackground(new Color(233, 229, 255));
        activeButton.setForeground(new Color(86, 70, 195));
    }

    private void refreshAll() {
        refreshRequests();
        refreshMembers();
        refreshEvents();
        refreshCreateEvent();
        refreshDetails();
        refreshProfile();
        showCard("requests", "Pending Requests");
    }

    private void refreshVisible() {
        switch (pageTitleLabel.getText()) {
            case "Members" -> refreshMembers();
            case "Events" -> refreshEvents();
            case "Create Event" -> refreshCreateEvent();
            case "Society Details" -> refreshDetails();
            case "Profile" -> refreshProfile();
            default -> refreshRequests();
        }
    }

    private void refreshRequests() {
        requestsPanel.removeAll();
        requestsPanel.setOpaque(false);
        requestsPanel.setLayout(new BorderLayout());

        List<MembershipRequest> requests = head.viewPendingRequests();
        if (requests.isEmpty()) {
            requestsPanel.add(emptyState("No pending requests", "Incoming membership requests will appear here."), BorderLayout.CENTER);
        } else {
            JPanel list = verticalList();
            for (MembershipRequest request : requests) {
                User user = DataStore.getInstance().getUser(request.getStudentId());
                String studentName = user != null ? user.getName() : request.getStudentId();
                list.add(requestCard(request, studentName));
                list.add(Box.createVerticalStrut(14));
            }
            requestsPanel.add(scroll(list), BorderLayout.CENTER);
        }
        requestsPanel.revalidate();
        requestsPanel.repaint();
    }

    private void refreshMembers() {
        membersPanel.removeAll();
        membersPanel.setOpaque(false);
        membersPanel.setLayout(new BorderLayout());

        List<Student> members = head.manageMembership();
        if (members.isEmpty()) {
            membersPanel.add(emptyState("No members yet", "Students approved for your society will appear here."), BorderLayout.CENTER);
        } else {
            JPanel list = verticalList();
            for (Student member : members) {
                list.add(memberCard(member));
                list.add(Box.createVerticalStrut(14));
            }
            membersPanel.add(scroll(list), BorderLayout.CENTER);
        }
        membersPanel.revalidate();
        membersPanel.repaint();
    }

    private void refreshEvents() {
        eventsPanel.removeAll();
        eventsPanel.setOpaque(false);
        eventsPanel.setLayout(new BorderLayout());

        Society society = head.getSocietyDetails();
        List<Event> events = society != null ? society.getEvents() : List.of();
        if (events.isEmpty()) {
            eventsPanel.add(emptyState("No events yet", "Create your first event from the Create Event section."), BorderLayout.CENTER);
        } else {
            JPanel list = verticalList();
            for (Event event : events) {
                list.add(eventCard(event));
                list.add(Box.createVerticalStrut(14));
            }
            eventsPanel.add(scroll(list), BorderLayout.CENTER);
        }
        eventsPanel.revalidate();
        eventsPanel.repaint();
    }

    private void refreshCreateEvent() {
        createEventPanel.removeAll();
        createEventPanel.setOpaque(false);
        createEventPanel.setLayout(new BorderLayout());

        RoundedPanel card = new RoundedPanel(24, CARD_BG);
        card.setBorder(new EmptyBorder(24, 24, 24, 24));
        card.setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;

        JLabel header = new JLabel("Create a new event");
        header.setFont(new Font("SansSerif", Font.BOLD, 20));
        header.setForeground(TEXT);
        card.add(header, gbc);

        gbc.gridwidth = 1;
        gbc.gridy++;
        JTextField titleField = styledField();
        JTextField dateField = styledField();
        JTextField venueField = styledField();
        JTextField maxField = styledField();
        JTextField notesField = styledField();

        addRow(card, gbc, "Title", titleField);
        gbc.gridy++;
        addRow(card, gbc, "Date (YYYY-MM-DD)", dateField);
        gbc.gridy++;
        addRow(card, gbc, "Venue", venueField);
        gbc.gridy++;
        addRow(card, gbc, "Max Participants", maxField);
        gbc.gridy++;
        addRow(card, gbc, "Notes", notesField);

        gbc.gridy++;
        gbc.gridwidth = 2;
        JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        actions.setOpaque(false);
        JButton createButton = primaryButton("Create Event");
        createButton.addActionListener(e -> {
            try {
                String title = titleField.getText().trim();
                String date = dateField.getText().trim();
                String venue = venueField.getText().trim();
                int maxParticipants = Integer.parseInt(maxField.getText().trim());
                if (title.isEmpty() || date.isEmpty() || venue.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Please fill in all required fields.", "Create Event", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                Event event = new Event(UUID.randomUUID().toString(), title, date, venue, maxParticipants, head.getAssignedSociety());
                head.createEvent(event);
                JOptionPane.showMessageDialog(this, "Event created successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
                refreshAll();
                showCard("events", "Events");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Max participants must be a number.", "Create Event", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Create Event", JOptionPane.ERROR_MESSAGE);
            }
        });
        actions.add(createButton);
        card.add(actions, gbc);

        createEventPanel.add(card, BorderLayout.NORTH);
        createEventPanel.revalidate();
        createEventPanel.repaint();
    }

    private void refreshDetails() {
        detailsPanel.removeAll();
        detailsPanel.setOpaque(false);
        detailsPanel.setLayout(new BorderLayout());

        Society society = head.getSocietyDetails();
        if (society == null) {
            detailsPanel.add(emptyState("No society assigned", "Ask an admin to assign your society."), BorderLayout.CENTER);
        } else {
            RoundedPanel card = new RoundedPanel(24, CARD_BG);
            card.setBorder(new EmptyBorder(26, 26, 26, 26));
            card.setLayout(new GridLayout(0, 1, 0, 12));

            card.add(detailRow("Society", society.getName()));
            card.add(detailRow("Society ID", society.getSocietyId()));
            card.add(detailRow("Description", society.getDescription()));
            card.add(detailRow("Head", head.getName()));
            card.add(detailRow("Members", String.valueOf(society.getMemberCount())));
            card.add(detailRow("Events", String.valueOf(society.getEvents().size())));

            detailsPanel.add(card, BorderLayout.NORTH);
        }
        detailsPanel.revalidate();
        detailsPanel.repaint();
    }

    private void refreshProfile() {
        profilePanel.removeAll();
        profilePanel.setOpaque(false);
        profilePanel.setLayout(new BorderLayout());
        profilePanel.add(profileCard(), BorderLayout.NORTH);
        profilePanel.revalidate();
        profilePanel.repaint();
    }

    private JPanel verticalList() {
        JPanel list = new JPanel();
        list.setOpaque(false);
        list.setLayout(new BoxLayout(list, BoxLayout.Y_AXIS));
        return list;
    }

    private JScrollPane scroll(JPanel list) {
        JScrollPane pane = new JScrollPane(list);
        pane.setBorder(null);
        pane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        pane.getVerticalScrollBar().setUnitIncrement(14);
        pane.getViewport().setBackground(PANEL_BG);
        pane.setBackground(PANEL_BG);
        return pane;
    }

    private JComponent emptyState(String title, String message) {
        RoundedPanel panel = new RoundedPanel(24, CARD_BG);
        panel.setBorder(new EmptyBorder(34, 30, 34, 30));
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        JLabel t = new JLabel(title);
        t.setFont(new Font("SansSerif", Font.BOLD, 20));
        t.setForeground(TEXT);
        JLabel m = new JLabel(message);
        m.setFont(new Font("SansSerif", Font.PLAIN, 13));
        m.setForeground(MUTED);
        t.setAlignmentX(Component.LEFT_ALIGNMENT);
        m.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.add(t);
        panel.add(Box.createVerticalStrut(8));
        panel.add(m);
        return panel;
    }

    private JComponent requestCard(MembershipRequest request, String studentName) {
        RoundedPanel card = new RoundedPanel(22, CARD_BG);
        card.setBorder(new EmptyBorder(18, 18, 18, 18));
        card.setLayout(new BorderLayout());

        JLabel title = new JLabel(studentName);
        title.setFont(new Font("SansSerif", Font.BOLD, 17));
        title.setForeground(TEXT);

        JLabel badge = badge(request.getStatus());
        if ("PENDING".equals(request.getStatus())) {
            badge.setBackground(new Color(255, 243, 214));
            badge.setForeground(new Color(181, 109, 0));
        }

        JTextArea info = textArea("Request date: " + request.getRequestDate());
        JTextArea id = textArea("Request ID: " + request.getRequestId().substring(0, 8));

        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        header.add(title, BorderLayout.WEST);
        header.add(badge, BorderLayout.EAST);

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        buttons.setOpaque(false);
        JButton approve = primaryButton("Approve");
        JButton reject = secondaryButton("Reject");
        approve.addActionListener(e -> {
            try {
                head.approveMember(request.getRequestId());
                JOptionPane.showMessageDialog(this, "Membership approved.", "Success", JOptionPane.INFORMATION_MESSAGE);
                refreshAll();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Approve Failed", JOptionPane.ERROR_MESSAGE);
            }
        });
        reject.addActionListener(e -> {
            try {
                head.rejectMember(request.getRequestId());
                JOptionPane.showMessageDialog(this, "Membership rejected.", "Success", JOptionPane.INFORMATION_MESSAGE);
                refreshAll();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Reject Failed", JOptionPane.ERROR_MESSAGE);
            }
        });
        buttons.add(reject);
        buttons.add(approve);

        card.add(header, BorderLayout.NORTH);
        card.add(stack(info, id), BorderLayout.CENTER);
        card.add(buttons, BorderLayout.SOUTH);
        return card;
    }

    private JComponent memberCard(Student member) {
        RoundedPanel card = new RoundedPanel(22, CARD_BG);
        card.setBorder(new EmptyBorder(18, 18, 18, 18));
        card.setLayout(new BorderLayout());

        JLabel title = new JLabel(member.getName());
        title.setFont(new Font("SansSerif", Font.BOLD, 17));
        title.setForeground(TEXT);

        JLabel badge = badge(member.getStudentId());
        badge.setForeground(PRIMARY);
        badge.setBackground(new Color(235, 239, 255));

        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        header.add(title, BorderLayout.WEST);
        header.add(badge, BorderLayout.EAST);

        JPanel info = new JPanel(new GridLayout(0, 1, 0, 6));
        info.setOpaque(false);
        info.add(detailRow("Email", member.getEmail()));
        info.add(detailRow("Programme", member.getProgramme()));

        JButton remove = secondaryButton("Remove Member");
        remove.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(this,
                    "Remove " + member.getName() + " from this society?",
                    "Confirm Remove", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
            if (confirm != JOptionPane.YES_OPTION) {
                return;
            }
            try {
                head.removeMember(member.getUserId());
                JOptionPane.showMessageDialog(this, "Member removed.", "Success", JOptionPane.INFORMATION_MESSAGE);
                refreshAll();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Remove Failed", JOptionPane.ERROR_MESSAGE);
            }
        });

        JPanel footer = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        footer.setOpaque(false);
        footer.add(remove);

        card.add(header, BorderLayout.NORTH);
        card.add(info, BorderLayout.CENTER);
        card.add(footer, BorderLayout.SOUTH);
        return card;
    }

    private JComponent eventCard(Event event) {
        RoundedPanel card = new RoundedPanel(22, CARD_BG);
        card.setBorder(new EmptyBorder(18, 18, 18, 18));
        card.setLayout(new BorderLayout());

        JLabel title = new JLabel(event.getTitle());
        title.setFont(new Font("SansSerif", Font.BOLD, 17));
        title.setForeground(TEXT);
        JLabel badge = badge(event.getCurrentParticipants() + "/" + event.getMaxParticipants());

        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        header.add(title, BorderLayout.WEST);
        header.add(badge, BorderLayout.EAST);

        JPanel info = new JPanel(new GridLayout(0, 1, 0, 6));
        info.setOpaque(false);
        info.add(detailRow("Date", event.getDate()));
        info.add(detailRow("Venue", event.getVenue()));
        info.add(detailRow("Event ID", event.getEventId().substring(0, 8)));

        JPanel footer = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        footer.setOpaque(false);
        JButton edit = secondaryButton("Edit");
        JButton delete = primaryButton("Delete");
        edit.addActionListener(e -> openEventEditor(event));
        delete.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(this,
                    "Delete \"" + event.getTitle() + "\"?",
                    "Confirm Delete", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
            if (confirm != JOptionPane.YES_OPTION) {
                return;
            }
            try {
                head.deleteEvent(event.getEventId());
                JOptionPane.showMessageDialog(this, "Event deleted.", "Success", JOptionPane.INFORMATION_MESSAGE);
                refreshAll();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Delete Failed", JOptionPane.ERROR_MESSAGE);
            }
        });
        footer.add(edit);
        footer.add(delete);

        card.add(header, BorderLayout.NORTH);
        card.add(info, BorderLayout.CENTER);
        card.add(footer, BorderLayout.SOUTH);
        return card;
    }

    private void openEventEditor(Event event) {
        JDialog dialog = new JDialog(this, "Edit Event", true);
        dialog.setSize(520, 420);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new BorderLayout());

        RoundedPanel card = new RoundedPanel(20, Color.WHITE);
        card.setBorder(new EmptyBorder(22, 22, 22, 22));
        card.setLayout(new GridBagLayout());

        JTextField title = styledField();
        JTextField date = styledField();
        JTextField venue = styledField();
        JTextField max = styledField();
        title.setText(event.getTitle());
        date.setText(event.getDate());
        venue.setText(event.getVenue());
        max.setText(String.valueOf(event.getMaxParticipants()));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;
        gbc.gridy = 0;
        addRow(card, gbc, "Title", title);
        gbc.gridy++;
        addRow(card, gbc, "Date", date);
        gbc.gridy++;
        addRow(card, gbc, "Venue", venue);
        gbc.gridy++;
        addRow(card, gbc, "Max Participants", max);

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        actions.setOpaque(false);
        JButton save = primaryButton("Save");
        JButton cancel = secondaryButton("Cancel");
        cancel.addActionListener(e -> dialog.dispose());
        save.addActionListener(e -> {
            try {
                int maxParticipants = Integer.parseInt(max.getText().trim());
                event.setTitle(title.getText().trim());
                event.setDate(date.getText().trim());
                event.setVenue(venue.getText().trim());
                event.setMaxParticipants(maxParticipants);
                head.updateEvent(event.getEventId(), event);
                JOptionPane.showMessageDialog(this, "Event updated.", "Success", JOptionPane.INFORMATION_MESSAGE);
                refreshAll();
                dialog.dispose();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(dialog, "Max participants must be a number.", "Edit Event", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(dialog, ex.getMessage(), "Edit Event", JOptionPane.ERROR_MESSAGE);
            }
        });
        actions.add(cancel);
        actions.add(save);

        dialog.add(card, BorderLayout.CENTER);
        dialog.add(actions, BorderLayout.SOUTH);
        dialog.setVisible(true);
    }

    private JComponent profileCard() {
        RoundedPanel card = new RoundedPanel(24, CARD_BG);
        card.setBorder(new EmptyBorder(24, 24, 24, 24));
        card.setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;

        JLabel header = new JLabel("Profile");
        header.setFont(new Font("SansSerif", Font.BOLD, 20));
        header.setForeground(TEXT);
        card.add(header, gbc);

        gbc.gridwidth = 1;
        gbc.gridy++;
        JTextField nameField = styledField();
        JTextField emailField = styledField();
        JPasswordField passwordField = new JPasswordField();
        styleField(passwordField);
        nameField.setText(head.getName());
        emailField.setText(head.getEmail());

        addRow(card, gbc, "Name", nameField);
        gbc.gridy++;
        addRow(card, gbc, "Email", emailField);
        gbc.gridy++;
        addRow(card, gbc, "New Password", passwordField);

        gbc.gridy++;
        gbc.gridwidth = 2;
        JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        actions.setOpaque(false);
        JButton save = primaryButton("Save Changes");
        JButton reset = secondaryButton("Reset");
        reset.addActionListener(e -> {
            nameField.setText(head.getName());
            emailField.setText(head.getEmail());
            passwordField.setText("");
        });
        save.addActionListener(e -> {
            try {
                String newName = nameField.getText().trim();
                String newEmail = emailField.getText().trim();
                String newPassword = new String(passwordField.getPassword());
                if (newName.isEmpty() || newEmail.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Name and email cannot be empty.", "Profile", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                if (!newPassword.isEmpty() && newPassword.length() < 6) {
                    JOptionPane.showMessageDialog(this, "Password must be at least 6 characters.", "Profile", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                head.updateProfile(newName, newEmail);
                if (!newPassword.isEmpty()) {
                    head.setPassword(newPassword);
                }
                welcomeLabel.setText("Welcome, " + head.getName());
                JOptionPane.showMessageDialog(this, "Profile updated.", "Success", JOptionPane.INFORMATION_MESSAGE);
                refreshAll();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Profile", JOptionPane.ERROR_MESSAGE);
            }
        });
        actions.add(reset);
        actions.add(save);
        card.add(actions, gbc);
        return card;
    }

    private JComponent detailRow(String label, String value) {
        JPanel row = new JPanel(new BorderLayout());
        row.setOpaque(false);
        JLabel left = new JLabel(label);
        left.setFont(new Font("SansSerif", Font.BOLD, 13));
        left.setForeground(TEXT);
        JLabel right = new JLabel(value);
        right.setFont(new Font("SansSerif", Font.PLAIN, 13));
        right.setForeground(MUTED);
        row.add(left, BorderLayout.WEST);
        row.add(right, BorderLayout.EAST);
        return row;
    }

    private JLabel badge(String text) {
        JLabel label = new JLabel(text);
        label.setOpaque(true);
        label.setBackground(new Color(235, 239, 255));
        label.setForeground(new Color(86, 70, 195));
        label.setBorder(new EmptyBorder(6, 12, 6, 12));
        label.setFont(new Font("SansSerif", Font.BOLD, 12));
        return label;
    }

    private JTextField styledField() {
        JTextField field = new JTextField();
        styleField(field);
        return field;
    }

    private void styleField(JTextField field) {
        field.setFont(new Font("SansSerif", Font.PLAIN, 13));
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(225, 227, 235), 1, true),
                new EmptyBorder(10, 12, 10, 12)));
        field.setBackground(new Color(252, 252, 255));
        field.setForeground(TEXT);
        field.setPreferredSize(new Dimension(420, 36));
    }

    private void addRow(JPanel parent, GridBagConstraints gbc, String label, JComponent field) {
        JLabel left = new JLabel(label);
        left.setForeground(TEXT);
        left.setFont(new Font("SansSerif", Font.PLAIN, 13));
        // left label (no horizontal expansion)
        gbc.weightx = 0.0;
        parent.add(left, gbc);
        // field stretches to fill remaining space
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        parent.add(field, gbc);
        gbc.gridx = 0;
        gbc.weightx = 0.0;
    }

    private JComponent stack(JComponent... components) {
        JPanel panel = new JPanel();
        panel.setOpaque(false);
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        for (JComponent component : components) {
            panel.add(component);
            panel.add(Box.createVerticalStrut(8));
        }
        return panel;
    }

    private JTextArea textArea(String text) {
        JTextArea area = new JTextArea(text);
        area.setEditable(false);
        area.setOpaque(false);
        area.setWrapStyleWord(true);
        area.setLineWrap(true);
        area.setForeground(MUTED);
        area.setFont(new Font("SansSerif", Font.PLAIN, 13));
        return area;
    }

    private JButton primaryButton(String text) {
        JButton button = new JButton(text);
        button.setFocusPainted(false);
        button.setBackground(PRIMARY);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("SansSerif", Font.BOLD, 13));
        button.setBorder(BorderFactory.createEmptyBorder(10, 16, 10, 16));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return button;
    }

    private JButton secondaryButton(String text) {
        JButton button = new JButton(text);
        button.setFocusPainted(false);
        button.setBackground(new Color(237, 240, 250));
        button.setForeground(TEXT);
        button.setFont(new Font("SansSerif", Font.BOLD, 13));
        button.setBorder(BorderFactory.createEmptyBorder(10, 16, 10, 16));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return button;
    }

    private static class RoundedPanel extends JPanel {
        private final int arc;
        private final Color fill;

        RoundedPanel(int arc, Color fill) {
            this.arc = arc;
            this.fill = fill;
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(fill);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), arc, arc);
            g2.dispose();
            super.paintComponent(g);
        }
    }
}
