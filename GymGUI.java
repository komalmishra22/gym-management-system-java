import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

public class GymGUI extends JFrame {
    private ArrayList<GymMember> members = new ArrayList<>();

    private JTextField idField, nameField, locationField, phoneField, emailField, referralSourceField;
    private JTextField paidAmountField, removalReasonField, trainerNameField;
    private JTextField regularPlanPriceField, premiumChargeField, discountAmountField;

    private JRadioButton maleBtn, femaleBtn;
    private ButtonGroup genderGroup;

    private JComboBox<String> dobYear, dobMonth, dobDay;
    private JComboBox<String> msYear, msMonth, msDay;
    private JComboBox<String> planComboBox;

    public GymGUI() {
        setTitle("Gym Management System");
        setSize(1000, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(new EmptyBorder(15, 15, 15, 15));
        mainPanel.setBackground(new Color(220, 234, 242)); // Light blue background

        mainPanel.add(createSection("Personal Information", createPersonalInfoPanel()));
        mainPanel.add(createSection("Membership Dates", createDatePanelGroup()));
        mainPanel.add(createSection("Membership Details", createMembershipPanel()));
        mainPanel.add(createSection("Actions", createButtonPanel()));

        JScrollPane scrollPane = new JScrollPane(mainPanel);
        add(scrollPane);

        setVisible(true);
    }

    private JPanel createSection(String title, JPanel content) {
        JPanel section = new JPanel(new BorderLayout());
        TitledBorder titledBorder = BorderFactory.createTitledBorder(title);
        titledBorder.setTitleColor(new Color(25, 55, 85)); // Dark blue title
        section.setBorder(titledBorder);
        section.setBackground(new Color(255, 255, 255)); // White background
        section.add(content, BorderLayout.CENTER);
        return section;
    }

    private JPanel createPersonalInfoPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = createGBC();
        panel.setBackground(new Color(255, 255, 255)); // White background

        idField = new JTextField(15); 
        nameField = new JTextField(15); 
        locationField = new JTextField(15);
        phoneField = new JTextField(15); 
        emailField = new JTextField(15); 
        referralSourceField = new JTextField(15);
        paidAmountField = new JTextField(15); 
        removalReasonField = new JTextField(15); 
        trainerNameField = new JTextField(15);
        regularPlanPriceField = new JTextField("6500", 15); 
        regularPlanPriceField.setEditable(false);
        premiumChargeField = new JTextField("50000", 15); 
        premiumChargeField.setEditable(false);
        discountAmountField = new JTextField("10%", 15); 
        discountAmountField.setEditable(false);

        // Set text field background and foreground colors
        JTextField[] fields = {idField, nameField, locationField, phoneField, emailField, 
                              referralSourceField, paidAmountField, removalReasonField, 
                              trainerNameField, regularPlanPriceField, premiumChargeField, 
                              discountAmountField};
        for (JTextField field : fields) {
            field.setBackground(new Color(240, 242, 245)); // Very light gray background
            field.setForeground(new Color(33, 37, 41)); // Dark gray text
        }

        maleBtn = new JRadioButton("Male"); 
        femaleBtn = new JRadioButton("Female");
        genderGroup = new ButtonGroup(); 
        genderGroup.add(maleBtn); 
        genderGroup.add(femaleBtn);
        maleBtn.setBackground(new Color(255, 255, 255)); // White background
        femaleBtn.setBackground(new Color(255, 255, 255)); // White background
        maleBtn.setForeground(new Color(33, 37, 41)); // Dark gray text
        femaleBtn.setForeground(new Color(33, 37, 41)); // Dark gray text

        planComboBox = new JComboBox<>(new String[]{"Basic", "Standard", "Deluxe"});
        planComboBox.addActionListener(e -> updatePlanPrice());
        planComboBox.setBackground(new Color(240, 242, 245)); // Very light gray background
        planComboBox.setForeground(new Color(33, 37, 41)); // Dark gray text

        addRow(panel, gbc, "Member ID:", idField);
        addRow(panel, gbc, "Name:", nameField);
        addRow(panel, gbc, "Location:", locationField);
        addRow(panel, gbc, "Phone:", phoneField);
        addRow(panel, gbc, "Email:", emailField);
        addRow(panel, gbc, "Gender:", createGenderPanel());
        addRow(panel, gbc, "Referral Source:", referralSourceField);
        addRow(panel, gbc, "Plan (Regular):", planComboBox);
        addRow(panel, gbc, "Trainer's Name (Premium):", trainerNameField);
        addRow(panel, gbc, "Paid Amount:", paidAmountField);
        addRow(panel, gbc, "Removal Reason:", removalReasonField);
        addRow(panel, gbc, "Regular Plan Price:", regularPlanPriceField);
        addRow(panel, gbc, "Premium Charge:", premiumChargeField);
        addRow(panel, gbc, "Discount %:", discountAmountField);

        return panel;
    }

