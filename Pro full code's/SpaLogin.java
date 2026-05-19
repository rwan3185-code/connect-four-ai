/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.spalogin;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SpaLogin {
    public static void main(String[] args) {
       
        JFrame frame = new JFrame("Lolo's Spa");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 300);
        frame.setLayout(new BorderLayout());

        
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(4, 2));
        panel.setBackground(Color.WHITE);

       
        JLabel titleLabel = new JLabel("Lolo's Spa", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(new Color(216, 149, 199));
        frame.add(titleLabel, BorderLayout.NORTH);

        
        JLabel nameLabel = new JLabel("Enter your Name sweetheart:");
        JTextField nameField = new JTextField();
        panel.add(nameLabel);
        panel.add(nameField);

      
        JLabel passwordLabel = new JLabel("Password:");
        JPasswordField passwordField = new JPasswordField();
        panel.add(passwordLabel);
        panel.add(passwordField);

     
        JButton loginButton = new JButton("Log in");
        panel.add(loginButton);

      
        frame.add(panel, BorderLayout.CENTER);

        
        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String name = nameField.getText();
                String password = new String(passwordField.getPassword());
               
                JOptionPane.showMessageDialog(frame, "Welcome " + name + "!");
            }
        });

       
        frame.setVisible(true);
    }
}