/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ourservicesapp;

import javax.swing.*;
import java.awt.*;

public class OurServicesApp {
    public static void main(String[] args) {
    
        JFrame frame = new JFrame("Our Services");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 400);
        frame.setLayout(new BorderLayout());

        
        frame.getContentPane().setBackground(new Color(248, 248, 248));

      
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(0, 2, 10, 10));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

      
        JLabel titleLabel = new JLabel("Our Services", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(new Color(233, 30, 99));
        frame.add(titleLabel, BorderLayout.NORTH);


        panel.add(new JLabel("Nail art", SwingConstants.CENTER));
        panel.add(new JLabel("Hair services", SwingConstants.CENTER));
        panel.add(new JLabel("Makeup", SwingConstants.CENTER));
        panel.add(new JLabel("Body care", SwingConstants.CENTER));
        panel.add(new JLabel("Facial Treatments", SwingConstants.CENTER));
        panel.add(new JLabel("Massage Therapy", SwingConstants.CENTER));

    
        frame.add(panel, BorderLayout.CENTER);

      
        ImageIcon icon = new ImageIcon("path_to_your_image.jpg"); 
        JLabel imageLabel = new JLabel(icon);
        imageLabel.setHorizontalAlignment(SwingConstants.CENTER);
        frame.add(imageLabel, BorderLayout.SOUTH);

        JButton bookButton = new JButton("Book");
        bookButton.setBackground(new Color(30, 144, 255));
        bookButton.setForeground(Color.WHITE);
        bookButton.setBorder(BorderFactory.createLineBorder(new Color(30, 144, 255), 2));
        bookButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        bookButton.addActionListener(e -> {
      
            JOptionPane.showMessageDialog(frame, "Booking functionality not implemented yet.");
        });

      
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(bookButton);
        frame.add(buttonPanel, BorderLayout.SOUTH);

        frame.setVisible(true);
    }
}