    private void updatePlanPrice() {
        String selectedPlan = (String) planComboBox.getSelectedItem();
        double price = 0;
        
        switch (selectedPlan.toLowerCase()) {
            case "basic": price = 6500; break;
            case "standard": price = 12500; break;
            case "deluxe": price = 18500; break;
        }
        
        regularPlanPriceField.setText(String.valueOf(price));
    }

    private JPanel createDatePanelGroup() {
        JPanel panel = new JPanel(new GridLayout(2, 2, 10, 10));
        panel.setBackground(new Color(255, 255, 255)); // White background
        dobYear = new JComboBox<>(generateNumbers(1950, 2025));
        dobMonth = new JComboBox<>(generateNumbers(1, 12));
        dobDay = new JComboBox<>(generateNumbers(1, 31));
        msYear = new JComboBox<>(generateNumbers(2000, 2025));
        msMonth = new JComboBox<>(generateNumbers(1, 12));
        msDay = new JComboBox<>(generateNumbers(1, 31));

        JComboBox<?>[] combos = {dobYear, dobMonth, dobDay, msYear, msMonth, msDay};
        for (JComboBox<?> combo : combos) {
            combo.setBackground(new Color(240, 242, 245)); // Very light gray background
            combo.setForeground(new Color(33, 37, 41)); // Dark gray text
        }

        JLabel dobLabel = new JLabel("Date of Birth:");
        JLabel msLabel = new JLabel("Membership Start Date:");
        dobLabel.setForeground(new Color(33, 37, 41)); // Dark gray text
        msLabel.setForeground(new Color(33, 37, 41)); // Dark gray text

        panel.add(dobLabel);
        panel.add(createDatePanel(dobYear, dobMonth, dobDay));
        panel.add(msLabel);
        panel.add(createDatePanel(msYear, msMonth, msDay));

        return panel;
    }

    private JPanel createMembershipPanel() {
        JPanel panel = new JPanel();
        panel.setBackground(new Color(255, 255, 255)); // White background
        return panel;
    }

