import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/**
 * Modern dashboard for administrators.
 */
public class AdminDashboardGUI extends JFrame {
    private final Admin admin;
    private final CardLayout cardLayout = new CardLayout();
    private final JPanel contentPanel = new JPanel(cardLayout);
    private final JLabel pageTitleLabel = new JLabel("Create Society");
    private final JLabel welcomeLabel;

    private final JPanel createPanel = new JPanel();
    private final JPanel managePanel = new JPanel();
    private final JPanel assignPanel = new JPanel();
    private final JPanel reportsPanel = new JPanel();
    private final JPanel profilePanel = new JPanel();

    private JButton createNav;
    private JButton manageNav;
    private JButton assignNav;
    private JButton reportsNav;
    private JButton profileNav;

    private static final Color PANEL_BG = new Color(245, 246, 252);
    private static final Color CARD_BG = Color.WHITE;
    private static final Color PRIMARY = new Color(111, 95, 222);
    private static final Color TEXT = new Color(34, 34, 45);
    private static final Color MUTED = new Color(106, 106, 122);

    public AdminDashboardGUI(Admin admin) {
        this.admin = admin;
        this.welcomeLabel = new JLabel("Welcome, " + admin.getName());

        setTitle("Admin Portal");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(1520, 860));
        setSize(1520, 860);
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

