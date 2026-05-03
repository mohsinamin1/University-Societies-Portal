import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;

/**
 * Modern login screen for all users.
 */
public class LoginGUI extends JFrame {
    private JTextField emailField;
    private JPasswordField passwordField;
    private JComboBox<String> roleCombo;

    private static final Color PRIMARY = new Color(111, 95, 222);
    private static final Color PRIMARY_DARK = new Color(86, 70, 195);
    private static final Color BG = new Color(245, 246, 252);
    private static final Color TEXT = new Color(34, 34, 45);
    private static final Color MUTED = new Color(106, 106, 122);

    public LoginGUI() {
        setTitle("On-Campus Societies Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(1180, 720));
        setSize(1180, 720);
        setLocationRelativeTo(null);

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(BG);
        root.add(createHeroPanel(), BorderLayout.WEST);
        root.add(createFormPanel(), BorderLayout.CENTER);
        setContentPane(root);
        setVisible(true);
    }

    private JPanel createHeroPanel() {
        JPanel hero = new GradientPanel();
        hero.setPreferredSize(new Dimension(460, 0));
        hero.setLayout(new GridBagLayout());

        JPanel content = new JPanel();
        content.setOpaque(false);
        content.setBorder(new EmptyBorder(40, 38, 40, 38));
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));

