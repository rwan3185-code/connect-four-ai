/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.bookingdetailswindow;

import javax.swing.*;

/**
 *
 * @author vip
 */
public class BookingDetailsWindow extends JFrame {

    public BookingDetailsWindow () {
    
        setTitle("Booking Details");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

     
        JPanel panel = new JPanel();
        panel.setLayout(null);
        add(panel);

        JLabel titleLabel = new JLabel("Booking Details");
        titleLabel.setBounds(140, 10, 200, 30);
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        panel.add(titleLabel);

        JLabel serviceTypeLabel = new JLabel("Service Type:");
        serviceTypeLabel.setBounds(30, 50, 100, 25);
        panel.add(serviceTypeLabel);

        JTextField serviceTypeField = new JTextField();
        serviceTypeField.setBounds(140, 50, 200, 25);
        panel.add(serviceTypeField);

        JLabel timeLabel = new JLabel("Time:");
        timeLabel.setBounds(30, 90, 100, 25);
        panel.add(timeLabel);

        JTextField timeField = new JTextField();
        timeField.setBounds(140, 90, 200, 25);
        panel.add(timeField);

        JLabel paymentLabel = new JLabel("Payment Method:");
        paymentLabel.setBounds(30, 130, 150, 25);
        panel.add(paymentLabel);

        JRadioButton cashButton = new JRadioButton("Cash");
        cashButton.setBounds(140, 130, 100, 25);
        panel.add(cashButton);

        JRadioButton creditCardButton = new JRadioButton("Credit Card");
        creditCardButton.setBounds(140, 160, 150, 25);
        panel.add(creditCardButton);

        ButtonGroup paymentGroup = new ButtonGroup();
        paymentGroup.add(cashButton);
        paymentGroup.add(creditCardButton);

        JButton confirmButton = new JButton("Confirm");
        confirmButton.setBounds(140, 200, 100, 30);
        confirmButton.addActionListener(e -> {
            String serviceType = serviceTypeField.getText();
            String time = timeField.getText();
            String paymentMethod = cashButton.isSelected() ? "Cash" : "Credit Card";

            JOptionPane.showMessageDialog(this, 
                "Service Type: " + serviceType + "\n" +
                "Time: " + time + "\n" +
                "Payment Method: " + paymentMethod,
                "Booking Confirmed",
                JOptionPane.INFORMATION_MESSAGE);
        });
        panel.add(confirmButton);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new BookingDetailsWindow().setVisible(true);
        });
    }
}