        JLabel icon = new JLabel("\u2699", SwingConstants.CENTER);
        icon.setFont(new Font("SansSerif", Font.PLAIN, 38));
        icon.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel title = new JLabel("Admin Portal", SwingConstants.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 20));
        title.setForeground(TEXT);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel("System controls", SwingConstants.CENTER);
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

        createNav = navButton("Create Society", e -> showCard("create", "Create Society"));
        manageNav = navButton("Manage Societies", e -> showCard("manage", "Manage Societies"));
        assignNav = navButton("Assign Head", e -> showCard("assign", "Assign Head"));
        reportsNav = navButton("Reports", e -> showCard("reports", "Reports"));
        profileNav = navButton("Profile", e -> showCard("profile", "Profile"));
        JButton logout = navButton("Logout", e -> {
            dispose();
            new LoginGUI();
        });
        logout.setForeground(new Color(190, 70, 70));

        nav.add(createNav);
        nav.add(Box.createVerticalStrut(8));
        nav.add(manageNav);
        nav.add(Box.createVerticalStrut(8));
        nav.add(assignNav);
        nav.add(Box.createVerticalStrut(8));
        nav.add(reportsNav);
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
        contentPanel.add(wrap(createPanel), "create");
        contentPanel.add(wrap(managePanel), "manage");
        contentPanel.add(wrap(assignPanel), "assign");
        contentPanel.add(wrap(reportsPanel), "reports");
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
        JButton[] buttons = {createNav, manageNav, assignNav, reportsNav, profileNav};
        for (JButton button : buttons) {
            button.setBackground(Color.WHITE);
            button.setForeground(TEXT);
            button.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(230, 231, 238), 1, true),
                    BorderFactory.createEmptyBorder(12, 14, 12, 14)));
        }
        JButton activeButton = switch (active) {
            case "manage" -> manageNav;
            case "assign" -> assignNav;
            case "reports" -> reportsNav;
            case "profile" -> profileNav;
            default -> createNav;
        };
        activeButton.setBackground(new Color(233, 229, 255));
        activeButton.setForeground(new Color(86, 70, 195));
    }

    private void refreshAll() {
        refreshCreate();
        refreshManage();
        refreshAssign();
        refreshReports();
        refreshProfile();
        showCard("create", "Create Society");
    }

    private void refreshVisible() {
        switch (pageTitleLabel.getText()) {
            case "Manage Societies" -> refreshManage();
            case "Assign Head" -> refreshAssign();
            case "Reports" -> refreshReports();
            case "Profile" -> refreshProfile();
            default -> refreshCreate();
        }
    }

    private void refreshCreate() {
        createPanel.removeAll();
        createPanel.setOpaque(false);
        createPanel.setLayout(new BorderLayout());

        RoundedPanel card = new RoundedPanel(24, CARD_BG);
        card.setBorder(new EmptyBorder(24, 24, 24, 24));
        card.setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;

        JLabel header = new JLabel("Create a new society");
        header.setFont(new Font("SansSerif", Font.BOLD, 20));
        header.setForeground(TEXT);
        card.add(header, gbc);

        gbc.gridwidth = 1;
        gbc.gridy++;
        JTextField nameField = styledField();
        JTextArea descArea = new JTextArea(5, 20);
        styleArea(descArea);

        addRow(card, gbc, "Society Name", nameField);
        gbc.gridy++;
        addTextAreaRow(card, gbc, "Description", descArea);

        gbc.gridy++;
        gbc.gridwidth = 2;
        JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        actions.setOpaque(false);
        JButton create = primaryButton("Create Society");
        create.addActionListener(e -> {
            try {
                String name = nameField.getText().trim();
                String description = descArea.getText().trim();
                if (name.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Society name cannot be empty.", "Create Society", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                admin.createSociety(name, description);
                JOptionPane.showMessageDialog(this, "Society created successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
                nameField.setText("");
                descArea.setText("");
                refreshAll();
                showCard("manage", "Manage Societies");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Create Society", JOptionPane.ERROR_MESSAGE);
            }
        });
        actions.add(create);
        card.add(actions, gbc);

        createPanel.add(card, BorderLayout.NORTH);
        createPanel.revalidate();
        createPanel.repaint();
    }

    private void refreshManage() {
        managePanel.removeAll();
        managePanel.setOpaque(false);
        managePanel.setLayout(new BorderLayout());

        List<Society> societies = DataStore.getInstance().getAllSocieties();
        if (societies.isEmpty()) {
            managePanel.add(emptyState("No societies yet", "Create one from the Create Society section."), BorderLayout.CENTER);
        } else {
            JPanel list = verticalList();
            for (Society society : societies) {
                list.add(societyCard(society));
                list.add(Box.createVerticalStrut(14));
            }
            managePanel.add(scroll(list), BorderLayout.CENTER);
        }
        managePanel.revalidate();
        managePanel.repaint();
    }

    private void refreshAssign() {
        assignPanel.removeAll();
        assignPanel.setOpaque(false);
        assignPanel.setLayout(new BorderLayout());

        RoundedPanel card = new RoundedPanel(24, CARD_BG);
        card.setBorder(new EmptyBorder(24, 24, 24, 24));
        card.setLayout(new GridBagLayout());

        List<Society> societies = DataStore.getInstance().getAllSocieties();
        List<User> users = DataStore.getInstance().getAllUsers();
        java.util.List<User> heads = users.stream().filter(u -> (u instanceof SocietyHead) || (u instanceof Student)).toList();

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;

        JLabel header = new JLabel("Assign a society head");
        header.setFont(new Font("SansSerif", Font.BOLD, 20));
        header.setForeground(TEXT);
        card.add(header, gbc);

        gbc.gridwidth = 1;
        gbc.gridy++;
        card.add(label("Select Society"), gbc);
        gbc.gridx = 1;
        JComboBox<Society> societyCombo = new JComboBox<>(societies.toArray(new Society[0]));
        styleCombo(societyCombo);
        card.add(societyCombo, gbc);

        gbc.gridx = 0;
        gbc.gridy++;
        card.add(label("Select Society Head"), gbc);
        gbc.gridx = 1;
        JComboBox<User> headCombo = new JComboBox<>(heads.toArray(new User[0]));
        styleCombo(headCombo);
        card.add(headCombo, gbc);

        gbc.gridx = 0;
        gbc.gridy++;
        gbc.gridwidth = 2;
        JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        actions.setOpaque(false);
        JButton assign = primaryButton("Assign Head");
        assign.addActionListener(e -> {
            try {
                Society society = (Society) societyCombo.getSelectedItem();
                User selectedHead = (User) headCombo.getSelectedItem();
                if (society == null || selectedHead == null) {
                    JOptionPane.showMessageDialog(this, "Please select both a society and a head.", "Assign Head", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                admin.assignHead(society.getSocietyId(), selectedHead.getUserId());
                JOptionPane.showMessageDialog(this, "Head assigned successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
                refreshAll();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Assign Head", JOptionPane.ERROR_MESSAGE);
            }
        });
        actions.add(assign);
        card.add(actions, gbc);

        assignPanel.add(card, BorderLayout.NORTH);
        assignPanel.revalidate();
        assignPanel.repaint();
    }

    private void refreshReports() {
        reportsPanel.removeAll();
        reportsPanel.setOpaque(false);
        reportsPanel.setLayout(new BorderLayout());

        Map<String, Object> reports = admin.viewReports();
        RoundedPanel card = new RoundedPanel(24, CARD_BG);
        card.setBorder(new EmptyBorder(24, 24, 24, 24));
        card.setLayout(new BorderLayout());

        JPanel stats = new JPanel(new GridLayout(1, 3, 16, 16));
        stats.setOpaque(false);
        stats.add(statCard("Students", String.valueOf(reports.get("studentCount"))));
        stats.add(statCard("Society Heads", String.valueOf(reports.get("societyHeadCount"))));
        stats.add(statCard("Societies", String.valueOf(reports.get("totalSocieties"))));

        JPanel body = new JPanel(new GridLayout(1, 2, 18, 18));
        body.setOpaque(false);
        body.add(mapCard("Member Counts", (Map<String, Integer>) reports.get("memberCounts")));
        body.add(mapCard("Event Participation", (Map<String, Integer>) reports.get("eventParticipation")));

        card.add(stats, BorderLayout.NORTH);
        card.add(Box.createVerticalStrut(18), BorderLayout.CENTER);
        card.add(body, BorderLayout.SOUTH);
        reportsPanel.add(scroll(wrapCard(card)), BorderLayout.CENTER);
        reportsPanel.revalidate();
        reportsPanel.repaint();
    }

    private void refreshProfile() {
        profilePanel.removeAll();
        profilePanel.setOpaque(false);
        profilePanel.setLayout(new BorderLayout());
        profilePanel.add(profileCard(), BorderLayout.NORTH);
        profilePanel.revalidate();
        profilePanel.repaint();
    }

    private JPanel wrapCard(JComponent card) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setOpaque(false);
        panel.add(card, BorderLayout.NORTH);
        return panel;
    }

    private JPanel verticalList() {
        JPanel list = new JPanel();
        list.setOpaque(false);
        list.setLayout(new BoxLayout(list, BoxLayout.Y_AXIS));
        return list;
    }

    private JScrollPane scroll(JPanel panel) {
        JScrollPane scroll = new JScrollPane(panel);
        scroll.setBorder(null);
        scroll.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        scroll.getVerticalScrollBar().setUnitIncrement(14);
        scroll.getViewport().setBackground(PANEL_BG);
        scroll.setBackground(PANEL_BG);
        return scroll;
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

    private JComponent societyCard(Society society) {
        RoundedPanel card = new RoundedPanel(22, CARD_BG);
        card.setBorder(new EmptyBorder(18, 18, 18, 18));
        card.setLayout(new BorderLayout());

        JLabel title = new JLabel(society.getName());
        title.setFont(new Font("SansSerif", Font.BOLD, 17));
        title.setForeground(TEXT);
        JLabel badge = badgeLabel(society.getMemberCount() + " members");

        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        header.add(title, BorderLayout.WEST);
        header.add(badge, BorderLayout.EAST);

        JPanel info = new JPanel(new GridLayout(0, 1, 0, 6));
        info.setOpaque(false);
        info.add(detailRow("Description", society.getDescription()));
        info.add(detailRow("Society ID", society.getSocietyId().substring(0, 8)));
        User headUser = society.getHeadId() != null ? DataStore.getInstance().getUser(society.getHeadId()) : null;
        info.add(detailRow("Head", headUser != null ? headUser.getName() : "Unassigned"));

        JButton delete = primaryButton("Delete Society");
        delete.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(this,
                    "Delete \"" + society.getName() + "\"? This will also remove its events.",
                    "Confirm Delete", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
            if (confirm != JOptionPane.YES_OPTION) {
                return;
            }
            try {
                admin.deleteSociety(society.getSocietyId());
                JOptionPane.showMessageDialog(this, "Society deleted.", "Success", JOptionPane.INFORMATION_MESSAGE);
                refreshAll();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Delete Society", JOptionPane.ERROR_MESSAGE);
            }
        });

        JPanel footer = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        footer.setOpaque(false);
        footer.add(delete);

        card.add(header, BorderLayout.NORTH);
        card.add(info, BorderLayout.CENTER);
        card.add(footer, BorderLayout.SOUTH);
        return card;
    }

    private JComponent statCard(String label, String value) {
        RoundedPanel panel = new RoundedPanel(20, new Color(248, 249, 255));
        panel.setBorder(new EmptyBorder(20, 18, 20, 18));
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        JLabel l = new JLabel(label);
        l.setFont(new Font("SansSerif", Font.PLAIN, 13));
        l.setForeground(MUTED);
        JLabel v = new JLabel(value);
        v.setFont(new Font("SansSerif", Font.BOLD, 28));
        v.setForeground(TEXT);
        panel.add(l);
        panel.add(Box.createVerticalStrut(8));
        panel.add(v);
        return panel;
    }

    private JComponent mapCard(String title, Map<String, Integer> data) {
        RoundedPanel panel = new RoundedPanel(22, CARD_BG);
        panel.setBorder(new EmptyBorder(18, 18, 18, 18));
        panel.setLayout(new BorderLayout());

        JLabel header = new JLabel(title);
        header.setFont(new Font("SansSerif", Font.BOLD, 16));
        header.setForeground(TEXT);
        panel.add(header, BorderLayout.NORTH);

        JPanel list = new JPanel();
        list.setOpaque(false);
        list.setLayout(new BoxLayout(list, BoxLayout.Y_AXIS));
        if (data == null || data.isEmpty()) {
            list.add(detailRow("No data", "Nothing to show"));
        } else {
            for (Map.Entry<String, Integer> entry : data.entrySet()) {
                list.add(detailRow(entry.getKey(), String.valueOf(entry.getValue())));
                list.add(Box.createVerticalStrut(8));
            }
        }
        panel.add(list, BorderLayout.CENTER);
        return panel;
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
        nameField.setText(admin.getName());
        emailField.setText(admin.getEmail());

        addRow(card, gbc, "Name", nameField);
        gbc.gridy++;
        addRow(card, gbc, "Email", emailField);
        gbc.gridy++;
        addRow(card, gbc, "New Password", passwordField);
        gbc.gridy++;
        addRow(card, gbc, "Admin Level", readOnlyField(String.valueOf(admin.getAdminLevel())));

        gbc.gridy++;
        gbc.gridwidth = 2;
        JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        actions.setOpaque(false);
        JButton save = primaryButton("Save Changes");
        JButton reset = secondaryButton("Reset");
        reset.addActionListener(e -> {
            nameField.setText(admin.getName());
            emailField.setText(admin.getEmail());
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
                admin.updateProfile(newName, newEmail);
                if (!newPassword.isEmpty()) {
                    admin.setPassword(newPassword);
                }
                welcomeLabel.setText("Welcome, " + admin.getName());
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

    private JLabel label(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("SansSerif", Font.PLAIN, 13));
        label.setForeground(TEXT);
        return label;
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

    private JTextField styledField() {
        JTextField field = new JTextField();
        styleField(field);
        return field;
    }

    private JTextField readOnlyField(String value) {
        JTextField field = styledField();
        field.setText(value);
        field.setEditable(false);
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

    private void styleField(JPasswordField field) {
        field.setFont(new Font("SansSerif", Font.PLAIN, 13));
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(225, 227, 235), 1, true),
                new EmptyBorder(10, 12, 10, 12)));
        field.setBackground(new Color(252, 252, 255));
        field.setForeground(TEXT);
    }

    private void styleArea(JTextArea area) {
        area.setFont(new Font("SansSerif", Font.PLAIN, 13));
        area.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(225, 227, 235), 1, true),
                new EmptyBorder(10, 12, 10, 12)));
        area.setBackground(new Color(252, 252, 255));
        area.setForeground(TEXT);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
    }

    private void styleCombo(JComboBox<?> combo) {
        combo.setFont(new Font("SansSerif", Font.PLAIN, 13));
        combo.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(225, 227, 235), 1, true),
                new EmptyBorder(8, 10, 8, 10)));
        combo.setBackground(new Color(252, 252, 255));
        combo.setPreferredSize(new Dimension(420, 36));
    }

    private void addRow(JPanel parent, GridBagConstraints gbc, String label, JComponent field) {
        JLabel left = new JLabel(label);
        left.setForeground(TEXT);
        left.setFont(new Font("SansSerif", Font.PLAIN, 13));
        parent.add(left, gbc);
        gbc.gridx = 1;
        parent.add(field, gbc);
        gbc.gridx = 0;
    }

    private void addTextAreaRow(JPanel parent, GridBagConstraints gbc, String label, JTextArea area) {
        JLabel left = new JLabel(label);
        left.setForeground(TEXT);
        left.setFont(new Font("SansSerif", Font.PLAIN, 13));
        parent.add(left, gbc);
        gbc.gridx = 1;
        parent.add(new JScrollPane(area), gbc);
        gbc.gridx = 0;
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

    private JLabel badgeLabel(String text) {
        JLabel label = new JLabel(text);
        label.setOpaque(true);
        label.setBackground(new Color(235, 239, 255));
        label.setForeground(new Color(86, 70, 195));
        label.setBorder(new EmptyBorder(6, 12, 6, 12));
        label.setFont(new Font("SansSerif", Font.BOLD, 12));
        return label;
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
