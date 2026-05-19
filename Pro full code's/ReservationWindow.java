/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.reservationwindow;

import javax.swing.*;

/**
 *
 * @author vip
 */
public class ReservationWindow extends JFrame {
    
    public ReservationWindow() {

        setTitle("Make Reservation");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
       
        JPanel panel = new JPanel();
        panel.setLayout(null);
        add(panel);
        

        JLabel titleLabel = new JLabel("Make reservation");
        titleLabel.setBounds(140, 10, 200, 30);
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        panel.add(titleLabel);
        
   
        JLabel serviceLabel = new JLabel("Service Type:");
        serviceLabel.setBounds(30, 50, 100, 25);
        panel.add(serviceLabel);
        
        JCheckBox nailArtCheck = new JCheckBox("Nail art");
        nailArtCheck.setBounds(140, 50, 100, 25);
        panel.add(nailArtCheck);
        
        JCheckBox hairCheck = new JCheckBox("Hair services");
        hairCheck.setBounds(140, 80, 150, 25);
        panel.add(hairCheck);
        
        JCheckBox makeupCheck = new JCheckBox("Makeup");
        makeupCheck.setBounds(140, 110, 100, 25);
        panel.add(makeupCheck);
        
        JCheckBox bodyCareCheck = new JCheckBox("Body care");
        bodyCareCheck.setBounds(140, 140, 100, 25);
        panel.add(bodyCareCheck);
        
   
        JLabel timeLabel = new JLabel("Time:");
        timeLabel.setBounds(30, 170, 100, 25);
        panel.add(timeLabel);
        
        JComboBox<String> timeComboBox = new JComboBox<>(new String[] {"10:00 AM", "1:00 PM", "3:00 PM"});
        timeComboBox.setBounds(140, 170, 100, 25);
        panel.add(timeComboBox);
        
   
        JLabel branchLabel = new JLabel("Branch:");
        branchLabel.setBounds(30, 200, 100, 25);
        panel.add(branchLabel);
        
        JComboBox<String> branchComboBox = new JComboBox<>(new String[] {"Branch 1", "Branch 2", "Branch 3"});
        branchComboBox.setBounds(140, 200, 100, 25);
        panel.add(branchComboBox);
        
       
        JButton backButton = new JButton("Back");
        backButton.setBounds(10, 230, 80, 25);
        backButton.addActionListener(e -> {
            
            JOptionPane.showMessageDialog(this, "Back button pressed!");
            
        });
        panel.add(backButton);
        
       
        JButton confirmButton = new JButton("Confirm");
        confirmButton.setBounds(280, 230, 100, 25);
        confirmButton.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "Reservation confirmed!");
        });
        panel.add(confirmButton);
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new ReservationWindow().setVisible(true);
        });
    }
}