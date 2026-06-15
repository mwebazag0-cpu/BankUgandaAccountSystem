package ui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.*;
import model.*;
import validation.Validator;
import utility.AccountNumberGenerator;
import utility.AgeCalculator;
import utility.BranchCodes;

public class AccountOpeningForm extends JFrame {
    
    // === FORM FIELDS ===
    private JTextField firstNameField, lastNameField, ninField, emailField, confirmEmailField;
    private JTextField phoneField, pinField, confirmPinField, openingDepositField;
    private JTextField secondNinField; // For Joint accounts
    private JComboBox<String> dayCombo, monthCombo, yearCombo;
    private JComboBox<String> accountTypeCombo, branchCombo;
    private JTextArea summaryArea;
    
    // === ERROR LABELS (inline validation) ===
    private JLabel firstNameError, lastNameError, ninError, emailError, confirmEmailError;
    private JLabel phoneError, pinError, confirmPinError, depositError, dobError;
    private JLabel secondNinError, accountTypeError, branchError;
    
    // === BUTTONS ===
    private JButton submitButton, resetButton;
    
    // === COLOURS ===
    private final Color BANK_BLUE = new Color(0, 51, 102);
    private final Color ERROR_RED = new Color(180, 0, 0);
    private final Color SUCCESS_GREEN = new Color(0, 102, 51);
    private final Color FIELD_BG = new Color(252, 252, 252);
    
    public AccountOpeningForm() {
        setTitle("FIRST BANK UGANDA - NEW ACCOUNT OPENING APPLICATION");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 800);
        setLocationRelativeTo(null);
        setResizable(true);
        setMinimumSize(new Dimension(850, 700));
        
        // Main split pane: form on top, summary on bottom
        JSplitPane splitPane = new JSplitPane(JSplitPane.VERTICAL_SPLIT);
        splitPane.setDividerLocation(580);
        splitPane.setResizeWeight(0.7);
        
        // Form panel (scrollable)
        JScrollPane formScroll = new JScrollPane(createFormPanel());
        formScroll.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        formScroll.getVerticalScrollBar().setUnitIncrement(16);
        
        // Summary panel
        JPanel summaryPanel = createSummaryPanel();
        
        splitPane.setTopComponent(formScroll);
        splitPane.setBottomComponent(summaryPanel);
        
        add(splitPane);
        
        // Setup dynamic DOB listener
        setupDobListeners();
        
        // Setup account type listener for Joint/second NIN
        setupAccountTypeListener();
        