    private JPanel createButtonPanel() {
        JPanel panel = new JPanel(new GridLayout(4, 4, 10, 10));
        panel.setBackground(new Color(255, 255, 255)); // White background

        JButton addRegularBtn = new JButton("Add Regular Member");
        JButton addPremiumBtn = new JButton("Add Premium Member");
        JButton activateBtn = new JButton("Activate Membership");
        JButton deactivateBtn = new JButton("Deactivate Membership");
        JButton attendanceBtn = new JButton("Mark Attendance");
        JButton upgradePlanBtn = new JButton("Upgrade Plan");
        JButton calculateDiscountBtn = new JButton("Calculate Discount");
        JButton payDueAmountBtn = new JButton("Pay Due Amount");
        JButton revertRegularBtn = new JButton("Revert Regular Member");
        JButton revertPremiumBtn = new JButton("Revert Premium Member");
        JButton displayBtn = new JButton("Display Members");
        JButton saveToFileBtn = new JButton("Save to File");
        JButton readFromFileBtn = new JButton("Read from File");
        JButton clearBtn = new JButton("Clear");

        JButton[] buttons = {addRegularBtn, addPremiumBtn, activateBtn, deactivateBtn, 
                            attendanceBtn, upgradePlanBtn, calculateDiscountBtn, payDueAmountBtn, 
                            revertRegularBtn, revertPremiumBtn, displayBtn, saveToFileBtn, 
                            readFromFileBtn, clearBtn};
        for (JButton button : buttons) {
            button.setBackground(new Color(28, 126, 214)); // Deep blue background
            button.setForeground(Color.WHITE); // White text
            button.setOpaque(true);
            button.setBorderPainted(false);
        }

        addRegularBtn.addActionListener(e -> addRegularMember());
        addPremiumBtn.addActionListener(e -> addPremiumMember());
        activateBtn.addActionListener(e -> changeMembershipStatus(true));
        deactivateBtn.addActionListener(e -> changeMembershipStatus(false));
        attendanceBtn.addActionListener(e -> markAttendance());
        upgradePlanBtn.addActionListener(e -> upgradePlan());
        calculateDiscountBtn.addActionListener(e -> calculateDiscount());
        payDueAmountBtn.addActionListener(e -> payDueAmount());
        revertRegularBtn.addActionListener(e -> revertMember("regular"));
        revertPremiumBtn.addActionListener(e -> revertMember("premium"));
        displayBtn.addActionListener(e -> displayMembers());
        saveToFileBtn.addActionListener(e -> saveToFile());
        readFromFileBtn.addActionListener(e -> readFromFile());
        clearBtn.addActionListener(e -> clearFields());

        panel.add(addRegularBtn); panel.add(addPremiumBtn); panel.add(activateBtn); panel.add(deactivateBtn);
        panel.add(attendanceBtn); panel.add(upgradePlanBtn); panel.add(calculateDiscountBtn); panel.add(payDueAmountBtn);
        panel.add(revertRegularBtn); panel.add(revertPremiumBtn); panel.add(displayBtn); panel.add(saveToFileBtn);
        panel.add(readFromFileBtn); panel.add(clearBtn);

        return panel;
    }

    private void addRegularMember() {
        try {
            // Validate required fields
            if (idField.getText().trim().isEmpty() || nameField.getText().trim().isEmpty() ||
                locationField.getText().trim().isEmpty() || phoneField.getText().trim().isEmpty() ||
                emailField.getText().trim().isEmpty() || referralSourceField.getText().trim().isEmpty() ||
                (!maleBtn.isSelected() && !femaleBtn.isSelected())) {
                showMessage("All fields (ID, Name, Location, Phone, Email, Gender, Referral Source) must be filled.");
                return;
            }

            int id = Integer.parseInt(idField.getText().trim());
            if (memberExists(id)) {
                showMessage("Member ID already exists.");
                return;
            }

            String name = nameField.getText().trim();
            String location = locationField.getText().trim();
            String phone = phoneField.getText().trim();
            String email = emailField.getText().trim();
            String gender = maleBtn.isSelected() ? "Male" : "Female";
            String dob = dobYear.getSelectedItem() + "-" + dobMonth.getSelectedItem() + "-" + dobDay.getSelectedItem();
            String msDate = msYear.getSelectedItem() + "-" + msMonth.getSelectedItem() + "-" + msDay.getSelectedItem();
            String referral = referralSourceField.getText().trim();

            RegularMember rm = new RegularMember(id, name, location, phone, email, gender, dob, msDate, referral);
            String selectedPlan = (String) planComboBox.getSelectedItem();
            rm.upgradePlan(selectedPlan);
            members.add(rm);
            showMessage("Regular Member added successfully.");
        } catch (NumberFormatException e) {
            showMessage("Invalid ID format. Please enter a numeric ID.");
        } catch (Exception e) {
            showMessage("Error: " + e.getMessage());
        }
    }

