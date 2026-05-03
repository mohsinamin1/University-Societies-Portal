import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.UUID;

/**
 * RegisterGUI - Student registration form
 * FR-01: Student registration
 */
public class RegisterGUI extends JFrame {
    private JTextField nameField;
    private JTextField emailField;
    private JPasswordField passwordField;
    private JPasswordField confirmPasswordField;
    private JTextField studentIdField;
    private JTextField programmeField;
    private JButton registerButton;
    private JButton cancelButton;

    public RegisterGUI() {
        setTitle("Student Registration");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(620, 560);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new GridBagLayout());
        mainPanel.setBackground(new Color(240, 240, 240));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 10, 8, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Title
        JLabel titleLabel = new JLabel("Student Registration");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        mainPanel.add(titleLabel, gbc);

        // Name
        gbc.gridwidth = 1;
        gbc.gridy = 1;
        gbc.gridx = 0;
        mainPanel.add(new JLabel("Full Name:"), gbc);
        nameField = new JTextField(20);
        nameField.setPreferredSize(new Dimension(420, 36));
        gbc.gridx = 1;
        mainPanel.add(nameField, gbc);

        // Email
        gbc.gridy = 2;
        gbc.gridx = 0;
        mainPanel.add(new JLabel("Email:"), gbc);
        emailField = new JTextField(20);
        emailField.setPreferredSize(new Dimension(420, 36));
        gbc.gridx = 1;
        mainPanel.add(emailField, gbc);

        // Password
        gbc.gridy = 3;
        gbc.gridx = 0;
        mainPanel.add(new JLabel("Password:"), gbc);
        passwordField = new JPasswordField(20);
        passwordField.setPreferredSize(new Dimension(420, 36));
        gbc.gridx = 1;
        mainPanel.add(passwordField, gbc);

        // Confirm Password
        gbc.gridy = 4;
        gbc.gridx = 0;
        mainPanel.add(new JLabel("Confirm Password:"), gbc);
        confirmPasswordField = new JPasswordField(20);
        confirmPasswordField.setPreferredSize(new Dimension(420, 36));
        gbc.gridx = 1;
        mainPanel.add(confirmPasswordField, gbc);

        // Student ID
        gbc.gridy = 5;
        gbc.gridx = 0;
        mainPanel.add(new JLabel("Student ID:"), gbc);
        studentIdField = new JTextField(20);
        studentIdField.setPreferredSize(new Dimension(420, 36));
        gbc.gridx = 1;
        mainPanel.add(studentIdField, gbc);

        // Programme
        gbc.gridy = 6;
        gbc.gridx = 0;
        mainPanel.add(new JLabel("Programme:"), gbc);
        programmeField = new JTextField(20);
        programmeField.setPreferredSize(new Dimension(420, 36));
        gbc.gridx = 1;
        mainPanel.add(programmeField, gbc);

        // Buttons
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(new Color(240, 240, 240));

        registerButton = new JButton("Register");
        registerButton.setPreferredSize(new Dimension(100, 35));
        registerButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleRegistration();
            }
        });
        buttonPanel.add(registerButton);

        cancelButton = new JButton("Cancel");
        cancelButton.setPreferredSize(new Dimension(100, 35));
        cancelButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
        buttonPanel.add(cancelButton);

        gbc.gridx = 0;
        gbc.gridy = 7;
        gbc.gridwidth = 2;
        mainPanel.add(buttonPanel, gbc);

        add(mainPanel);
        setVisible(true);
    }

    /**
     * Handle student registration
     */
    private void handleRegistration() {
        String name = nameField.getText().trim();
        String email = emailField.getText().trim();
        String password = new String(passwordField.getPassword());
        String confirmPassword = new String(confirmPasswordField.getPassword());
        String studentId = studentIdField.getText().trim();
        String programme = programmeField.getText().trim();

        // Validation
        if (name.isEmpty() || email.isEmpty() || password.isEmpty() || studentId.isEmpty() || programme.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in all fields", 
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!password.equals(confirmPassword)) {
            JOptionPane.showMessageDialog(this, "Passwords do not match", 
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (password.length() < 6) {
            JOptionPane.showMessageDialog(this, "Password must be at least 6 characters", 
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (DataStore.getInstance().userExists(email)) {
            JOptionPane.showMessageDialog(this, "Email already registered", 
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            String userId = UUID.randomUUID().toString();
            Student student = new Student(userId, studentId, name, email, password, programme);
            DataStore.getInstance().addUser(student);

            JOptionPane.showMessageDialog(this, "Registration successful! You can now login.", 
                    "Success", JOptionPane.INFORMATION_MESSAGE);
            dispose();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(), 
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