        setVisible(true);
    }
    
    // ============================================================
    // MAIN FORM PANEL
    // ============================================================
    private JPanel createFormPanel() {
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(new EmptyBorder(15, 20, 15, 20));
        mainPanel.setBackground(Color.WHITE);
        
        // Bank Header
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(BANK_BLUE);
        headerPanel.setBorder(new EmptyBorder(15, 20, 15, 20));
        headerPanel.setMaximumSize(new Dimension(850, 70));
        
        JLabel headerTitle = new JLabel("FIRST BANK UGANDA");
        headerTitle.setFont(new Font("Arial", Font.BOLD, 22));
        headerTitle.setForeground(Color.WHITE);
        headerPanel.add(headerTitle, BorderLayout.WEST);
        
        JLabel headerSub = new JLabel("New Account Opening Application");
        headerSub.setFont(new Font("Arial", Font.PLAIN, 14));
        headerSub.setForeground(new Color(200, 200, 200));
        headerPanel.add(headerSub, BorderLayout.EAST);
        
        mainPanel.add(headerPanel);
        mainPanel.add(Box.createVerticalStrut(15));
        
        // === SECTION 1: PERSONAL DETAILS ===
        mainPanel.add(createSection("PERSONAL DETAILS", createPersonalPanel()));
        mainPanel.add(Box.createVerticalStrut(10));
        
        // === SECTION 2: CONTACT & SECURITY ===
        mainPanel.add(createSection("CONTACT & SECURITY", createContactSecurityPanel()));
        mainPanel.add(Box.createVerticalStrut(10));
        
        // === SECTION 3: DATE OF BIRTH ===
        mainPanel.add(createSection("DATE OF BIRTH", createDobPanel()));
        mainPanel.add(Box.createVerticalStrut(10));
        
        // === SECTION 4: ACCOUNT DETAILS ===
        mainPanel.add(createSection("ACCOUNT DETAILS", createAccountDetailsPanel()));
        mainPanel.add(Box.createVerticalStrut(10));
        
        // === SECTION 5: JOINT ACCOUNT (SECOND NIN) ===
        mainPanel.add(createSection("JOINT ACCOUNT - SECOND APPLICANT NIN", createJointPanel()));
        mainPanel.add(Box.createVerticalStrut(15));
        
        // === BUTTONS ===
        mainPanel.add(createButtonPanel());
        
        return mainPanel;
    }
    
    // ============================================================
    // SUMMARY PANEL
    // ============================================================
    private JPanel createSummaryPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(BANK_BLUE, 2),
            "Account Summary is Below:",
            TitledBorder.LEFT,
            TitledBorder.TOP,
            new Font("Arial", Font.BOLD, 13),
            BANK_BLUE
        ));
        panel.setBackground(Color.WHITE);
        
        summaryArea = new JTextArea();
        summaryArea.setEditable(false);
        summaryArea.setFont(new Font("Consolas", Font.PLAIN, 13));
        summaryArea.setBackground(new Color(245, 245, 245));
        summaryArea.setForeground(BANK_BLUE);
        summaryArea.setLineWrap(true);
        summaryArea.setWrapStyleWord(true);
        summaryArea.setText("(No submission yet. Fill the form and click Submit.)");
        
        JScrollPane scroll = new JScrollPane(summaryArea);
        scroll.setBorder(new EmptyBorder(5, 10, 5, 10));
        panel.add(scroll, BorderLayout.CENTER);
        
        return panel;
    }
    
    // ============================================================
    // SECTION HELPERS
    // ============================================================
    private JPanel createSection(String title, JPanel content) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(BANK_BLUE, 1),
            title,
            TitledBorder.LEFT,
            TitledBorder.TOP,
            new Font("Arial", Font.BOLD, 11),
            BANK_BLUE
        ));
        panel.setBackground(Color.WHITE);
        panel.add(content, BorderLayout.CENTER);
        panel.setMaximumSize(new Dimension(850, 200));
        return panel;
    }
    
    private JPanel createFormRow(String label, JComponent field, JLabel errorLabel) {
        JPanel row = new JPanel(new BorderLayout(10, 2));
        row.setBackground(Color.WHITE);
        row.setMaximumSize(new Dimension(820, 55));
        
        JLabel jLabel = new JLabel(label + ":");
        jLabel.setPreferredSize(new Dimension(140, 25));
        jLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        
        JPanel fieldPanel = new JPanel(new BorderLayout());
        fieldPanel.setBackground(Color.WHITE);
        fieldPanel.add(field, BorderLayout.CENTER);
        
        if (errorLabel != null) {
            errorLabel.setFont(new Font("Arial", Font.PLAIN, 10));
            errorLabel.setForeground(ERROR_RED);
            errorLabel.setPreferredSize(new Dimension(300, 15));
            fieldPanel.add(errorLabel, BorderLayout.SOUTH);
        }
        
        row.add(jLabel, BorderLayout.WEST);
        row.add(fieldPanel, BorderLayout.CENTER);
        return row;
    }
    
    // ============================================================
    // PERSONAL DETAILS PANEL
    // ============================================================
    private JPanel createPersonalPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(Color.WHITE);
        
        firstNameField = createTextField();
        lastNameField = createTextField();
        ninField = createTextField();
        ninField.setDocument(new JTextFieldLimit(14));
        
        firstNameError = new JLabel();
        lastNameError = new JLabel();
        ninError = new JLabel();
        
        panel.add(createFormRow("First Name", firstNameField, firstNameError));
        panel.add(createFormRow("Last Name", lastNameField, lastNameError));
        panel.add(createFormRow("National ID (NIN)", ninField, ninError));
        
        return panel;
    }
    
    // ============================================================
    // CONTACT & SECURITY PANEL
    // ============================================================
    private JPanel createContactSecurityPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(Color.WHITE);
        
        emailField = createTextField();
        confirmEmailField = createTextField();
        phoneField = createTextField();
        pinField = createJPasswordField();
        confirmPinField = createJPasswordField();
        
        emailError = new JLabel();
        confirmEmailError = new JLabel();
        phoneError = new JLabel();
        pinError = new JLabel();
        confirmPinError = new JLabel();
        
        panel.add(createFormRow("Email", emailField, emailError));
        panel.add(createFormRow("Confirm Email", confirmEmailField, confirmEmailError));
        panel.add(createFormRow("Phone (+256XXXXXXXXX)", phoneField, phoneError));
        panel.add(createFormRow("PIN (4-6 digits)", pinField, pinError));
        panel.add(createFormRow("Confirm PIN", confirmPinField, confirmPinError));
        
        return panel;
    }
    
    // ============================================================
    // DATE OF BIRTH PANEL
    // ============================================================
    private JPanel createDobPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(Color.WHITE);
        
        JPanel dobRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        dobRow.setBackground(Color.WHITE);
        
        // Populate years (1920-2010 to allow ages 16-106)
        String[] years = new String[92];
        years[0] = "Year";
        for (int i = 1; i <= 91; i++) years[i] = String.valueOf(2026 - 16 - i + 1);
        
        String[] months = {"Month", "January", "February", "March", "April", "May", "June",
                          "July", "August", "September", "October", "November", "December"};
        
        dayCombo = new JComboBox<>(new String[]{"Day"});
        monthCombo = new JComboBox<>(months);
        yearCombo = new JComboBox<>(years);
        
        dobRow.add(new JLabel("Date of Birth:"));
        dobRow.add(dayCombo);
        dobRow.add(monthCombo);
        dobRow.add(yearCombo);
        
        dobError = new JLabel();
        dobError.setFont(new Font("Arial", Font.PLAIN, 10));
        dobError.setForeground(ERROR_RED);
        
        panel.add(dobRow);
        
        JPanel errorPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        errorPanel.setBackground(Color.WHITE);
        errorPanel.add(dobError);
        panel.add(errorPanel);
        
        return panel;
    }
    
    // ============================================================
    // ACCOUNT DETAILS PANEL
    // ============================================================
    private JPanel createAccountDetailsPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(Color.WHITE);
        
        accountTypeCombo = new JComboBox<>(new String[]{"Select Account Type", "Savings", "Current", 
                                                          "Fixed Deposit", "Student", "Joint"});
        branchCombo = new JComboBox<>(new String[]{"Select Branch", "Kampala", "Gulu", "Mbarara", "Jinja", "Mbale"});
        openingDepositField = createTextField();
        openingDepositField.setDocument(new JTextFieldLimit(12)); // Limit deposit field
        
        accountTypeError = new JLabel();
        branchError = new JLabel();
        depositError = new JLabel();
        
        // Minimum deposit info label
        JLabel minDepositLabel = new JLabel("  Minimum: Savings=50,000 | Current=200,000 | Fixed=1,000,000 | Student=10,000 | Joint=100,000");
        minDepositLabel.setFont(new Font("Arial", Font.ITALIC, 10));
        minDepositLabel.setForeground(Color.GRAY);
        
        panel.add(createFormRow("Account Type", accountTypeCombo, accountTypeError));
        panel.add(createFormRow("Branch", branchCombo, branchError));
        panel.add(createFormRow("Opening Deposit (UGX)", openingDepositField, depositError));
        panel.add(minDepositLabel);
        
        return panel;
    }
    
    // ============================================================
    // JOINT ACCOUNT PANEL
    // ============================================================
    private JPanel createJointPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(Color.WHITE);
        
        secondNinField = createTextField();
        secondNinField.setDocument(new JTextFieldLimit(14));
        secondNinField.setEnabled(false); // Only enabled when Joint is selected
        
        secondNinError = new JLabel();
        
        JLabel infoLabel = new JLabel("  (Required only for Joint Accounts)");
        infoLabel.setFont(new Font("Arial", Font.ITALIC, 10));
        infoLabel.setForeground(Color.GRAY);
        
        panel.add(createFormRow("Second NIN", secondNinField, secondNinError));
        panel.add(infoLabel);
        
        return panel;
    }
    
    // ============================================================
    // BUTTON PANEL
    // ============================================================
    private JPanel createButtonPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        panel.setBackground(Color.WHITE);
        panel.setMaximumSize(new Dimension(850, 50));
        
        submitButton = new JButton("SUBMIT APPLICATION");
        submitButton.setBackground(SUCCESS_GREEN);
        submitButton.setForeground(Color.WHITE);
        submitButton.setFont(new Font("Arial", Font.BOLD, 13));
        submitButton.setPreferredSize(new Dimension(180, 38));
        submitButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        resetButton = new JButton("RESET FORM");
        resetButton.setBackground(new Color(180, 100, 0));
        resetButton.setForeground(Color.WHITE);
        resetButton.setFont(new Font("Arial", Font.BOLD, 13));
        resetButton.setPreferredSize(new Dimension(130, 38));
        resetButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        submitButton.addActionListener(e -> handleSubmit());
        resetButton.addActionListener(e -> handleReset());
        
        // Enter key triggers submit
        getRootPane().setDefaultButton(submitButton);
        
        panel.add(submitButton);
        panel.add(resetButton);
        
        return panel;
    }
    
    // ============================================================
    // DYNAMIC DOB LISTENERS
    // ============================================================
    private void setupDobListeners() {
        ActionListener dobListener = e -> updateDays();
        monthCombo.addActionListener(dobListener);
        yearCombo.addActionListener(dobListener);
    }
    
    private void updateDays() {
        int monthIndex = monthCombo.getSelectedIndex(); // 0="Month", 1=Jan, ..., 12=Dec
        String yearStr = (String) yearCombo.getSelectedItem();
        
        if (monthIndex == 0 || yearStr == null || yearStr.equals("Year")) {
            dayCombo.setModel(new DefaultComboBoxModel<>(new String[]{"Day"}));
            return;
        }
        
        int year = Integer.parseInt(yearStr);
        int daysInMonth;
        
        switch (monthIndex) {
            case 1: daysInMonth = 31; break;  // Jan
            case 2: daysInMonth = isLeapYear(year) ? 29 : 28; break; // Feb
            case 3: daysInMonth = 31; break;  // Mar
            case 4: daysInMonth = 30; break;  // Apr
            case 5: daysInMonth = 31; break;  // May
            case 6: daysInMonth = 30; break;  // Jun
            case 7: daysInMonth = 31; break;  // Jul
            case 8: daysInMonth = 31; break;  // Aug
            case 9: daysInMonth = 30; break;  // Sep
            case 10: daysInMonth = 31; break; // Oct
            case 11: daysInMonth = 30; break; // Nov
            case 12: daysInMonth = 31; break; // Dec
            default: daysInMonth = 31;
        }
        
        String[] days = new String[daysInMonth + 1];
        days[0] = "Day";
        for (int i = 1; i <= daysInMonth; i++) {
            days[i] = String.valueOf(i);
        }
        
        dayCombo.setModel(new DefaultComboBoxModel<>(days));
    }
    
    private boolean isLeapYear(int year) {
        return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
    }
    
    // ============================================================
    // ACCOUNT TYPE LISTENER (enable/disable second NIN)
    // ============================================================
    private void setupAccountTypeListener() {
        accountTypeCombo.addActionListener(e -> {
            String selected = (String) accountTypeCombo.getSelectedItem();
            secondNinField.setEnabled("Joint".equals(selected));
            if (!"Joint".equals(selected)) {
                secondNinField.setText("");
                secondNinError.setText("");
            }
        });
    }
    
    // ============================================================
    // HELPER METHODS
    // ============================================================
    private JTextField createTextField() {
        JTextField field = new JTextField(20);
        field.setFont(new Font("Arial", Font.PLAIN, 13));
        field.setBackground(FIELD_BG);
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(180, 180, 180)),
            BorderFactory.createEmptyBorder(3, 5, 3, 5)
        ));
        return field;
    }
    
    private JPasswordField createJPasswordField() {
        JPasswordField field = new JPasswordField(20);
        field.setFont(new Font("Arial", Font.PLAIN, 13));
        field.setBackground(FIELD_BG);
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(180, 180, 180)),
            BorderFactory.createEmptyBorder(3, 5, 3, 5)
        ));
        return field;
    }
    
    // ============================================================
    // VALIDATION & SUBMISSION
    // ============================================================
    private void handleSubmit() {
        clearAllErrors();
        StringBuilder errors = new StringBuilder();
        
        // Gather all values
        String firstName = firstNameField.getText().trim();
        String lastName = lastNameField.getText().trim();
        String nin = ninField.getText().trim();
        String email = emailField.getText().trim();
        String confirmEmail = confirmEmailField.getText().trim();
        String phone = phoneField.getText().trim();
        String pin = new String(((JPasswordField)pinField).getPassword()).trim();
        String confirmPin = new String(((JPasswordField)confirmPinField).getPassword()).trim();
        String depositStr = openingDepositField.getText().trim();
        String accountType = (String) accountTypeCombo.getSelectedItem();
        String branch = (String) branchCombo.getSelectedItem();
        String secondNin = secondNinField.getText().trim();
        
        int dayIdx = dayCombo.getSelectedIndex();
        int monthIdx = monthCombo.getSelectedIndex();
        String yearStr = (String) yearCombo.getSelectedItem();
        
        // === VALIDATE EACH FIELD ===
        
        // First Name
        if (firstName.isEmpty()) {
            firstNameError.setText("First name is required");
            errors.append("• First Name is required\n");
        } else if (!firstName.matches("[a-zA-Z]{2,30}")) {
            firstNameError.setText("Letters only, 2-30 characters");
            errors.append("• First Name: letters only, 2-30 characters\n");
        }
        
        // Last Name
        if (lastName.isEmpty()) {
            lastNameError.setText("Last name is required");
            errors.append("• Last Name is required\n");
        } else if (!lastName.matches("[a-zA-Z]{2,30}")) {
            lastNameError.setText("Letters only, 2-30 characters");
            errors.append("• Last Name: letters only, 2-30 characters\n");
        }
        
        // NIN
        if (nin.isEmpty()) {
            ninError.setText("NIN is required");
            errors.append("• NIN is required\n");
        } else if (!nin.matches("[A-Z0-9]{14}")) {
            ninError.setText("Exactly 14 chars, alphanumeric, UPPERCASE");
            errors.append("• NIN: exactly 14 alphanumeric, UPPERCASE\n");
        }
        
        // Email
        String emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
        if (email.isEmpty()) {
            emailError.setText("Email is required");
            errors.append("• Email is required\n");
        } else if (!email.matches(emailRegex)) {
            emailError.setText("Invalid email format");
            errors.append("• Email: invalid format\n");
        }
        
        // Confirm Email
        if (confirmEmail.isEmpty()) {
            confirmEmailError.setText("Confirm email is required");
            errors.append("• Confirm Email is required\n");
        } else if (!confirmEmail.equals(email)) {
            confirmEmailError.setText("Emails do not match");
            errors.append("• Emails do not match\n");
        }
        
        // Phone
        if (phone.isEmpty()) {
            phoneError.setText("Phone is required");
            errors.append("• Phone is required\n");
        } else if (!phone.matches("\\+256\\d{9}")) {
            phoneError.setText("Format: +256XXXXXXXXX (12 digits after +256)");
            errors.append("• Phone: must be +256XXXXXXXXX\n");
        }
        
        // PIN
        if (pin.isEmpty()) {
            pinError.setText("PIN is required");
            errors.append("• PIN is required\n");
        } else if (!pin.matches("\\d{4,6}")) {
            pinError.setText("Must be 4-6 digits");
            errors.append("• PIN: 4-6 digits only\n");
        } else if (pin.matches("(\\d)\\1{3,5}")) {
            pinError.setText("Cannot be all identical digits (e.g. 0000)");
            errors.append("• PIN: cannot be all identical digits\n");
        }
        
        // Confirm PIN
        if (confirmPin.isEmpty()) {
            confirmPinError.setText("Confirm PIN is required");
            errors.append("• Confirm PIN is required\n");
        } else if (!confirmPin.equals(pin)) {
            confirmPinError.setText("PINs do not match");
            errors.append("• PINs do not match\n");
        }
        
        // DOB
        int age = -1;
        boolean dobValid = true;
        if (dayIdx <= 0 || monthIdx <= 0 || yearStr == null || yearStr.equals("Year")) {
            dobError.setText("Complete date of birth required");
            errors.append("• Date of Birth: complete all fields\n");
            dobValid = false;
        } else {
            int day = Integer.parseInt((String) dayCombo.getSelectedItem());
            int month = monthIdx; // 1-12
            int year = Integer.parseInt(yearStr);
            age = AgeCalculator.calculateAge(year, month, day);
            if (age < 18 || age > 75) {
                dobError.setText("Age must be 18-75 (calculated: " + age + ")");
                errors.append("• Age must be 18-75 (calculated: " + age + ")\n");
                dobValid = false;
            }
        }
        
        // Account Type
        if (accountType == null || accountType.startsWith("Select")) {
            accountTypeError.setText("Select an account type");
            errors.append("• Account Type is required\n");
        }
        
        // Branch
        if (branch == null || branch.startsWith("Select")) {
            branchError.setText("Select a branch");
            errors.append("• Branch is required\n");
        }
        
        // Opening Deposit
        double deposit = 0;
        boolean depositValid = true;
        if (depositStr.isEmpty()) {
            depositError.setText("Opening deposit is required");
            errors.append("• Opening Deposit is required\n");
            depositValid = false;
        } else {
            try {
                deposit = Double.parseDouble(depositStr);
                if (deposit <= 0) {
                    depositError.setText("Must be a positive amount");
                    errors.append("• Opening Deposit must be positive\n");
                    depositValid = false;
                }
            } catch (NumberFormatException ex) {
                depositError.setText("Must be a valid number");
                errors.append("• Opening Deposit: numeric value required\n");
                depositValid = false;
            }
        }
        
        // Student age check
        if ("Student".equals(accountType) && dobValid && (age < 18 || age > 25)) {
            dobError.setText("Student account requires age 18-25 (calculated: " + age + ")");
            errors.append("• Student Account: age must be 18-25\n");
        }
        
        // Joint second NIN
        if ("Joint".equals(accountType)) {
            if (secondNin.isEmpty()) {
                secondNinError.setText("Second NIN required for Joint account");
                errors.append("• Joint Account: Second NIN is required\n");
            } else if (!secondNin.matches("[A-Z0-9]{14}")) {
                secondNinError.setText("Exactly 14 chars, alphanumeric, UPPERCASE");
                errors.append("• Second NIN: exactly 14 alphanumeric, UPPERCASE\n");
            }
        }
        
        // Minimum deposit by account type
        if (depositValid && accountType != null && !accountType.startsWith("Select")) {
            Account account = createAccountInstance(accountType);
            if (account != null && deposit < account.minimumDeposit()) {
                depositError.setText("Minimum deposit for " + accountType + " is " + 
                    String.format("%,.0f", account.minimumDeposit()) + " UGX");
                errors.append("• Minimum deposit for " + accountType + " is " + 
                    String.format("%,.0f", account.minimumDeposit()) + " UGX\n");
            }
        }
        
        // === IF ERRORS EXIST, SHOW THEM ===
        if (errors.length() > 0) {
            JOptionPane.showMessageDialog(this, 
                "Please fix the following errors:\n\n" + errors.toString(),
                "Validation Errors", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // === ALL VALID - GENERATE ACCOUNT & DISPLAY ===
        String branchCode = BranchCodes.getCode(branch);
        String accountNumber = AccountNumberGenerator.generate(branchCode);
        
        int day = Integer.parseInt((String) dayCombo.getSelectedItem());
        int month = monthIdx;
        int year = Integer.parseInt(yearStr);
        String dobFormatted = String.format("%04d-%02d-%02d", year, month, day);
        
        String summary = String.format(
            "ACC: %s | %s %s | %s | %s | DOB %s | %s | Deposit %,.0f | %s",
            accountNumber,
            lastName, firstName,
            accountType,
            branch,
            dobFormatted,
            phone,
            deposit,
            email
        );
        
        if ("Joint".equals(accountType)) {
            summary += " | Second NIN: " + secondNin;
        }
        
        summaryArea.setText(summary);
        summaryArea.setForeground(SUCCESS_GREEN);
        
        // TODO: Database append will go here
        
        JOptionPane.showMessageDialog(this,
            "Account Created Successfully!\n\nAccount Number: " + accountNumber,
            "Success",
            JOptionPane.INFORMATION_MESSAGE);
    }
    
    private Account createAccountInstance(String accountType) {
        switch (accountType) {
            case "Savings": return new SavingsAccount();
            case "Current": return new CurrentAccount();
            case "Fixed Deposit": return new FixedDepositAccount();
            case "Student": return new StudentAccount();
            case "Joint": return new JointAccount();
            default: return null;
        }
    }
    
    // ============================================================
    // RESET
    // ============================================================
    private void handleReset() {
        firstNameField.setText("");
        lastNameField.setText("");
        ninField.setText("");
        emailField.setText("");
        confirmEmailField.setText("");
        phoneField.setText("");
        pinField.setText("");
        confirmPinField.setText("");
        openingDepositField.setText("");
        secondNinField.setText("");
        secondNinField.setEnabled(false);
        
        dayCombo.setSelectedIndex(0);
        monthCombo.setSelectedIndex(0);
        yearCombo.setSelectedIndex(0);
        accountTypeCombo.setSelectedIndex(0);
        branchCombo.setSelectedIndex(0);
        
        clearAllErrors();
        summaryArea.setText("(No submission yet. Fill the form and click Submit.)");
        summaryArea.setForeground(BANK_BLUE);
    }
    
    private void clearAllErrors() {
        firstNameError.setText("");
        lastNameError.setText("");
        ninError.setText("");
        emailError.setText("");
        confirmEmailError.setText("");
        phoneError.setText("");
        pinError.setText("");
        confirmPinError.setText("");
        dobError.setText("");
        depositError.setText("");
        secondNinError.setText("");
        accountTypeError.setText("");
        branchError.setText("");
    }
    
    // ============================================================
    // JTextFieldLimit (for NIN length restriction)
    // ============================================================
    class JTextFieldLimit extends javax.swing.text.PlainDocument {
        private int limit;
        JTextFieldLimit(int limit) {
            super();
            this.limit = limit;
        }
        public void insertString(int offset, String str, javax.swing.text.AttributeSet attr) 
                throws javax.swing.text.BadLocationException {
            if (str == null) return;
            if ((getLength() + str.length()) <= limit) {
                super.insertString(offset, str.toUpperCase(), attr); // Force uppercase for NIN
            }
        }
    }
}