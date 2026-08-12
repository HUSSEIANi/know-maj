/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package knowmaj;

/**
 *
 * @author Hasan
 */

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class ExperiencedSignUp extends JFrame {
    Connection conn = null;

    // Fields
    String username;
    String password;
    String email;
    String major;
    String university;
    String currentJob;
    String yearsExperience;

    // Components
    JLabel lbl_email, lbl_username, lbl_pass, lbl_major, lbl_university, lbl_job, lbl_experience;
    JTextField txt_email, txt_username, txt_major, txt_university, txt_job, txt_experience;
    JPasswordField txt_pass;
    JButton bt_create;
    JPanel panel;

    public ExperiencedSignUp() {
        super("Create Experienced Account");

        lbl_username = new JLabel("Username:");
        lbl_email = new JLabel("Email:");
        lbl_pass = new JLabel("Password:");
        lbl_major = new JLabel("Major:");
        lbl_university = new JLabel("University:");
        lbl_job = new JLabel("Current Job:");
        lbl_experience = new JLabel("Years of Experience:");

        txt_username = new JTextField(15);
        txt_email = new JTextField(15);
        txt_pass = new JPasswordField(15);
        txt_major = new JTextField(15);
        txt_university = new JTextField(15);
        txt_job = new JTextField(15);
        txt_experience = new JTextField(15);

        bt_create = new JButton("Create");

  
        panel = new JPanel(new GridLayout(7, 2, 5, 5));
        panel.add(lbl_username);
        panel.add(txt_username);
        panel.add(lbl_email);
        panel.add(txt_email);
        panel.add(lbl_pass);
        panel.add(txt_pass);
        panel.add(lbl_major);
        panel.add(txt_major);
        panel.add(lbl_university);
        panel.add(txt_university);
        panel.add(lbl_job);
        panel.add(txt_job);
        panel.add(lbl_experience);
        panel.add(txt_experience);

        // Main layout
        setLayout(new BorderLayout(10, 10));
        add(panel, BorderLayout.CENTER);

        // Button panel (centered at bottom)
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        buttonPanel.add(bt_create);
        add(buttonPanel, BorderLayout.SOUTH);

        // Frame settings
        setSize(500, 400);
        setResizable(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getRootPane().setDefaultButton(bt_create);

        // Button Action
        bt_create.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                username = txt_username.getText().trim();
                email = txt_email.getText().trim();
                password = new String(txt_pass.getPassword());
                major = txt_major.getText().trim();
                university = txt_university.getText().trim();
                currentJob = txt_job.getText().trim();
                yearsExperience = txt_experience.getText().trim();

                conn = DBconnection.getConnection();

                if (conn == null) {
                    JOptionPane.showMessageDialog(null, "Database connection failed!");
                    return;
                }

                String query = "INSERT INTO ExperiencedPeople (FullName, email, passwordHash, MajorName, university, currentJob, expYears) VALUES (?, ?, ?, ?, ?, ?, ?)";
                try (PreparedStatement stmt = conn.prepareStatement(query)) {
                    stmt.setString(1, username);
                    stmt.setString(2, email);
                    stmt.setString(3, password);
                    stmt.setString(4, major);
                    stmt.setString(5, university);
                    stmt.setString(6, currentJob);
                    stmt.setString(7, yearsExperience);

                    int rows = stmt.executeUpdate();
                    if (rows > 0) {
                        JOptionPane.showMessageDialog(null, "Experienced account created successfully!");
                        // Example: Navigate to next page
                        // Majors maj = new Majors();
                        // maj.setVisible(true);
                        // setVisible(false);
                    }
                } catch (SQLException ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
                }
            }
        });
    }

    // Main method to run the GUI
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new ExperiencedSignUp().setVisible(true);
        });
    }
}
