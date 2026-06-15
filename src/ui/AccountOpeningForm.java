package ui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.*;

public class AccountOpeningForm extends JFrame {
    
    // Form components
    private JTextField firstNameField, lastNameField, otherNameField;
    private JTextField emailField, phoneField, ninField;
    private JTextField occupationField, employerField, nextOfKinField;
    private JTextField nextOfKinPhoneField;
    private JTextArea addressArea;
    private JComboBox<String> accountTypeCombo, genderCombo, maritalStatusCombo;
    private JComboBox<String> branchCombo, idTypeCombo;
    private JComboBox<String> dayCombo, monthCombo, yearCombo;
    private JButton submitButton, clearButton, cancelButton;
    
    public AccountOpeningForm() {
        // Window setup
        setTitle("BANK OF UGANDA - ACCOUNT OPENING FORM");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(850, 750);
        setLocationRelativeTo(null); // Center on screen
        setResizable(false);
        
        // Main panel with scroll
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());
        
        // Form content panel
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new BoxLayout(formPanel, BoxLayout.Y_AXIS));
        formPanel.setBorder(new EmptyBorder(15, 20, 15, 20));
        
        // Header
        JLabel headerLabel = new JLabel("ACCOUNT OPENING FORM");
        headerLabel.setFont(new Font("Arial", Font.BOLD, 18));
        headerLabel.setForeground(new Color(0, 51, 102));
        headerLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        formPanel.add(headerLabel);
        formPanel.add(Box.createVerticalStrut(20));
        
        // === SECTION 1: PERSONAL INFORMATION ===
        formPanel.add(createSectionPanel("PERSONAL INFORMATION", createPersonalInfoPanel()));
        formPanel.add(Box.createVerticalStrut(10));
        
        // === SECTION 2: CONTACT DETAILS ===
        formPanel.add(createSectionPanel("CONTACT DETAILS", createContactPanel()));
        formPanel.add(Box.createVerticalStrut(10));
        
        // === SECTION 3: IDENTIFICATION ===
        formPanel.add(createSectionPanel("IDENTIFICATION", createIdentificationPanel()));
        formPanel.add(Box.createVerticalStrut(10));
        
        // === SECTION 4: EMPLOYMENT ===
        formPanel.add(createSectionPanel("EMPLOYMENT / OCCUPATION", createEmploymentPanel()));
        formPanel.add(Box.createVerticalStrut(10));
        
        // === SECTION 5: ACCOUNT DETAILS ===
        formPanel.add(createSectionPanel("ACCOUNT DETAILS", createAccountPanel()));
        formPanel.add(Box.createVerticalStrut(10));
        
        // === SECTION 6: NEXT OF KIN ===
        formPanel.add(createSectionPanel("NEXT OF KIN", createNextOfKinPanel()));
        formPanel.add(Box.createVerticalStrut(20));
        
        // === BUTTONS ===
        JPanel buttonPanel = createButtonPanel();
        formPanel.add(buttonPanel);
        
        // Wrap in scroll pane
        JScrollPane scrollPane = new JScrollPane(formPanel);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        
        // Footer
        JLabel footerLabel = new JLabel("© 2026 Bank of Uganda | All information is confidential", JLabel.CENTER);
        footerLabel.setFont(new Font("Arial", Font.ITALIC, 10));
        footerLabel.setBorder(new EmptyBorder(5, 0, 5, 0));
        mainPanel.add(footerLabel, BorderLayout.SOUTH);
        
        add(mainPanel);
        setVisible(true);
    }
    
    // Helper: Create a titled section panel
    private JPanel createSectionPanel(String title, JPanel content) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(0, 51, 102), 1),
            title,
            TitledBorder.LEFT,
            TitledBorder.TOP,
            new Font("Arial", Font.BOLD, 12),
            new Color(0, 51, 102)
        ));
        panel.add(content, BorderLayout.CENTER);
        panel.setMaximumSize(new Dimension(800, 200));
        return panel;
    }
    
    // Create form row helper
    private JPanel createFormRow(String label, JComponent field) {
        JPanel row = new JPanel(new BorderLayout(10, 5));
        JLabel jLabel = new JLabel(label + ":");
        jLabel.setPreferredSize(new Dimension(140, 25));
        jLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        row.add(jLabel, BorderLayout.WEST);
        row.add(field, BorderLayout.CENTER);
        row.setMaximumSize(new Dimension(750, 30));
        return row;
    }
    
    // === PERSONAL INFO ===
    private JPanel createPersonalInfoPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        
        firstNameField = new JTextField(20);
        lastNameField = new JTextField(20);
        otherNameField = new JTextField(20);
        genderCombo = new JComboBox<>(new String[]{"Select Gender", "Male", "Female"});
        maritalStatusCombo = new JComboBox<>(new String[]{"Select Status", "Single", "Married", "Divorced", "Widowed"});
        
        // Date of Birth
        JPanel dobPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        dayCombo = new JComboBox<>(getDays());
        monthCombo = new JComboBox<>(new String[]{"Month", "Jan", "Feb", "Mar", "Apr", "May", "Jun", 
                                                    "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"});
        yearCombo = new JComboBox<>(getYears());
        dobPanel.add(new JLabel("Date of Birth:"));
        dobPanel.add(dayCombo);
        dobPanel.add(monthCombo);
        dobPanel.add(yearCombo);
        
        panel.add(createFormRow("First Name", firstNameField));
        panel.add(createFormRow("Last Name", lastNameField));
        panel.add(createFormRow("Other Name", otherNameField));
        panel.add(createFormRow("Gender", genderCombo));
        panel.add(createFormRow("Marital Status", maritalStatusCombo));
        panel.add(dobPanel);
        
        return panel;
    }
    
    // === CONTACT ===
    private JPanel createContactPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        
        emailField = new JTextField(20);
        phoneField = new JTextField(20);
        addressArea = new JTextArea(3, 20);
        addressArea.setLineWrap(true);
        JScrollPane addressScroll = new JScrollPane(addressArea);
        addressScroll.setPreferredSize(new Dimension(200, 50));
        
        panel.add(createFormRow("Email", emailField));
        panel.add(createFormRow("Phone", phoneField));
        panel.add(createFormRow("Address", addressScroll));
        
        return panel;
    }
    
    // === IDENTIFICATION ===
    private JPanel createIdentificationPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        
        idTypeCombo = new JComboBox<>(new String[]{"Select ID Type", "National ID", "Passport", "Driver's License", "Voter's Card"});
        ninField = new JTextField(20);
        
        panel.add(createFormRow("ID Type", idTypeCombo));
        panel.add(createFormRow("NIN / ID Number", ninField));
        
        return panel;
    }
    
    // === EMPLOYMENT ===
    private JPanel createEmploymentPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        
        occupationField = new JTextField(20);
        employerField = new JTextField(20);
        
        panel.add(createFormRow("Occupation", occupationField));
        panel.add(createFormRow("Employer", employerField));
        
        return panel;
    }
    
    // === ACCOUNT DETAILS ===
    private JPanel createAccountPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        
        accountTypeCombo = new JComboBox<>(new String[]{"Select Account Type", "Savings", "Current", 
                                                          "Fixed Deposit", "Student", "Joint"});
        branchCombo = new JComboBox<>(new String[]{"Select Branch", "Kampala Main", "Jinja Road", 
                                                     "Entebbe", "Gulu", "Mbarara", "Mbale", "Fort Portal"});
        
        panel.add(createFormRow("Account Type", accountTypeCombo));
        panel.add(createFormRow("Branch", branchCombo));
        
        return panel;
    }
    
    // === NEXT OF KIN ===
    private JPanel createNextOfKinPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        
        nextOfKinField = new JTextField(20);
        nextOfKinPhoneField = new JTextField(20);
        
        panel.add(createFormRow("Full Name", nextOfKinField));
        panel.add(createFormRow("Phone", nextOfKinPhoneField));
        
        return panel;
    }
    
    // === BUTTONS ===
    private JPanel createButtonPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        
        submitButton = new JButton("SUBMIT APPLICATION");
        submitButton.setBackground(new Color(0, 102, 51));
        submitButton.setForeground(Color.WHITE);
        submitButton.setFont(new Font("Arial", Font.BOLD, 13));
        submitButton.setPreferredSize(new Dimension(180, 35));
        
        clearButton = new JButton("CLEAR FORM");
        clearButton.setBackground(new Color(204, 102, 0));
        clearButton.setForeground(Color.WHITE);
        clearButton.setFont(new Font("Arial", Font.BOLD, 13));
        clearButton.setPreferredSize(new Dimension(130, 35));
        
        cancelButton = new JButton("CANCEL");
        cancelButton.setBackground(new Color(153, 0, 0));
        cancelButton.setForeground(Color.WHITE);
        cancelButton.setFont(new Font("Arial", Font.BOLD, 13));
        cancelButton.setPreferredSize(new Dimension(100, 35));
        
        // Button actions
        submitButton.addActionListener(e -> submitForm());
        clearButton.addActionListener(e -> clearForm());
        cancelButton.addActionListener(e -> System.exit(0));
        
        panel.add(submitButton);
        panel.add(clearButton);
        panel.add(cancelButton);
        
        return panel;
    }
    
    // Helper methods for combo boxes
    private String[] getDays() {
        String[] days = new String[32];
        days[0] = "Day";
        for (int i = 1; i <= 31; i++) days[i] = String.valueOf(i);
        return days;
    }
    
    private String[] getYears() {
        String[] years = new String[76];
        years[0] = "Year";
        int currentYear = 2026;
        for (int i = 1; i <= 75; i++) years[i] = String.valueOf(currentYear - 17 - i + 1);
        return years;
    }
    
    private void submitForm() {
        // Validation will go here later
        JOptionPane.showMessageDialog(this, "Form submitted successfully!\n(This is a placeholder - validation coming next)", 
                                      "Success", JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void clearForm() {
        firstNameField.setText("");
        lastNameField.setText("");
        otherNameField.setText("");
        emailField.setText("");
        phoneField.setText("");
        ninField.setText("");
        occupationField.setText("");
        employerField.setText("");
        nextOfKinField.setText("");
        nextOfKinPhoneField.setText("");
        addressArea.setText("");
        genderCombo.setSelectedIndex(0);
        maritalStatusCombo.setSelectedIndex(0);
        accountTypeCombo.setSelectedIndex(0);
        branchCombo.setSelectedIndex(0);
        idTypeCombo.setSelectedIndex(0);
        dayCombo.setSelectedIndex(0);
        monthCombo.setSelectedIndex(0);
        yearCombo.setSelectedIndex(0);
    }
}