    private void addPremiumMember() {
        try {
            int id = Integer.parseInt(idField.getText().trim());
            if (memberExists(id)) {
                showMessage("Member ID already exists.");
                return;
            }

            String name = nameField.getText().trim();
            String location = locationField.getText().trim();
            String phone = phoneField.getText().trim();
            String email = emailField.getText().trim();
            String gender = maleBtn.isSelected() ? "Male" : (femaleBtn.isSelected() ? "Female" : "");
            String dob = dobYear.getSelectedItem() + "-" + dobMonth.getSelectedItem() + "-" + dobDay.getSelectedItem();
            String msDate = msYear.getSelectedItem() + "-" + msMonth.getSelectedItem() + "-" + msDay.getSelectedItem();
            String trainer = trainerNameField.getText().trim();

            PremiumMember pm = new PremiumMember(id, name, location, phone, email, gender, dob, msDate, trainer);

            double amountPaid = Double.parseDouble(paidAmountField.getText().trim());
            pm.payDueAmount(amountPaid);
            members.add(pm);
            showMessage("Premium Member added successfully.");
        } catch (Exception e) {
            showMessage("Invalid input: " + e.getMessage());
        }
    }

    private void payDueAmount() {
        try {
            int id = Integer.parseInt(idField.getText().trim());
            double amount = Double.parseDouble(paidAmountField.getText().trim());
            
            GymMember member = findMemberById(id);
            if (member == null) {
                showMessage("Member ID not found.");
                return;
            }
            
            if (!(member instanceof PremiumMember)) {
                showMessage("Only premium members can pay due amounts.");
                return;
            }
            
            String result = ((PremiumMember) member).payDueAmount(amount);
            showMessage(result);
        } catch (NumberFormatException e) {
            showMessage("Invalid amount entered. Please enter a valid number.");
        } catch (Exception e) {
            showMessage("Error: " + e.getMessage());
        }
    }

    private void changeMembershipStatus(boolean activate) {
        try {
            int id = Integer.parseInt(idField.getText().trim());
            GymMember member = findMemberById(id);
             if (member == null) {
                showMessage("Member ID not found.");
                return;
            }

            if (activate) {
                member.activateMembership();
                showMessage("Membership activated.");
            } else {
                member.deactivateMembership();
                showMessage("Membership deactivated.");
            }
        } catch (Exception e) {
            showMessage("Invalid ID input.");
        }
    }

    private void markAttendance() {
        try {
            int id = Integer.parseInt(idField.getText().trim());
            GymMember member = findMemberById(id);
            if (member == null) {
                showMessage("Member ID not found.");
                return;
            }

            if (!member.isActiveStatus()) {
                showMessage("Membership is inactive. Activate it first.");
                return;
            }

            member.markAttendance();
            showMessage("Attendance marked successfully.");
        } catch (Exception e) {
            showMessage("Invalid ID input.");
        }
    }

    private void upgradePlan() {
        try {
            int id = Integer.parseInt(idField.getText().trim());
            GymMember member = findMemberById(id);
            
            if (member == null) {
                showMessage("Member ID not found.");
                return;
            }
            
            if (!(member instanceof RegularMember)) {
                showMessage("Only regular members can upgrade plans.");
                return;
            }
            
            if (!member.isActiveStatus()) {
                showMessage("Membership must be active to upgrade plan.");
                return;
            }
            
            String newPlan = (String) planComboBox.getSelectedItem();
            String result = ((RegularMember) member).upgradePlan(newPlan);
            showMessage(result);
        } catch (Exception e) {
            showMessage("Error: " + e.getMessage());
        }
    }

