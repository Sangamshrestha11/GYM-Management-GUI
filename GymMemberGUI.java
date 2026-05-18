import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.ArrayList;


/**
 * GymMemberGUI class provides a graphical user interface to register, manage, and
 * perform actions on gym members (Regular or Premium)
 * gives user-friendly interface
 */
public class GymMemberGUI extends JFrame {
    private JTextField fullNameField, idField, contactField, emailField, trainerField, paymentField, referralField;
    private JComboBox<String> membershipTypeBox, gymBranchBox;
    private JTextArea infoDisplay;
    private JButton activateButton, deactivateButton, markAttendanceButton, payDueAmountButton;
    private JComboBox<String> dobDayBox, dobMonthBox, dobYearBox;
    private JComboBox<String> startDayBox, startMonthBox, startYearBox;
    private JRadioButton maleRadio, femaleRadio, otherRadio;
    private ButtonGroup genderGroup;
    private ArrayList<GymMember> memberList = new ArrayList<>();
    private GymMember selectedMember;
    private JButton calculateButton, upgradePlanButton, saveToFileButton, readFromFileButton;
       /**
     * Constructor initializes the GUI, sets layout, and attaches event listeners.
     */
    public GymMemberGUI() {
        setTitle("Fitness Center Member System");
        setSize(1000, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JPanel inputPanel = new JPanel(new GridLayout(0, 2, 10, 10));

        fullNameField = new JTextField();
        idField = new JTextField();
        contactField = new JTextField();
        emailField = new JTextField();
        trainerField = new JTextField();
        paymentField = new JTextField();
        referralField = new JTextField();
        
        

        membershipTypeBox = new JComboBox<>(new String[]{"Regular", "Premium"});
        gymBranchBox = new JComboBox<>(new String[]{"Dharan", "Itahari", "Damak", "Birtamode"});

        maleRadio = new JRadioButton("Male");
        femaleRadio = new JRadioButton("Female");
        otherRadio = new JRadioButton("Other");
        genderGroup = new ButtonGroup();
        genderGroup.add(maleRadio);
        genderGroup.add(femaleRadio);
        genderGroup.add(otherRadio);

        String[] days = new String[31];
        String[] months = {"Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"};
        String[] years = new String[100];
        for (int i = 0; i < 31; i++) days[i] = String.format("%02d", i + 1);
        for (int i = 0; i < 100; i++) years[i] = Integer.toString(2025 - i);

        dobDayBox = new JComboBox<>(days);
        dobMonthBox = new JComboBox<>(months);
        dobYearBox = new JComboBox<>(years);

        startDayBox = new JComboBox<>(days);
        startMonthBox = new JComboBox<>(months);
        startYearBox = new JComboBox<>(years);

        JButton registerButton = new JButton("Register Member");
        JButton viewButton = new JButton("View Details");
        JButton paymentButton = new JButton("Process Payment");
        JButton clearButton = new JButton("Clear Fields");
        JButton revertButton = new JButton("Revert Member");
        payDueAmountButton = new JButton("Pay Due Amount");
        
        
        activateButton = new JButton("Activate Member");
        deactivateButton = new JButton("Deactivate Member");
        markAttendanceButton = new JButton("Mark Attendance");

        // New buttons
        calculateButton = new JButton("Calculate Discount");
        upgradePlanButton = new JButton("Upgrade Plan");
        saveToFileButton = new JButton("Save to File");
        readFromFileButton = new JButton("Read from File");

        inputPanel.add(new JLabel("Full Name:")); inputPanel.add(fullNameField);
        inputPanel.add(new JLabel("Member ID:")); inputPanel.add(idField);
        inputPanel.add(new JLabel("Gym Branch:")); inputPanel.add(gymBranchBox);
        
        inputPanel.add(new JLabel("Gender:"));
        
        JPanel genderPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        genderPanel.add(maleRadio); genderPanel.add(femaleRadio); genderPanel.add(otherRadio);
        inputPanel.add(genderPanel);

        inputPanel.add(new JLabel("Contact Number:")); inputPanel.add(contactField);
        inputPanel.add(new JLabel("Email Address:")); inputPanel.add(emailField);
        inputPanel.add(new JLabel("Referral Source:")); inputPanel.add(referralField);

        inputPanel.add(new JLabel("Date of Birth:"));
        JPanel dobPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        dobPanel.add(dobDayBox); dobPanel.add(dobMonthBox); dobPanel.add(dobYearBox);
        inputPanel.add(dobPanel);

        inputPanel.add(new JLabel("Membership Start:"));
        JPanel startPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        startPanel.add(startDayBox); startPanel.add(startMonthBox); startPanel.add(startYearBox);
        inputPanel.add(startPanel);

        inputPanel.add(new JLabel("Membership Type:")); inputPanel.add(membershipTypeBox);
        inputPanel.add(new JLabel("Trainer (Premium Members):")); inputPanel.add(trainerField);
        inputPanel.add(new JLabel("Payment Amount:")); inputPanel.add(paymentField);
        inputPanel.add(payDueAmountButton);

        inputPanel.add(registerButton); inputPanel.add(viewButton);
        inputPanel.add(paymentButton); inputPanel.add(clearButton);
        inputPanel.add(revertButton); inputPanel.add(activateButton);
        inputPanel.add(deactivateButton); inputPanel.add(markAttendanceButton);

        
        inputPanel.add(calculateButton); 
        inputPanel.add(upgradePlanButton);
        inputPanel.add(saveToFileButton); 
        inputPanel.add(readFromFileButton);

        infoDisplay = new JTextArea(20, 30);
        infoDisplay.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(infoDisplay);
        JPanel rightPanel = new JPanel(new BorderLayout());
        rightPanel.add(new JLabel("Member Info:"), BorderLayout.NORTH);
        rightPanel.add(scrollPane, BorderLayout.CENTER);

        add(inputPanel, BorderLayout.CENTER);
        add(rightPanel, BorderLayout.EAST);
        
        registerButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                registerMember();
            }
        });
        
        viewButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                viewMember();
            }
        });
        
        paymentButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                processPayment();
            }
        });
        
        clearButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                clearFields();
            }
        });
        
        activateButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                activateMember();
            }
        });
        
        deactivateButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                deactivateMember();
            }
        });
        
        markAttendanceButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                recordAttendance();
            }
        });
        
        revertButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                revertMember();
            }
        });
        
        payDueAmountButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                payDueAmount();
            }
        });

       

        
        calculateButton.addActionListener(e -> calculateDiscount());
        upgradePlanButton.addActionListener(e -> upgradePlan());
        saveToFileButton.addActionListener(e -> saveToFile());
        readFromFileButton.addActionListener(e -> readFromFile());

        setVisible(true);
    }
     /**
     * Registers a new gym member based on input fields.
     * Register both gym member primeium ad regular.
     */
    
    private void registerMember() {
        try {
            int id = Integer.parseInt(idField.getText().trim());
            String name = fullNameField.getText().trim();
            String location = gymBranchBox.getSelectedItem().toString();
            String phone = contactField.getText().trim();
            String email = emailField.getText().trim();
            String gender = maleRadio.isSelected() ? "Male" : femaleRadio.isSelected() ? "Female" : "Other";
            String referral = referralField.getText().trim();
            String dob = dobDayBox.getSelectedItem() + "-" + dobMonthBox.getSelectedItem() + "-" + dobYearBox.getSelectedItem();
            String startDate = startDayBox.getSelectedItem() + "-" + startMonthBox.getSelectedItem() + "-" + startYearBox.getSelectedItem();
            String type = membershipTypeBox.getSelectedItem().toString();

            if (name.isEmpty() || phone.isEmpty() || email.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all required fields!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            GymMember member;
            if (type.equals("Regular")) {
                member = new RegularMember(id, name, location, phone, email, gender, dob, startDate, referral);
            } else {
                String trainer = trainerField.getText().trim();
                if (trainer.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Trainer required for premium members", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                member = new PremiumMember(id, name, location, phone, email, gender, dob, startDate, trainer);
            }
            memberList.add(member);
            selectedMember = member;
            String memberType = (String) membershipTypeBox.getSelectedItem();

            if (memberType.equals("Regular")) {
                JOptionPane.showMessageDialog(null, "Regular Member Registered Successfully");
            } else if (memberType.equals("Premium")) {
                JOptionPane.showMessageDialog(null, "Premium Member Registered Successfully");
            }
            memberList.add(member);
            selectedMember = member;
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid ID format", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    /**
     * Displays the details of the currently selected member in member info section when the button is clicked .
     */
    private void viewMember() {
        if (selectedMember != null) {
            infoDisplay.setText(selectedMember.toString());
        } else {
            JOptionPane.showMessageDialog(this, "No member selected", "Error", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void recordAttendance() {
        if (selectedMember != null) {
            selectedMember.recordAttendance();
            infoDisplay.setText("Attendance recorded for " + selectedMember.getName() + "\n" + selectedMember.toString());
        } else {
            JOptionPane.showMessageDialog(this, "No member selected", "Error", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void payDueAmount() {
        if (selectedMember instanceof PremiumMember) {
            try {
                double amount = Double.parseDouble(paymentField.getText().trim());
                PremiumMember premiumMember = (PremiumMember) selectedMember;
                String result = premiumMember.payDueAmount(amount);
                infoDisplay.setText(result + "\n" + premiumMember.toString());
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid payment amount", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(this, "Only premium members can make payments", "Error", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void processPayment() {
        payDueAmount();
    }

    private void activateMember() {
        if (selectedMember != null) {
            selectedMember.activateMember();
            infoDisplay.setText("Member activated\n" + selectedMember.toString());
        } else {
            JOptionPane.showMessageDialog(this, "No member selected", "Error", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void deactivateMember() {
        if (selectedMember != null) {
            selectedMember.deactivateMember();
            infoDisplay.setText("Member deactivated\n" + selectedMember.toString());
        } else {
            JOptionPane.showMessageDialog(this, "No member selected", "Error", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void revertMember() {
        if (selectedMember != null) {
            if (selectedMember instanceof RegularMember) {
                RegularMember regularMember = (RegularMember) selectedMember;
                regularMember.revertToOriginalState();
                infoDisplay.setText("Member reverted\n" + regularMember.toString());
            } else {
                JOptionPane.showMessageDialog(this, "Only regular members can be reverted", "Error", JOptionPane.WARNING_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(this, "No member selected", "Error", JOptionPane.WARNING_MESSAGE);
        }
    }
    
    /**
     * Clears all input fields and resets selection for other member to fill.
     */
    private void clearFields() {
        fullNameField.setText("");
        idField.setText("");
        contactField.setText("");
        emailField.setText("");
        referralField.setText("");
        trainerField.setText("");
        paymentField.setText("");
        infoDisplay.setText("");
        dobDayBox.setSelectedIndex(0);
        dobMonthBox.setSelectedIndex(0);
        dobYearBox.setSelectedIndex(0);
        startDayBox.setSelectedIndex(0);
        startMonthBox.setSelectedIndex(0);
        startYearBox.setSelectedIndex(0);
        membershipTypeBox.setSelectedIndex(0);
        maleRadio.setSelected(true);
        femaleRadio.setSelected(false);
        otherRadio.setSelected(false);
    }

    private void calculateDiscount() {
        if (selectedMember instanceof PremiumMember) {
            PremiumMember premiumMember = (PremiumMember) selectedMember;
            double discount = premiumMember.calculateDiscount();
            JOptionPane.showMessageDialog(this, "Discount: " + discount , "Discount Info", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this, "Only premium members can receive a discount", "Error", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void upgradePlan() {
        if (selectedMember instanceof RegularMember) {
            RegularMember regularMember = (RegularMember) selectedMember;
            regularMember.upgradePlan("Standard");
            JOptionPane.showMessageDialog(this, "Member upgraded to Premium", "Upgrade", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this, "Member is already premium", "Error", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void saveToFile() {
        try {
            FileWriter fileWriter = new FileWriter("members.txt");
            for (GymMember member : memberList) {
                fileWriter.write(member.toString() + "\n");
            }
            fileWriter.close();
            JOptionPane.showMessageDialog(this, "Members saved to file", "Save", JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error saving to file", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void readFromFile() {
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader("members.txt"));
            String line;
            while ((line = bufferedReader.readLine()) != null) {
                System.out.println(line);
            }
            bufferedReader.close();
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error reading from file", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        new GymMemberGUI();
    }
}