        JLabel badge = new JLabel("University Life");
        badge.setForeground(Color.WHITE);
        badge.setOpaque(true);
        badge.setBackground(new Color(255, 255, 255, 38));
        badge.setBorder(new EmptyBorder(8, 14, 8, 14));
        badge.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel title = new JLabel("Societies Management System");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("SansSerif", Font.BOLD, 30));
        title.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel subtitle = new JLabel("Connect students, society heads, and admins in one polished workspace.");
        subtitle.setForeground(new Color(240, 240, 248));
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 16));
        subtitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel featureCard = new RoundedPanel(26, new Color(255, 255, 255, 28));
        featureCard.setLayout(new BoxLayout(featureCard, BoxLayout.Y_AXIS));
        featureCard.setBorder(new EmptyBorder(24, 24, 24, 24));
        featureCard.setAlignmentX(Component.LEFT_ALIGNMENT);

        featureCard.add(createFeatureLine("View and join societies"));
        featureCard.add(Box.createVerticalStrut(10));
        featureCard.add(createFeatureLine("Manage requests and members"));
        featureCard.add(Box.createVerticalStrut(10));
        featureCard.add(createFeatureLine("Track events and reports"));

        JPanel accountCard = new RoundedPanel(22, new Color(255, 255, 255, 24));
        accountCard.setLayout(new BoxLayout(accountCard, BoxLayout.Y_AXIS));
        accountCard.setBorder(new EmptyBorder(20, 20, 20, 20));
        accountCard.setAlignmentX(Component.LEFT_ALIGNMENT);
        accountCard.add(createSampleAccount("Admin", "admin@university.edu / admin123"));
        accountCard.add(Box.createVerticalStrut(8));
        accountCard.add(createSampleAccount("Society Head", "head@coding.com / head123"));
        accountCard.add(Box.createVerticalStrut(8));
        accountCard.add(createSampleAccount("Student", "alice@university.edu / pass123"));

        content.add(badge);
        content.add(Box.createVerticalStrut(22));
        content.add(title);
        content.add(Box.createVerticalStrut(14));
        content.add(subtitle);
        content.add(Box.createVerticalStrut(28));
        content.add(featureCard);
        content.add(Box.createVerticalStrut(20));
        content.add(accountCard);

        hero.add(content);
        return hero;
    }

    private JPanel createFormPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(BG);
        panel.setBorder(new EmptyBorder(26, 26, 26, 26));

        RoundedPanel card = new RoundedPanel(28, Color.WHITE);
        card.setLayout(new GridBagLayout());
        card.setBorder(new EmptyBorder(34, 34, 34, 34));
        card.setPreferredSize(new Dimension(560, 560));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 0, 10, 0);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;

        JLabel heading = new JLabel("Welcome back");
        heading.setFont(new Font("SansSerif", Font.BOLD, 26));
        heading.setForeground(TEXT);
        card.add(heading, gbc);

        gbc.gridy++;
        JLabel hint = new JLabel("Sign in to continue to your portal.");
        hint.setFont(new Font("SansSerif", Font.PLAIN, 14));
        hint.setForeground(MUTED);
        card.add(hint, gbc);

        gbc.gridwidth = 1;
        gbc.gridy++;
        gbc.insets = new Insets(18, 0, 6, 0);
        card.add(label("Email address"), gbc);

        gbc.gridy++;
        gbc.insets = new Insets(0, 0, 10, 0);
        emailField = new JTextField();
        styleField(emailField);
        card.add(emailField, gbc);

        gbc.gridy++;
        gbc.insets = new Insets(10, 0, 6, 0);
        card.add(label("Password"), gbc);

        gbc.gridy++;
        gbc.insets = new Insets(0, 0, 10, 0);
        passwordField = new JPasswordField();
        styleField(passwordField);
        card.add(passwordField, gbc);

        gbc.gridy++;
        gbc.insets = new Insets(10, 0, 6, 0);
        card.add(label("Role"), gbc);

        gbc.gridy++;
        gbc.insets = new Insets(0, 0, 18, 0);
        roleCombo = new JComboBox<>(new String[]{"Student", "SocietyHead", "Admin"});
        styleCombo(roleCombo);
        card.add(roleCombo, gbc);

        JButton loginButton = new JButton("Login");
        stylePrimaryButton(loginButton);
        loginButton.addActionListener(this::handleLogin);

        JButton registerButton = new JButton("Create Student Account");
        styleSecondaryButton(registerButton);
        registerButton.addActionListener(e -> new RegisterGUI());

        gbc.gridy++;
        gbc.insets = new Insets(0, 0, 10, 0);
        card.add(loginButton, gbc);

        gbc.gridy++;
        card.add(registerButton, gbc);

        gbc.gridy++;
        gbc.insets = new Insets(18, 0, 0, 0);
        JLabel footer = new JLabel("Use the sample accounts shown on the left to explore the system.");
        footer.setFont(new Font("SansSerif", Font.PLAIN, 12));
        footer.setForeground(MUTED);
        card.add(footer, gbc);

        panel.add(card);
        return panel;
    }

    private JLabel createFeatureLine(String text) {
        JLabel label = new JLabel("• " + text);
        label.setForeground(Color.WHITE);
        label.setFont(new Font("SansSerif", Font.PLAIN, 14));
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        return label;
    }

    private JLabel createSampleAccount(String role, String credentials) {
        JLabel label = new JLabel(role + "  |  " + credentials);
        label.setForeground(new Color(242, 242, 250));
        label.setFont(new Font("SansSerif", Font.PLAIN, 12));
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        return label;
    }

    private JLabel label(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("SansSerif", Font.PLAIN, 13));
        label.setForeground(TEXT);
        return label;
    }

    private void styleField(JComponent field) {
        field.setFont(new Font("SansSerif", Font.PLAIN, 14));
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(225, 227, 235), 1, true),
                new EmptyBorder(12, 14, 12, 14)));
        field.setBackground(new Color(252, 252, 255));
        field.setForeground(TEXT);
        field.setPreferredSize(new Dimension(420, 44));
    }

    private void styleCombo(JComboBox<String> combo) {
        combo.setFont(new Font("SansSerif", Font.PLAIN, 14));
        combo.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(225, 227, 235), 1, true),
                new EmptyBorder(8, 10, 8, 10)));
        combo.setBackground(new Color(252, 252, 255));
        combo.setPreferredSize(new Dimension(420, 44));
    }

    private void stylePrimaryButton(JButton button) {
        button.setFocusPainted(false);
        button.setFont(new Font("SansSerif", Font.BOLD, 14));
        button.setBackground(PRIMARY);
        button.setForeground(Color.WHITE);
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        button.setBorder(BorderFactory.createEmptyBorder(12, 18, 12, 18));
        button.setPreferredSize(new Dimension(1, 46));
    }

    private void styleSecondaryButton(JButton button) {
        button.setFocusPainted(false);
        button.setFont(new Font("SansSerif", Font.BOLD, 13));
        button.setBackground(new Color(237, 240, 250));
        button.setForeground(TEXT);
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        button.setBorder(BorderFactory.createEmptyBorder(12, 18, 12, 18));
        button.setPreferredSize(new Dimension(1, 46));
    }

    private void handleLogin(ActionEvent event) {
        String email = emailField.getText().trim();
        String password = new String(passwordField.getPassword());
        String role = (String) roleCombo.getSelectedItem();

        if (email.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in all fields.", "Login Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            User user = DataStore.getInstance().getUserByEmail(email);
            if (user == null || !user.login(email, password)) {
                JOptionPane.showMessageDialog(this, "Invalid email or password.", "Login Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            boolean roleMatch = (role.equals("Student") && user instanceof Student)
                    || (role.equals("SocietyHead") && user instanceof SocietyHead)
                    || (role.equals("Admin") && user instanceof Admin);

            if (!roleMatch) {
                JOptionPane.showMessageDialog(this, "Selected role does not match this account.", "Login Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            dispose();
            if (user instanceof Student student) {
                new StudentDashboardGUI(student);
            } else if (user instanceof SocietyHead head) {
                new SocietyHeadDashboardGUI(head);
            } else if (user instanceof Admin admin) {
                new AdminDashboardGUI(admin);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Login Error", JOptionPane.ERROR_MESSAGE);
        }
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

    private static class GradientPanel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            GradientPaint paint = new GradientPaint(0, 0, new Color(88, 71, 197), getWidth(), getHeight(), new Color(123, 95, 232));
            g2.setPaint(paint);
            g2.fillRect(0, 0, getWidth(), getHeight());
            g2.dispose();
            super.paintComponent(g);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(LoginGUI::new);
    }
}