    private void calculateDiscount() {
        try {
            int id = Integer.parseInt(idField.getText().trim());
            GymMember member = findMemberById(id);
            
            if (member == null) {
                showMessage("Member ID not found.");
                return;
            }
            
            if (!(member instanceof PremiumMember)) {
                showMessage("Only premium members can calculate discounts.");
                return;
            }
            
            String result = ((PremiumMember) member).calculateDiscount();
            showMessage(result);
        } catch (Exception e) {
            showMessage("Error: " + e.getMessage());
        }
    }

    private void revertMember(String type) {
        try {
            int id = Integer.parseInt(idField.getText().trim());
            GymMember member = findMemberById(id);

            if (member == null) {
                showMessage("Member ID not found.");
                return;
            }

            String reason = removalReasonField.getText().trim();
            if (type.equals("regular") && member instanceof RegularMember) {
                ((RegularMember) member).revertRegularMember(reason);
                showMessage("Regular Member reverted.");
            } else if (type.equals("premium") && member instanceof PremiumMember) {
                ((PremiumMember) member).revertPremiumMember();
                showMessage("Premium Member reverted.");
            } else {
                showMessage("Invalid member type for this operation.");
            }
        } catch (Exception e) {
            showMessage("Invalid input.");
        }
    }

    private void displayMembers() {
        JTextArea area = new JTextArea(20, 60);
        JScrollPane scrollPane = new JScrollPane(area);
        StringBuilder output = new StringBuilder();

        for (GymMember member : members) {
            output.append("--------------------------------------------------\n");
            member.display();
            output.append(member.getClass().getSimpleName()).append(" - ID: ").append(member.getId()).append("\n");
            output.append("Name: ").append(member.getName()).append(", Active: ").append(member.isActiveStatus()).append("\n");
            output.append("Attendance: ").append(member.getAttendance()).append(", Points: ").append(member.getLoyaltyPoints()).append("\n");
            output.append("--------------------------------------------------\n");
        }

        area.setText(output.toString());
        area.setEditable(false);
        area.setBackground(new Color(240, 242, 245)); // Light gray background
        area.setForeground(new Color(33, 37, 41)); // Dark gray text
        JOptionPane.showMessageDialog(this, scrollPane, "All Members", JOptionPane.INFORMATION_MESSAGE);
    }

