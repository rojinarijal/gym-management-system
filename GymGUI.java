import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.ArrayList;
import java.util.Calendar;
import javax.swing.*;
import javax.swing.border.*;

public class GymGUI {

    private JFrame frame;
    private ArrayList<GymMember> members = new ArrayList<>();

    // Light theme colors
    private Color bgColor = new Color(248, 248, 248); // Light gray
    private Color panelBgColor = new Color(255, 255, 255); // White
    private Color accentColor = new Color(0, 120, 212); // Blue
    private Color textColor = new Color(33, 33, 33); // Dark gray
    private Color secondaryTextColor = new Color(100, 100, 100); // Gray

    // Text fields
    private JTextField idField, nameField, locationField, phoneField, emailField,
            referralField, paidAmountField, removalReasonField, trainerField;
    private JTextField regularPriceField, premiumChargeField, discountField;

    // Radio buttons
    private JRadioButton maleRadio, femaleRadio;
    private ButtonGroup genderGroup;

    // Combo boxes for dates
    private JComboBox<Integer> dobYearComboBox, dobMonthComboBox, dobDayComboBox;
    private JComboBox<Integer> msYearComboBox, msMonthComboBox, msDayComboBox;

    // Combo box for plan
    private JComboBox<String> planCombo;

    // Status label
    private JLabel statusLabel;

    public GymGUI() {
        frame = new JFrame("Gym Management System - Light Theme");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1100, 700);
        frame.getContentPane().setBackground(bgColor);

        // Set custom look and feel properties
        UIManager.put("Panel.background", bgColor);
        UIManager.put("OptionPane.background", panelBgColor);
        UIManager.put("TextField.background", new Color(255, 255, 255));
        UIManager.put("TextField.foreground", textColor);
        UIManager.put("TextField.caretForeground", textColor);
        UIManager.put("ComboBox.background", new Color(255, 255, 255));
        UIManager.put("ComboBox.foreground", textColor);
        UIManager.put("Label.foreground", textColor);
        UIManager.put("RadioButton.foreground", textColor);
        UIManager.put("TitledBorder.titleColor", accentColor);

        // Initialize components
        initComponents();

