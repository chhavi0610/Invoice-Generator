package com.mycompany.amstechconstructionadv;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ConstructionApp extends JFrame {
    private JTextField lengthField, widthField, sectorField, nameField, genderField;
    private JButton calculateBtn, clearBtn, exitBtn;
    private JTextArea resultArea;
    public ConstructionApp() {
        setTitle("Amstech Construction Advanced Estimator");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); 
        JPanel inputPanel = new JPanel(new GridLayout(5, 2, 10, 10));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Enter Details"));
        lengthField = new JTextField();
        widthField = new JTextField();
        sectorField = new JTextField();
        nameField = new JTextField();
        genderField = new JTextField();
        inputPanel.add(new JLabel("Customer Name: "));
        inputPanel.add(nameField);
        inputPanel.add(new JLabel("Gender (M/F): "));
        inputPanel.add(genderField);
        inputPanel.add(new JLabel("Sector Name (A/B/C): "));
        inputPanel.add(sectorField);
        inputPanel.add(new JLabel("Length (ft): "));
        inputPanel.add(lengthField);
        inputPanel.add(new JLabel("Width (ft): "));
        inputPanel.add(widthField);
        JPanel buttonPanel = new JPanel();
        calculateBtn = new JButton("Calculate Price");
        clearBtn = new JButton("Clear");
        exitBtn = new JButton("Exit");
        buttonPanel.add(calculateBtn);
        buttonPanel.add(clearBtn);
        buttonPanel.add(exitBtn);
        resultArea = new JTextArea(15, 50);
        resultArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(resultArea);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Estimation Result"));
        setLayout(new BorderLayout(10, 10));
        add(inputPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
        calculateBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                calculateEstimation();
            }});
        clearBtn.addActionListener(e -> {
            lengthField.setText("");
            widthField.setText("");
            sectorField.setText("");
            nameField.setText("");
            genderField.setText("");
            resultArea.setText("");
        });
        exitBtn.addActionListener(e -> System.exit(0));
    }
    private void calculateEstimation() {
        try {
            String sectorName = sectorField.getText().trim();
            String name = nameField.getText().trim();
            String gender = genderField.getText().trim();
            double length = Double.parseDouble(lengthField.getText().trim());
            double width = Double.parseDouble(widthField.getText().trim());
            User user = new User(name, gender);
            Plot plot = new Plot();
            if (sectorName.equalsIgnoreCase("A")) {
                plot = new Plot(); // Uses default constructor for A
            } else if (sectorName.equalsIgnoreCase("B")) {
                plot = new Plot(length);
            } else if (sectorName.equalsIgnoreCase("C")) {
                plot = new Plot(length, width);
            } else {
                JOptionPane.showMessageDialog(this, "Invalid sector choice.");
                return;
            }
            boolean isValid = true;
            if (!sectorName.equalsIgnoreCase("A")) {
                if (!Validation.ValidateLength(length, sectorName)) {
                    JOptionPane.showMessageDialog(this, "Length is not valid for Sector " + sectorName + ".");
                    isValid = false;
                }
            }
            if (sectorName.equalsIgnoreCase("C")) {
                if (!Validation.ValidateWidth(width, sectorName)) {
                    JOptionPane.showMessageDialog(this, "Width is not valid for Sector C.");
                    isValid = false;
                }}
            if (!isValid) {
                return; }
            double rateOfSector = Operations.getRate(plot);
            double registryTax = Operations.getRegistryTax(rateOfSector, user);
            double greenTax = Operations.getGreenTax(rateOfSector);
            double cgst = Operations.getCGST(rateOfSector);
            double sgst = Operations.getSGST(rateOfSector);
            double societyDevTax = Operations.getSocietyDevelopmentTax(plot);
            double clubMembership = Operations.getClubMembership(sectorName, plot);
            double subsidy = Operations.getSubsidy(rateOfSector);
            double totalPayment = rateOfSector + registryTax + greenTax + cgst + sgst + societyDevTax + clubMembership - subsidy;
            resultArea.setText("Name of the Customer: " + user.getName() + "\n");
            resultArea.append("Gender of the Customer: " + user.getGender() + "\n");
            resultArea.append("Sector Name: " + plot.getSectorName() + "\n");
            resultArea.append("Plot Area: " + plot.getarea() + " sq. ft\n");
            resultArea.append("--------------------------------------------------\n");
            resultArea.append("Rate: ₹" + rateOfSector + "\n");
            resultArea.append("Registry Tax: ₹" + registryTax + "\n");
            resultArea.append("Green Tax: ₹" + greenTax + "\n");
            resultArea.append("CGST: ₹" + cgst + "\n");
            resultArea.append("SGST: ₹" + sgst + "\n");
            resultArea.append("Society Development Tax: ₹" + societyDevTax + "\n");
            resultArea.append("Club Membership: ₹" + clubMembership + "\n");
            resultArea.append("Subsidy: ₹" + subsidy + "\n");
            resultArea.append("--------------------------------------------------\n");
            resultArea.append("Total Payment to be Made: ₹" + totalPayment + "\n");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter valid numbers for length and width.");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "An unexpected error occurred: " + ex.getMessage());
            ex.printStackTrace();
        }}
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new ConstructionApp().setVisible(true);
        });
    }
}