    private void saveToFile() {
        if (members.isEmpty()) {
            showMessage("No members to save. Please add members first.");
            return;
        }

        File file = new File("MemberDetails.txt");
        try (PrintWriter writer = new PrintWriter(new FileWriter(file))) {
            // Write header
            writer.println(String.format("%-5s %-15s %-15s %-15s %-25s %-20s %-10s %-10s %-10s %-15s %-10s %-15s %-15s %-15s",
                "ID", "Name", "Location", "Phone", "Email", "Membership Start Date",
                "Plan", "Price", "Attendance", "Loyalty Points", "Active Status",
                "Full Payment", "Discount Amount", "Net Amount Paid"));

            // Write each member's data
            for (GymMember member : members) {
                if (member instanceof RegularMember) {
                    RegularMember rm = (RegularMember) member;
                    writer.println(String.format("%-5d %-15s %-15s %-15s %-25s %-20s %-10s %-10.2f %-10d %-15.2f %-10s %-15s %-15s %-15s",
                        rm.getId(), 
                        rm.getName(), 
                        rm.getLocation(), 
                        rm.getPhone(), 
                        rm.getEmail(),
                        rm.getMembershipStartDate(), 
                        rm.getPlan(), 
                        rm.getPrice(), 
                        rm.getAttendance(),
                        rm.getLoyaltyPoints(), 
                        rm.isActiveStatus() ? "Active" : "Inactive",
                        "N/A", 
                        "N/A", 
                        "N/A"));
                } else if (member instanceof PremiumMember) {
                    PremiumMember pm = (PremiumMember) member;
                    writer.println(String.format("%-5d %-15s %-15s %-15s %-25s %-20s %-10s %-10.2f %-10d %-15.2f %-10s %-15s %-15.2f %-15.2f",
                        pm.getId(), 
                        pm.getName(), 
                        pm.getLocation(), 
                        pm.getPhone(), 
                        pm.getEmail(),
                        pm.getMembershipStartDate(), 
                        "Premium", 
                        50000.0, 
                        pm.getAttendance(),
                        pm.getLoyaltyPoints(), 
                        pm.isActiveStatus() ? "Active" : "Inactive",
                        pm.isFullPayment ? "Yes" : "No", 
                        pm.discountAmount, 
                        pm.paidAmount));
                }
            }
            showMessage("Member details saved successfully to: " + file.getAbsolutePath());
        } catch (IOException e) {
            showMessage("Error saving file: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private void readFromFile() {
        File file = new File("MemberDetails.txt");
        String filePath = file.getAbsolutePath();
        
        if (!file.exists()) {
            showMessage("File not found at:\n" + filePath + "\nPlease save data first.");
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            JTextArea area = new JTextArea(20, 80);
            JScrollPane scrollPane = new JScrollPane(area);
            area.setFont(new Font("Monospaced", Font.PLAIN, 12));
            area.setEditable(false);
            area.setBackground(new Color(240, 242, 245)); // Light gray background
            area.setForeground(new Color(33, 37, 41)); // Dark gray text

            StringBuilder content = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                content.append(line).append("\n");
            }

            if (content.length() == 0) {
                showMessage("File is empty: " + filePath);
            } else {
                area.setText(content.toString());
                JOptionPane.showMessageDialog(this, scrollPane, 
                    "Member Details from File", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (IOException e) {
            showMessage("Error reading file:\n" + e.getMessage() + "\nPath: " + filePath);
            e.printStackTrace();
        }
    }

    private JPanel createGenderPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panel.setBackground(new Color(255, 255, 255)); // White background
        panel.add(maleBtn); 
        panel.add(femaleBtn);
        return panel;
    }

    private JPanel createDatePanel(JComboBox<String> year, JComboBox<String> month, JComboBox<String> day) {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panel.setBackground(new Color(255, 255, 255)); // White background
        panel.add(year); 
        panel.add(month); 
        panel.add(day);
        return panel;
    }

    private GridBagConstraints createGBC() {
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;
        gbc.gridy = 0;
        return gbc;
    }

    private void addRow(JPanel panel, GridBagConstraints gbc, String label, Component comp) {
        gbc.gridx = 0; 
        JLabel jLabel = new JLabel(label);
        jLabel.setForeground(new Color(33, 37, 41)); // Dark gray text
        panel.add(jLabel, gbc);
        gbc.gridx = 1; 
        panel.add(comp, gbc);
        gbc.gridy++;
    }

    private String[] generateNumbers(int start, int end) {
        String[] numbers = new String[end - start + 1];
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = String.valueOf(start + i);
        }
        return numbers;
    }

    private void clearFields() {
        idField.setText(""); 
        nameField.setText(""); 
        locationField.setText(""); 
        phoneField.setText("");
        emailField.setText(""); 
        referralSourceField.setText(""); 
        paidAmountField.setText("");
        removalReasonField.setText(""); 
        trainerNameField.setText(""); 
        genderGroup.clearSelection();
        dobYear.setSelectedIndex(0); 
        dobMonth.setSelectedIndex(0); 
        dobDay.setSelectedIndex(0);
        msYear.setSelectedIndex(0); 
        msMonth.setSelectedIndex(0); 
        msDay.setSelectedIndex(0);
        planComboBox.setSelectedIndex(0);
        regularPlanPriceField.setText("6500");
    }

    private boolean memberExists(int id) {
        return members.stream().anyMatch(m -> m.getId() == id);
    }

    private GymMember findMemberById(int id) {
        for (GymMember m : members) {
            if (m.getId() == id) return m;
        }
        return null;
    }

    private void showMessage(String message) {
        JOptionPane.showMessageDialog(this, message);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new GymGUI());
    }
}