        frame.setLocationRelativeTo(null); // Center on screen
        frame.setVisible(true);
    }

    private void initComponents() {
        // Create main split pane
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT);
        splitPane.setDividerLocation(750);
        splitPane.setDividerSize(5);
        splitPane.setBorder(BorderFactory.createEmptyBorder());

        // Left panel - Form
        JPanel formPanel = createFormPanel();
        JScrollPane formScrollPane = new JScrollPane(formPanel);
        formScrollPane.setBorder(BorderFactory.createEmptyBorder());
        formScrollPane.getViewport().setBackground(bgColor);

        // Right panel - Actions
        JPanel actionsPanel = createActionsPanel();
        JScrollPane actionsScrollPane = new JScrollPane(actionsPanel);
        actionsScrollPane.setBorder(BorderFactory.createEmptyBorder());
        actionsScrollPane.getViewport().setBackground(bgColor);

        // Add panels to split pane
        splitPane.setLeftComponent(formScrollPane);
        splitPane.setRightComponent(actionsScrollPane);

        // Add header panel
        JPanel headerPanel = createHeaderPanel();

        // Status bar at bottom
        JPanel statusBar = createStatusBar();

        // Add components to frame
        frame.setLayout(new BorderLayout());
        frame.add(headerPanel, BorderLayout.NORTH);
        frame.add(splitPane, BorderLayout.CENTER);
        frame.add(statusBar, BorderLayout.SOUTH);
    }

    private JPanel createHeaderPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(accentColor);
        panel.setPreferredSize(new Dimension(1100, 60));

        JLabel titleLabel = new JLabel("GYM MANAGEMENT SYSTEM");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(new Color(255, 255, 255));
        titleLabel.setHorizontalAlignment(JLabel.CENTER);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));

        panel.add(titleLabel, BorderLayout.CENTER);
        return panel;
    }

    private JPanel createFormPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(bgColor);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Initialize date combo boxes
        initializeDateComboBoxes();

        // Personal details section
        JPanel personalPanel = createSectionPanel("Personal Details");

        // Add form fields
        idField = createStyledTextField();
        nameField = createStyledTextField();
        locationField = createStyledTextField();
        phoneField = createStyledTextField();
        emailField = createStyledTextField();

        // Create a 2-column grid for personal details
        JPanel personalFieldsPanel = new JPanel(new GridLayout(0, 2, 15, 10));
        personalFieldsPanel.setBackground(panelBgColor);

        addLabelAndField(personalFieldsPanel, "ID:", idField);
        addLabelAndField(personalFieldsPanel, "Name:", nameField);
        addLabelAndField(personalFieldsPanel, "Location:", locationField);
        addLabelAndField(personalFieldsPanel, "Phone:", phoneField);
        addLabelAndField(personalFieldsPanel, "Email:", emailField);

        // Gender selection
        JPanel genderPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        genderPanel.setBackground(panelBgColor);
        JLabel genderLabel = new JLabel("Gender:");
        genderLabel.setForeground(textColor);
        maleRadio = new JRadioButton("Male");
        femaleRadio = new JRadioButton("Female");
        maleRadio.setForeground(textColor);
        femaleRadio.setForeground(textColor);
        maleRadio.setBackground(panelBgColor);
        femaleRadio.setBackground(panelBgColor);

        genderGroup = new ButtonGroup();
        genderGroup.add(maleRadio);
        genderGroup.add(femaleRadio);
        maleRadio.setSelected(true);

        genderPanel.add(genderLabel);
        genderPanel.add(maleRadio);
        genderPanel.add(femaleRadio);

        personalFieldsPanel.add(genderPanel);

        // Date panels for DOB and membership start
        JPanel datePanel = new JPanel(new GridLayout(2, 1, 0, 10));
        datePanel.setBackground(panelBgColor);

        // DOB panel
        JPanel dobPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        dobPanel.setBackground(panelBgColor);
        JLabel dobLabel = new JLabel("Date of Birth:");
        dobLabel.setForeground(textColor);
        dobPanel.add(dobLabel);

        styleComboBox(dobYearComboBox);
        styleComboBox(dobMonthComboBox);
        styleComboBox(dobDayComboBox);

        dobPanel.add(new JLabel("Year:"));
        ((JLabel) dobPanel.getComponent(1)).setForeground(textColor);
        dobPanel.add(dobYearComboBox);
        dobPanel.add(new JLabel("Month:"));
        ((JLabel) dobPanel.getComponent(3)).setForeground(textColor);
        dobPanel.add(dobMonthComboBox);
        dobPanel.add(new JLabel("Day:"));
        ((JLabel) dobPanel.getComponent(5)).setForeground(textColor);
        dobPanel.add(dobDayComboBox);

        // Membership start date panel
        JPanel msPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        msPanel.setBackground(panelBgColor);
        JLabel msLabel = new JLabel("Membership Start:");
        msLabel.setForeground(textColor);
        msPanel.add(msLabel);

        styleComboBox(msYearComboBox);
        styleComboBox(msMonthComboBox);
        styleComboBox(msDayComboBox);

        msPanel.add(new JLabel("Year:"));
        ((JLabel) msPanel.getComponent(1)).setForeground(textColor);
        msPanel.add(msYearComboBox);
        msPanel.add(new JLabel("Month:"));
        ((JLabel) msPanel.getComponent(3)).setForeground(textColor);
        msPanel.add(msMonthComboBox);
        msPanel.add(new JLabel("Day:"));
        ((JLabel) msPanel.getComponent(5)).setForeground(textColor);
        msPanel.add(msDayComboBox);

        datePanel.add(dobPanel);
        datePanel.add(msPanel);

        personalPanel.add(personalFieldsPanel, BorderLayout.CENTER);
        personalPanel.add(datePanel, BorderLayout.SOUTH);

        // Membership details section
        JPanel membershipPanel = createSectionPanel("Membership Details");

        // Create fields
        planCombo = new JComboBox<>(new String[]{"Basic", "Standard", "Deluxe"});
        styleComboBox(planCombo);
        referralField = createStyledTextField();
        trainerField = createStyledTextField();
        paidAmountField = createStyledTextField();
        removalReasonField = createStyledTextField();

        // Create a grid for membership details
        JPanel membershipFieldsPanel = new JPanel(new GridLayout(0, 2, 15, 10));
        membershipFieldsPanel.setBackground(panelBgColor);

        // Plan selection
        JPanel planPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        planPanel.setBackground(panelBgColor);
        JLabel planLabel = new JLabel("Plan:");
        planLabel.setForeground(textColor);
        planPanel.add(planLabel);
        planPanel.add(planCombo);

        membershipFieldsPanel.add(planPanel);
        membershipFieldsPanel.add(new JLabel()); // Empty space for layout

        addLabelAndField(membershipFieldsPanel, "Referral Source:", referralField);
        addLabelAndField(membershipFieldsPanel, "Trainer's Name:", trainerField);
        addLabelAndField(membershipFieldsPanel, "Paid Amount:", paidAmountField);
        addLabelAndField(membershipFieldsPanel, "Removal Reason:", removalReasonField);

        membershipPanel.add(membershipFieldsPanel, BorderLayout.CENTER);

        // Financial details section
        JPanel financialPanel = createSectionPanel("Financial Details");

        // Create fields
        regularPriceField = createStyledTextField();
        regularPriceField.setText("6500");
        regularPriceField.setEditable(false);

        premiumChargeField = createStyledTextField();
        premiumChargeField.setText("50000");
        premiumChargeField.setEditable(false);

        discountField = createStyledTextField();
        discountField.setText("0");
        discountField.setEditable(false);

        // Create grid for financial details
        JPanel financialFieldsPanel = new JPanel(new GridLayout(0, 2, 15, 10));
        financialFieldsPanel.setBackground(panelBgColor);

        addLabelAndField(financialFieldsPanel, "Regular Price:", regularPriceField);
        addLabelAndField(financialFieldsPanel, "Premium Charge:", premiumChargeField);
        addLabelAndField(financialFieldsPanel, "Discount:", discountField);

        financialPanel.add(financialFieldsPanel, BorderLayout.CENTER);

        // Add all sections to main panel
        panel.add(personalPanel);
        panel.add(Box.createRigidArea(new Dimension(0, 15)));
        panel.add(membershipPanel);
        panel.add(Box.createRigidArea(new Dimension(0, 15)));
        panel.add(financialPanel);

        return panel;
    }

    private JPanel createActionsPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(bgColor);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 20));

        // Member registration section
        JPanel registrationPanel = createSectionPanel("Member Registration");
        registrationPanel.setLayout(new GridLayout(0, 1, 0, 10));
        registrationPanel.setBorder(BorderFactory.createCompoundBorder(
                registrationPanel.getBorder(),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));

        JButton addRegularBtn = createStyledButton("Add Regular Member", e -> addRegularMember());
        JButton addPremiumBtn = createStyledButton("Add Premium Member", e -> addPremiumMember());
        JButton clearBtn = createStyledButton("Clear Fields", e -> clearFields());
        clearBtn.setBackground(new Color(120, 120, 120));

        registrationPanel.add(addRegularBtn);
        registrationPanel.add(addPremiumBtn);
        registrationPanel.add(clearBtn);

        // Member management section
        JPanel managementPanel = createSectionPanel("Member Management");
        managementPanel.setLayout(new GridLayout(0, 1, 0, 10));
        managementPanel.setBorder(BorderFactory.createCompoundBorder(
                managementPanel.getBorder(),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));

        JButton activateBtn = createStyledButton("Activate Membership", e -> activateMembership());
        JButton deactivateBtn = createStyledButton("Deactivate Membership", e -> deactivateMembership());
        JButton markAttendanceBtn = createStyledButton("Mark Attendance", e -> markAttendance());
        JButton displayBtn = createStyledButton("Display Members", e -> displayMembers());

        managementPanel.add(activateBtn);
        managementPanel.add(deactivateBtn);
        managementPanel.add(markAttendanceBtn);
        managementPanel.add(displayBtn);

        // Plan and payment section
        JPanel planPanel = createSectionPanel("Plan & Payment");
        planPanel.setLayout(new GridLayout(0, 1, 0, 10));
        planPanel.setBorder(BorderFactory.createCompoundBorder(
                planPanel.getBorder(),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));

        JButton upgradePlanBtn = createStyledButton("Upgrade Plan", e -> upgradePlan());
        JButton calculateDiscountBtn = createStyledButton("Calculate Discount", e -> calculateDiscount());
        JButton payDueBtn = createStyledButton("Pay Due Amount", e -> payDueAmount());
        JButton saveToFileBtn = createStyledButton("Save to File", e -> saveToFile());
        JButton readFromFileBtn = createStyledButton("Read from File", e -> readFromFile());

        planPanel.add(upgradePlanBtn);
        planPanel.add(calculateDiscountBtn);
        planPanel.add(payDueBtn);
        planPanel.add(saveToFileBtn);
        planPanel.add(readFromFileBtn);

        // Member removal section
        JPanel removalPanel = createSectionPanel("Member Removal");
        removalPanel.setLayout(new GridLayout(0, 1, 0, 10));
        removalPanel.setBorder(BorderFactory.createCompoundBorder(
                removalPanel.getBorder(),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));

        JButton revertRegularBtn = createStyledButton("Revert Regular Member", e -> revertRegularMember());
        JButton revertPremiumBtn = createStyledButton("Revert Premium Member", e -> revertPremiumMember());

        revertRegularBtn.setBackground(new Color(211, 47, 47)); // Red
        revertPremiumBtn.setBackground(new Color(211, 47, 47)); // Red

        removalPanel.add(revertRegularBtn);
        removalPanel.add(revertPremiumBtn);

        // Add all sections to main panel
        panel.add(registrationPanel);
        panel.add(Box.createRigidArea(new Dimension(0, 15)));
        panel.add(managementPanel);
        panel.add(Box.createRigidArea(new Dimension(0, 15)));
        panel.add(planPanel);
        panel.add(Box.createRigidArea(new Dimension(0, 15)));
        panel.add(removalPanel);

        return panel;
    }

    private JPanel createStatusBar() {
        JPanel statusBar = new JPanel(new BorderLayout());
        statusBar.setBackground(new Color(200, 200, 200));
        statusBar.setPreferredSize(new Dimension(1000, 25));

        statusLabel = new JLabel("  Ready");
        statusLabel.setForeground(textColor);
        statusLabel.setFont(new Font("Arial", Font.PLAIN, 12));

        statusBar.add(statusLabel, BorderLayout.WEST);

        return statusBar;
    }

    private JPanel createSectionPanel(String title) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(panelBgColor);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder(
                        BorderFactory.createLineBorder(accentColor, 1),
                        title,
                        TitledBorder.LEFT,
                        TitledBorder.TOP,
                        new Font("Arial", Font.BOLD, 14),
                        accentColor
                ),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));

        return panel;
    }

    private JTextField createStyledTextField() {
        JTextField field = new JTextField(15);
        field.setBackground(new Color(255, 255, 255));
        field.setForeground(textColor);
        field.setCaretColor(textColor);
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200)),
                BorderFactory.createEmptyBorder(5, 5, 5, 5)
        ));
        field.setFont(new Font("Arial", Font.PLAIN, 14));
        return field;
    }

    private JButton createStyledButton(String text, ActionListener listener) {
        JButton button = new JButton(text);
        button.addActionListener(listener);
        button.setBackground(accentColor);
        button.setForeground(textColor);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(button.getBackground().darker());
            }

            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(button.getBackground().brighter());
            }
        });

        return button;
    }

    private void styleComboBox(JComboBox<?> comboBox) {
        comboBox.setBackground(new Color(255, 255, 255));
        comboBox.setForeground(new Color(255, 255, 255));
        comboBox.setFont(new Font("Arial", Font.PLAIN, 14));
        comboBox.setForeground(Color.BLACK);
        ((JComponent) comboBox.getRenderer()).setOpaque(true);
    }

    private void addLabelAndField(JPanel panel, String labelText, JComponent field) {
        JLabel label = new JLabel(labelText);
        label.setForeground(textColor);
        label.setFont(new Font("Arial", Font.PLAIN, 14));
        panel.add(label);
        panel.add(field);
    }

    private void initializeDateComboBoxes() {
        // Initialize year combo boxes (from 1950 to current year)
        Integer[] years = new Integer[76]; // 1950 to 2025
        for (int i = 0; i < 76; i++) {
            years[i] = 1950 + i;
        }
        dobYearComboBox = new JComboBox<>(years);
        msYearComboBox = new JComboBox<>(years);

        // Initialize month combo boxes (1-12)
        Integer[] months = new Integer[12];
        for (int i = 0; i < 12; i++) {
            months[i] = i + 1;
        }
        dobMonthComboBox = new JComboBox<>(months);
        msMonthComboBox = new JComboBox<>(months);

        // Initialize day combo boxes (1-31)
        Integer[] days = new Integer[31];
        for (int i = 0; i < 31; i++) {
            days[i] = i + 1;
        }
        dobDayComboBox = new JComboBox<>(days);
        msDayComboBox = new JComboBox<>(days);

        // Set current date as default for membership start date
        Calendar cal = Calendar.getInstance();
        msYearComboBox.setSelectedItem(cal.get(Calendar.YEAR));
        msMonthComboBox.setSelectedItem(cal.get(Calendar.MONTH) + 1);
        msDayComboBox.setSelectedItem(cal.get(Calendar.DAY_OF_MONTH));
    }

    private void updateStatus(String message) {
        statusLabel.setText("  " + message);
    }

    // All the action methods
    private void addRegularMember() {
        try {
            int id = Integer.parseInt(idField.getText());

            // Check if ID already exists
            for (GymMember member : members) {
                if (member.getId() == id) {
                    JOptionPane.showMessageDialog(frame, "Member ID already exists!", "Error", JOptionPane.ERROR_MESSAGE);
                    updateStatus("Error: Member ID already exists");
                    return;
                }
            }

            String name = nameField.getText();
            String location = locationField.getText();
            String phone = phoneField.getText();
            String email = emailField.getText();

            // Validate required fields
            if (name.isEmpty() || location.isEmpty() || phone.isEmpty() || email.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Please fill all required fields!", "Error", JOptionPane.ERROR_MESSAGE);
                updateStatus("Error: Missing required fields");
                return;
            }

            // Get gender
            if (!maleRadio.isSelected() && !femaleRadio.isSelected()) {
                JOptionPane.showMessageDialog(frame, "Please select a gender!", "Error", JOptionPane.ERROR_MESSAGE);
                updateStatus("Error: No gender selected");
                return;
            }
            String gender = maleRadio.isSelected() ? "Male" : "Female";

            // Format DOB
            String dob = formatDate(
                    (Integer) dobYearComboBox.getSelectedItem(),
                    (Integer) dobMonthComboBox.getSelectedItem(),
                    (Integer) dobDayComboBox.getSelectedItem()
            );

            // Format membership start date
            String startDate = formatDate(
                    (Integer) msYearComboBox.getSelectedItem(),
                    (Integer) msMonthComboBox.getSelectedItem(),
                    (Integer) msDayComboBox.getSelectedItem()
            );

            String referral = referralField.getText();

            RegularMember newMember = new RegularMember(id, name, location, phone, email, gender, dob, startDate, referral);
            members.add(newMember);

            JOptionPane.showMessageDialog(frame, "Regular member added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            updateStatus("Regular member added successfully: ID " + id);
            clearFields();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(frame, "Invalid ID format!", "Error", JOptionPane.ERROR_MESSAGE);
            updateStatus("Error: Invalid ID format");
        }
    }

    private void addPremiumMember() {
        try {
            int id = Integer.parseInt(idField.getText());

            // Check if ID already exists
            for (GymMember member : members) {
                if (member.getId() == id) {
                    JOptionPane.showMessageDialog(frame, "Member ID already exists!", "Error", JOptionPane.ERROR_MESSAGE);
                    updateStatus("Error: Member ID already exists");
                    return;
                }
            }

            String name = nameField.getText();
            String location = locationField.getText();
            String phone = phoneField.getText();
            String email = emailField.getText();

            // Validate required fields
            if (name.isEmpty() || location.isEmpty() || phone.isEmpty() || email.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Please fill all required fields!", "Error", JOptionPane.ERROR_MESSAGE);
                updateStatus("Error: Missing required fields");
                return;
            }

            // Get gender
            if (!maleRadio.isSelected() && !femaleRadio.isSelected()) {
                JOptionPane.showMessageDialog(frame, "Please select a gender!", "Error", JOptionPane.ERROR_MESSAGE);
                updateStatus("Error: No gender selected");
                return;
            }
            String gender = maleRadio.isSelected() ? "Male" : "Female";

            // Format DOB
            String dob = formatDate(
                    (Integer) dobYearComboBox.getSelectedItem(),
                    (Integer) dobMonthComboBox.getSelectedItem(),
                    (Integer) dobDayComboBox.getSelectedItem()
            );

            // Format membership start date
            String startDate = formatDate(
                    (Integer) msYearComboBox.getSelectedItem(),
                    (Integer) msMonthComboBox.getSelectedItem(),
                    (Integer) msDayComboBox.getSelectedItem()
            );

            String trainer = trainerField.getText();
            if (trainer.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Please enter trainer's name!", "Error", JOptionPane.ERROR_MESSAGE);
                updateStatus("Error: Missing trainer's name");
                return;
            }

            PremiumMember newMember = new PremiumMember(id, name, location, phone, email, gender, dob, startDate, trainer);
            members.add(newMember);

            JOptionPane.showMessageDialog(frame, "Premium member added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            updateStatus("Premium member added successfully: ID " + id);
            clearFields();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(frame, "Invalid ID format!", "Error", JOptionPane.ERROR_MESSAGE);
            updateStatus("Error: Invalid ID format");
        }
    }

    private String formatDate(int year, int month, int day) {
        return year + "-" + String.format("%02d", month) + "-" + String.format("%02d", day);
    }

    private void activateMembership() {
        try {
            int id = Integer.parseInt(idField.getText());

            for (GymMember member : members) {
                if (member.getId() == id) {
                    member.activateMembership();
                    JOptionPane.showMessageDialog(frame, "Membership activated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                    updateStatus("Membership activated: ID " + id);
                    return;
                }
            }

            JOptionPane.showMessageDialog(frame, "Member not found!", "Error", JOptionPane.ERROR_MESSAGE);
            updateStatus("Error: Member not found");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(frame, "Invalid ID format!", "Error", JOptionPane.ERROR_MESSAGE);
            updateStatus("Error: Invalid ID format");
        }
    }

    private void deactivateMembership() {
        try {
            int id = Integer.parseInt(idField.getText());

            for (GymMember member : members) {
                if (member.getId() == id) {
                    member.deactivateMembership();
                    JOptionPane.showMessageDialog(frame, "Membership deactivated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                    updateStatus("Membership deactivated: ID " + id);
                    return;
                }
            }

            JOptionPane.showMessageDialog(frame, "Member not found!", "Error", JOptionPane.ERROR_MESSAGE);
            updateStatus("Error: Member not found");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(frame, "Invalid ID format!", "Error", JOptionPane.ERROR_MESSAGE);
            updateStatus("Error: Invalid ID format");
        }
    }

    private void markAttendance() {
        try {
            int id = Integer.parseInt(idField.getText());

            for (GymMember member : members) {
                if (member.getId() == id) {
                    if (member.getActiveStatus()) {
                        member.markAttendance();
                        JOptionPane.showMessageDialog(frame, "Attendance marked successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                        updateStatus("Attendance marked: ID " + id);
                    } else {
                        JOptionPane.showMessageDialog(frame, "Member is not active!", "Error", JOptionPane.ERROR_MESSAGE);
                        updateStatus("Error: Member is not active");
                    }
                    return;
                }
            }

            JOptionPane.showMessageDialog(frame, "Member not found!", "Error", JOptionPane.ERROR_MESSAGE);
            updateStatus("Error: Member not found");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(frame, "Invalid ID format!", "Error", JOptionPane.ERROR_MESSAGE);
            updateStatus("Error: Invalid ID format");
        }
    }

    private void upgradePlan() {
        try {
            int id = Integer.parseInt(idField.getText());
            String newPlan = (String) planCombo.getSelectedItem();

            for (GymMember member : members) {
                if (member.getId() == id && member instanceof RegularMember) {
                    RegularMember regularMember = (RegularMember) member;
                    if (regularMember.getActiveStatus()) {
                        String result = regularMember.upgradePlan(newPlan);
                        JOptionPane.showMessageDialog(frame, result, "Upgrade Plan", JOptionPane.INFORMATION_MESSAGE);

                        // Update price field
                        regularPriceField.setText(String.valueOf(regularMember.getPrice()));
                        updateStatus("Plan upgraded: ID " + id);
                    } else {
                        JOptionPane.showMessageDialog(frame, "Member is not active!", "Error", JOptionPane.ERROR_MESSAGE);
                        updateStatus("Error: Member is not active");
                    }
                    return;
                }
            }

            JOptionPane.showMessageDialog(frame, "Regular member not found!", "Error", JOptionPane.ERROR_MESSAGE);
            updateStatus("Error: Regular member not found");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(frame, "Invalid ID format!", "Error", JOptionPane.ERROR_MESSAGE);
            updateStatus("Error: Invalid ID format");
        }
    }

    private void calculateDiscount() {
        try {
            int id = Integer.parseInt(idField.getText());

            for (GymMember member : members) {
                if (member.getId() == id && member instanceof PremiumMember) {
                    PremiumMember premiumMember = (PremiumMember) member;
                    premiumMember.calculateDiscount();
                    discountField.setText(String.valueOf(premiumMember.getDiscountAmount()));
                    JOptionPane.showMessageDialog(frame, "Discount calculated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                    updateStatus("Discount calculated: ID " + id);
                    return;
                }
            }

            JOptionPane.showMessageDialog(frame, "Premium member not found!", "Error", JOptionPane.ERROR_MESSAGE);
            updateStatus("Error: Premium member not found");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(frame, "Invalid ID format!", "Error", JOptionPane.ERROR_MESSAGE);
            updateStatus("Error: Invalid ID format");
        }
    }

    private void revertRegularMember() {
        try {
            int id = Integer.parseInt(idField.getText());
            String reason = removalReasonField.getText();

            if (reason.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Please enter a removal reason!", "Error", JOptionPane.ERROR_MESSAGE);
                updateStatus("Error: No removal reason provided");
                return;
            }

            for (GymMember member : members) {
                if (member.getId() == id && member instanceof RegularMember) {
                    RegularMember regularMember = (RegularMember) member;
                    regularMember.revertRegularMember(reason);
                    JOptionPane.showMessageDialog(frame, "Regular member reverted successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                    updateStatus("Regular member reverted: ID " + id);
                    return;
                }
            }

            JOptionPane.showMessageDialog(frame, "Regular member not found!", "Error", JOptionPane.ERROR_MESSAGE);
            updateStatus("Error: Regular member not found");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(frame, "Invalid ID format!", "Error", JOptionPane.ERROR_MESSAGE);
            updateStatus("Error: Invalid ID format");
        }
    }

    private void revertPremiumMember() {
        try {
            int id = Integer.parseInt(idField.getText());

            for (GymMember member : members) {
                if (member.getId() == id && member instanceof PremiumMember) {
                    PremiumMember premiumMember = (PremiumMember) member;
                    premiumMember.revertPremiumMember();
                    JOptionPane.showMessageDialog(frame, "Premium member reverted successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                    updateStatus("Premium member reverted: ID " + id);
                    return;
                }
            }

            JOptionPane.showMessageDialog(frame, "Premium member not found!", "Error", JOptionPane.ERROR_MESSAGE);
            updateStatus("Error: Premium member not found");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(frame, "Invalid ID format!", "Error", JOptionPane.ERROR_MESSAGE);
            updateStatus("Error: Invalid ID format");
        }
    }

    private void payDueAmount() {
        try {
            int id = Integer.parseInt(idField.getText());
            double amount = Double.parseDouble(paidAmountField.getText());

            for (GymMember member : members) {
                if (member.getId() == id && member instanceof PremiumMember) {
                    PremiumMember premiumMember = (PremiumMember) member;
                    String result = premiumMember.payDueAmount(amount);
                    JOptionPane.showMessageDialog(frame, result, "Payment", JOptionPane.INFORMATION_MESSAGE);
                    updateStatus("Payment processed: ID " + id);
                    return;
                }
            }

            JOptionPane.showMessageDialog(frame, "Premium member not found!", "Error", JOptionPane.ERROR_MESSAGE);
            updateStatus("Error: Premium member not found");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(frame, "Invalid ID or amount format!", "Error", JOptionPane.ERROR_MESSAGE);
            updateStatus("Error: Invalid ID or amount format");
        }
    }

    private void saveToFile() {
        if (members.isEmpty()) {
            JOptionPane.showMessageDialog(frame, "No members to save!", "Information", JOptionPane.INFORMATION_MESSAGE);
            updateStatus("No members to save");
            return;
        }

        try (PrintWriter writer = new PrintWriter(new FileWriter("MemberDetails.txt"))) {
            // Write header
            writer.println(String.format("%-5s %-15s %-15s %-15s %-25s %-20s %-10s %-10s %-10s %-15s %-10s %-15s %-15s %-15s",
                    "ID", "Name", "Location", "Phone", "Email", "Membership Start", "Plan", "Price", "Attendance",
                    "Loyalty Points", "Active", "Full Payment", "Discount", "Paid Amount"));
            writer.println("-".repeat(200)); // Separator line

            // Write members
            for (GymMember member : members) {
                if (member instanceof RegularMember) {
                    RegularMember regularMember = (RegularMember) member;
                    writer.println(String.format("%-5d %-15s %-15s %-15s %-25s %-20s %-10s %-10.2f %-10d %-15.2f %-10b %-15s %-15s %-15s",
                            regularMember.getId(),
                            regularMember.getName(),
                            regularMember.getLocation(),
                            regularMember.getPhone(),
                            regularMember.getEmail(),
                            regularMember.getMembershipStartDate(),
                            regularMember.getPlan(),
                            regularMember.getPrice(),
                            regularMember.getAttendance(),
                            regularMember.getLoyaltyPoints(),
                            regularMember.getActiveStatus(),
                            "N/A", // Full payment not applicable to regular members
                            "N/A", // Discount not applicable to regular members
                            "N/A"  // Net amount not applicable to regular members
                    ));
                } else if (member instanceof PremiumMember) {
                    PremiumMember premiumMember = (PremiumMember) member;
                    writer.println(String.format("%-5d %-15s %-15s %-15s %-25s %-20s %-10s %-10.2f %-10d %-15.2f %-10b %-15b %-15.2f %-15.2f",
                            premiumMember.getId(),
                            premiumMember.getName(),
                            premiumMember.getLocation(),
                            premiumMember.getPhone(),
                            premiumMember.getEmail(),
                            premiumMember.getMembershipStartDate(),
                            "Premium", // Premium members don't have plans like regular members
                            premiumMember.getPremiumCharge(),
                            premiumMember.getAttendance(),
                            premiumMember.getLoyaltyPoints(),
                            premiumMember.getActiveStatus(),
                            premiumMember.getIsFullPayment(),
                            premiumMember.getDiscountAmount(),
                            premiumMember.getPaidAmount()
                    ));
                }
            }

            JOptionPane.showMessageDialog(frame, "Member details saved to MemberDetails.txt", "Success", JOptionPane.INFORMATION_MESSAGE);
            updateStatus("Member details saved to file successfully");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(frame, "Error saving to file: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            updateStatus("Error saving to file: " + e.getMessage());
        }
    }

    private void readFromFile() {
        File file = new File("MemberDetails.txt");

        if (!file.exists()) {
            JOptionPane.showMessageDialog(frame, "File MemberDetails.txt does not exist!", "Error", JOptionPane.ERROR_MESSAGE);
            updateStatus("Error: File not found");
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            StringBuilder fileContent = new StringBuilder();
            String line;

            // Read all lines from the file
            while ((line = reader.readLine()) != null) {
                fileContent.append(line).append("\n");
            }

            // Create a new frame to display the file content
            JFrame displayFrame = new JFrame("Member Details from File");
            displayFrame.setSize(1000, 600);
            displayFrame.setLocationRelativeTo(frame);
            displayFrame.getContentPane().setBackground(bgColor);

            JTextArea textArea = new JTextArea();
            textArea.setEditable(false);
            textArea.setBackground(panelBgColor);
            textArea.setForeground(textColor);
            textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
            textArea.setText(fileContent.toString());
            textArea.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

            JScrollPane scrollPane = new JScrollPane(textArea);
            scrollPane.setBorder(BorderFactory.createEmptyBorder());

            displayFrame.add(scrollPane);
            displayFrame.setVisible(true);
            updateStatus("Member details read from file successfully");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(frame, "Error reading from file: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            updateStatus("Error reading from file: " + e.getMessage());
        }
    }

    private void displayMembers() {
        if (members.isEmpty()) {
            JOptionPane.showMessageDialog(frame, "No members to display!", "Information", JOptionPane.INFORMATION_MESSAGE);
            updateStatus("No members to display");
            return;
        }

        // Create a new frame to display members
        JFrame displayFrame = new JFrame("Member Details");
        displayFrame.setSize(800, 600);
        displayFrame.setLocationRelativeTo(frame);
        displayFrame.getContentPane().setBackground(bgColor);

        JTabbedPane tabbedPane = new JTabbedPane();
        UIManager.put("TabbedPane.selected", panelBgColor);
        UIManager.put("TabbedPane.background", bgColor);
        UIManager.put("TabbedPane.foreground", textColor);

        // Regular Members Panel
        JPanel regularPanel = new JPanel(new BorderLayout());
        regularPanel.setBackground(bgColor);
        JTextArea regularTextArea = new JTextArea();
        regularTextArea.setEditable(false);
        regularTextArea.setBackground(panelBgColor);
        regularTextArea.setForeground(textColor);
        regularTextArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        regularTextArea.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Premium Members Panel
        JPanel premiumPanel = new JPanel(new BorderLayout());
        premiumPanel.setBackground(bgColor);
        JTextArea premiumTextArea = new JTextArea();
        premiumTextArea.setEditable(false);
        premiumTextArea.setBackground(panelBgColor);
        premiumTextArea.setForeground(textColor);
        premiumTextArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        premiumTextArea.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        StringBuilder regularSb = new StringBuilder();
        StringBuilder premiumSb = new StringBuilder();

        for (GymMember member : members) {
            if (member instanceof RegularMember) {
                RegularMember regularMember = (RegularMember) member;
                regularSb.append("Regular Member:\n");
                regularSb.append("ID: ").append(regularMember.getId()).append("\n");
                regularSb.append("Name: ").append(regularMember.getName()).append("\n");
                regularSb.append("Location: ").append(regularMember.getLocation()).append("\n");
                regularSb.append("Phone: ").append(regularMember.getPhone()).append("\n");
                regularSb.append("Email: ").append(regularMember.getEmail()).append("\n");
                regularSb.append("Gender: ").append(regularMember.getGender()).append("\n");
                regularSb.append("DOB: ").append(regularMember.getDOB()).append("\n");
                regularSb.append("Membership Start: ").append(regularMember.getMembershipStartDate()).append("\n");
                regularSb.append("Plan: ").append(regularMember.getPlan()).append("\n");
                regularSb.append("Price: ").append(regularMember.getPrice()).append("\n");
                regularSb.append("Attendance: ").append(regularMember.getAttendance()).append("\n");
                regularSb.append("Loyalty Points: ").append(regularMember.getLoyaltyPoints()).append("\n");
                regularSb.append("Active: ").append(regularMember.getActiveStatus()).append("\n");
                regularSb.append("Referral: ").append(regularMember.getReferralSource()).append("\n");
                regularSb.append("Eligible for Upgrade: ").append(regularMember.getIsEligibleForUpgrade()).append("\n");
                if (!regularMember.getRemovalReason().isEmpty()) {
                    regularSb.append("Removal Reason: ").append(regularMember.getRemovalReason()).append("\n");
                }
                regularSb.append("\n------------------------------\n\n");
            } else if (member instanceof PremiumMember) {
                PremiumMember premiumMember = (PremiumMember) member;
                premiumSb.append("Premium Member:\n");
                premiumSb.append("ID: ").append(premiumMember.getId()).append("\n");
                premiumSb.append("Name: ").append(premiumMember.getName()).append("\n");
                premiumSb.append("Location: ").append(premiumMember.getLocation()).append("\n");
                premiumSb.append("Phone: ").append(premiumMember.getPhone()).append("\n");
                premiumSb.append("Email: ").append(premiumMember.getEmail()).append("\n");
                premiumSb.append("Gender: ").append(premiumMember.getGender()).append("\n");
                premiumSb.append("DOB: ").append(premiumMember.getDOB()).append("\n");
                premiumSb.append("Membership Start: ").append(premiumMember.getMembershipStartDate()).append("\n");
                premiumSb.append("Premium Charge: ").append(premiumMember.getPremiumCharge()).append("\n");
                premiumSb.append("Paid Amount: ").append(premiumMember.getPaidAmount()).append("\n");
                premiumSb.append("Full Payment: ").append(premiumMember.getIsFullPayment()).append("\n");
                premiumSb.append("Discount: ").append(premiumMember.getDiscountAmount()).append("\n");
                premiumSb.append("Attendance: ").append(premiumMember.getAttendance()).append("\n");
                premiumSb.append("Loyalty Points: ").append(premiumMember.getLoyaltyPoints()).append("\n");
                premiumSb.append("Active: ").append(premiumMember.getActiveStatus()).append("\n");
                premiumSb.append("Trainer: ").append(premiumMember.getPersonalTrainer()).append("\n");
                premiumSb.append("\n------------------------------\n\n");
            }
        }

        regularTextArea.setText(regularSb.toString());
        premiumTextArea.setText(premiumSb.toString());

        JScrollPane regularScrollPane = new JScrollPane(regularTextArea);
        regularScrollPane.setBorder(BorderFactory.createEmptyBorder());
        regularScrollPane.getViewport().setBackground(panelBgColor);

        JScrollPane premiumScrollPane = new JScrollPane(premiumTextArea);
        premiumScrollPane.setBorder(BorderFactory.createEmptyBorder());
        premiumScrollPane.getViewport().setBackground(panelBgColor);

        regularPanel.add(regularScrollPane, BorderLayout.CENTER);
        premiumPanel.add(premiumScrollPane, BorderLayout.CENTER);

        tabbedPane.addTab("Regular Members", regularPanel);
        tabbedPane.addTab("Premium Members", premiumPanel);

        displayFrame.add(tabbedPane);
        displayFrame.setVisible(true);

        updateStatus("Displaying " + members.size() + " members");
    }

    private void clearFields() {
        // Clear all text fields
        idField.setText("");
        nameField.setText("");
        locationField.setText("");
        phoneField.setText("");
        emailField.setText("");
        referralField.setText("");
        trainerField.setText("");
        paidAmountField.setText("");
        removalReasonField.setText("");

        // Reset regular price field
        regularPriceField.setText("6500");

        // Reset premium charge field
        premiumChargeField.setText("50000");

        // Reset discount field
        discountField.setText("0");

        // Reset gender selection
        maleRadio.setSelected(true);

        // Reset plan combo
        planCombo.setSelectedIndex(0);

        // Reset date combo boxes
        dobYearComboBox.setSelectedIndex(0);
        dobMonthComboBox.setSelectedIndex(0);
        dobDayComboBox.setSelectedIndex(0);

        Calendar cal = Calendar.getInstance();
        msYearComboBox.setSelectedItem(cal.get(Calendar.YEAR));
        msMonthComboBox.setSelectedItem(cal.get(Calendar.MONTH) + 1);
        msDayComboBox.setSelectedItem(cal.get(Calendar.DAY_OF_MONTH));

        updateStatus("Fields cleared");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new GymGUI());
    }
}
