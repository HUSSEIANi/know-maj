/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package project_component;

/**
 *
 * @author Hasan
 */
import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.io.File;
import project_swing.Button;
import project_swing.MyPasswordField;
import project_swing.MyTextField;
import knowmaj.UserDAO;
import knowmaj.CurrentUser;
import knowmaj.FacultiesPage;
import knowmaj.StudentLogin;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import javax.swing.*;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import net.miginfocom.swing.MigLayout;

public class PanelLoginAndRegister extends javax.swing.JLayeredPane {

    public PanelLoginAndRegister() {
        initComponents();
        initRegister();
        initLogin();
        login.setVisible(false);
        register.setVisible(true);
//        JPanel topPanel = new JPanel(new BorderLayout());
//
//        // Back button
//        JButton backButton = new JButton("⬅ Back");
////        backButton.setForeground(new Color(100,100,100));
//        backButton.setForeground(new Color(0, 0, 0));
//        backButton.setBorderPainted(false);
//        backButton.setFont(new Font("sansserif", 1, 12));
//        backButton.setContentAreaFilled(false);
//        backButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
//
//        backButton.setBackground(Color.WHITE);
//        backButton.addActionListener(e -> {
//            new FacultiesPage().setVisible(true);  // reopen FacultiesPage
//             // close current MajorsPage
//        });
//        topPanel.add(backButton, BorderLayout.WEST);
    }

    private void initRegister() {
        register.setLayout(new MigLayout("wrap", "push[center]push", "push[]70[]50[]10[]25[]push"));
        JLabel label = new JLabel("Create Account");
        label.setFont(new Font("sansserif", 1, 30));
        label.setForeground(new Color(7, 164, 121));
        register.add(label);
        MyTextField txtUser = new MyTextField();
        
        txtUser.setHint("Name");
        register.add(txtUser, "w 60%");
        MyTextField txtEmail = new MyTextField();
        
        txtEmail.setHint("Email");
        register.add(txtEmail, "w 60%");
        MyPasswordField txtPass = new MyPasswordField();
        
        txtPass.setHint("Password");
        register.add(txtPass, "w 60%");
        // Inside initRegister():
       
        Button cmd = new Button();
        cmd.setBackground(new Color(7, 164, 121));
        cmd.setForeground(new Color(250, 250, 250));
        cmd.setText("SIGN UP");
        cmd.addActionListener(e -> {
            String name = txtUser.getText();
            String email = txtEmail.getText();
            String pass = new String(txtPass.getPassword());

            UserDAO dao = new UserDAO();
            boolean created = dao.registerUser(name,email, pass);

            if (created) {
                

        // ✅ Close current login window
                

        // ✅ Open MajorsPage
                javax.swing.SwingUtilities.invokeLater(() -> {
                    try {
                        StudentLogin loginst = new StudentLogin();
            
                        loginst.setVisible(false);
                        FacultiesPage majorsPage = new FacultiesPage();
                        majorsPage.setVisible(true);
                        majorsPage.setResizable(true);
                        majorsPage.setVisible(true);
                        majorsPage.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                        majorsPage.setLocationRelativeTo(null);
                    } catch (Exception ex) {
                        ex.printStackTrace();
                    }
                });

            } else {
                javax.swing.JOptionPane.showMessageDialog(this, "SignUp failed (maybe email already used)");
            }
            
        });
        register.add(cmd, "w 40%, h 40");

    }

    private void initLogin() {
        login.setLayout(new MigLayout("wrap", "push[center]push", "push[]25[]10[]10[]25[]push"));
        JLabel label = new JLabel("Sign In");
        label.setFont(new Font("sansserif", 1, 30));
        label.setForeground(new Color(7, 164, 121));
        login.add(label);
        MyTextField txtEmail = new MyTextField();

        txtEmail.setHint("Name");
        login.add(txtEmail, "w 60%");
        MyPasswordField txtPass = new MyPasswordField();

        txtPass.setHint("Password");
        login.add(txtPass, "w 60%");
        JButton cmdForget = new JButton("Forgot your password ?");
        cmdForget.setForeground(new Color(100, 100, 100));
        cmdForget.setFont(new Font("sansserif", 1, 12));
        cmdForget.setContentAreaFilled(false);
        cmdForget.setCursor(new Cursor(Cursor.HAND_CURSOR));
        login.add(cmdForget);
        Button log = new Button();
        log.setBackground(new Color(7, 164, 121));
        log.setForeground(new Color(250, 250, 250));
        log.setText("SIGN IN");
        
        log.addActionListener(e -> {
            String email = txtEmail.getText();
            String pass = new String(txtPass.getPassword());

            UserDAO dao = new UserDAO();
            boolean success = dao.authenticateUser(email, pass);
            
            

            if (success) {
                

        // ✅ Close current login window
                

        // ✅ Open MajorsPage
                javax.swing.SwingUtilities.invokeLater(() -> {
                    try {
                        StudentLogin loginst = new StudentLogin();
            
                        loginst.setVisible(false);
                        FacultiesPage majorsPage = new FacultiesPage();
                        majorsPage.setSize(1051,800);
                        majorsPage.setVisible(true);
                        majorsPage.setResizable(true);
                        majorsPage.setVisible(true);
                        majorsPage.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                        majorsPage.setLocationRelativeTo(null);
                    } catch (Exception ex) {
                        ex.printStackTrace();
                    }
                });

            } else {
                javax.swing.JOptionPane.showMessageDialog(this, "Invalid credentials!");
            }
        });

        login.add(log, "w 40%, h 40");
        
        

    }

    public void showRegister(boolean show) {
        if (show) {
            register.setVisible(true);
            login.setVisible(false);
        } else {
            register.setVisible(false);
            login.setVisible(true);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        login = new javax.swing.JPanel();
        register = new javax.swing.JPanel();

        setLayout(new java.awt.CardLayout());

        login.setBackground(new java.awt.Color(255, 255, 255));

        javax.swing.GroupLayout loginLayout = new javax.swing.GroupLayout(login);
        login.setLayout(loginLayout);
        loginLayout.setHorizontalGroup(
            loginLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 327, Short.MAX_VALUE)
        );
        loginLayout.setVerticalGroup(
            loginLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );

        add(login, "card3");

        register.setBackground(new java.awt.Color(255, 255, 255));

        javax.swing.GroupLayout registerLayout = new javax.swing.GroupLayout(register);
        register.setLayout(registerLayout);
        registerLayout.setHorizontalGroup(
            registerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 327, Short.MAX_VALUE)
        );
        registerLayout.setVerticalGroup(
            registerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );

        add(register, "card2");
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel login;
    private javax.swing.JPanel register;
    // End of variables declaration//GEN-END:variables
}
