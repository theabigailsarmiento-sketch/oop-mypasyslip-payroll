package ui;

import java.awt.*;
import java.text.DecimalFormat;
import javax.swing.*;
import model.Employee;
import service.EmployeeManagementService; // The Model (Representation of logic)
import service.PayrollCalculator; // The Service (DAO protector)

public class MyPayslip extends JPanel {
    private final EmployeeManagementService service;
    private final PayrollCalculator calc; // <--- This fixes the "cannot find symbol"
    private final Employee currentUser;
    private final DecimalFormat df = new DecimalFormat("#,##0.00");

    private JComboBox<String> monthPicker, yearPicker;
    private JLabel lblGross, lblSss, lblPhilhealth, lblTin, lblPagibig, lblNetPay;

    // The UI constructor now accepts both services
    public MyPayslip(EmployeeManagementService service, PayrollCalculator calc, Employee user) {
        this.service = service;
        this.calc = calc; 
        this.currentUser = user;
        
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);
        
        // Setup the "Ichura"
        add(createPayslipHeader(), BorderLayout.NORTH);
        add(createPayslipContent(), BorderLayout.CENTER);
        
        calculateSalary();
    }

    private JPanel createPayslipHeader() {
        JPanel header = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 10));
        header.setOpaque(false);

        monthPicker = new JComboBox<>(new String[]{"January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December"});
        yearPicker = new JComboBox<>(new String[]{"2024", "2025", "2026"});
        yearPicker.setSelectedItem("2026");

        JButton btnCalculate = new JButton("Refresh Payslip");
        btnCalculate.addActionListener(e -> calculateSalary());

        header.add(new JLabel("Month:"));
        header.add(monthPicker);
        header.add(new JLabel("Year:"));
        header.add(yearPicker);
        header.add(btnCalculate);

        return header;
    }

    // UI Layer Logic: Only handles Navigation and Display
    // Inside MyPayslip.java, calculateSalary() method

public final void calculateSalary() {
    
}

    // ... createPayslipContent and createDataRow methods remain same as previous version
    private JPanel createPayslipContent() {
        JPanel mainContent = new JPanel(new GridLayout(1, 2, 30, 0));
        mainContent.setOpaque(false);
        mainContent.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));

        JPanel earningsPanel = new JPanel();
        earningsPanel.setLayout(new BoxLayout(earningsPanel, BoxLayout.Y_AXIS));
        earningsPanel.setBorder(BorderFactory.createTitledBorder("Earnings"));
        lblGross = createDataRow(earningsPanel, "Gross Income:");

        JPanel deductionsPanel = new JPanel();
        deductionsPanel.setLayout(new BoxLayout(deductionsPanel, BoxLayout.Y_AXIS));
        deductionsPanel.setBorder(BorderFactory.createTitledBorder("Deductions"));
        lblSss = createDataRow(deductionsPanel, "SSS:");
        lblPhilhealth = createDataRow(deductionsPanel, "PhilHealth:");
        lblPagibig = createDataRow(deductionsPanel, "Pag-IBIG:");
        lblTin = createDataRow(deductionsPanel, "Withholding Tax:");

        mainContent.add(earningsPanel);
        mainContent.add(deductionsPanel);

        JPanel container = new JPanel(new BorderLayout());
        container.add(mainContent, BorderLayout.CENTER);
        
        lblNetPay = new JLabel("NET PAY: PHP 0.00", SwingConstants.RIGHT);
        lblNetPay.setFont(new Font("Tahoma", Font.BOLD, 18));
        container.add(lblNetPay, BorderLayout.SOUTH);

        return container;
    }

    private JLabel createDataRow(JPanel parent, String labelText) {
        JPanel row = new JPanel(new BorderLayout());
        JLabel lblLabel = new JLabel(labelText);
        JLabel lblValue = new JLabel("0.00");
        row.add(lblLabel, BorderLayout.WEST);
        row.add(lblValue, BorderLayout.EAST);
        parent.add(row);
        parent.add(Box.createVerticalStrut(10));
        return lblValue;
    }
}