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

public class StudentSignUp extends JFrame{
    Connection conn = null;
    String username;
    String password;
    String email;
    
    
    JLabel lbl_email;
    JLabel lbl_username;
    JLabel lbl_pass;
    JTextField txt_email;
    JTextField txt_username;
    JTextField txt_pass;
    
    JButton bt_create;
    JPanel panel;
    
    StudentSignUp(){
        super("Create an account");
        lbl_username = new JLabel("Username");
        lbl_email = new JLabel("Email");
        lbl_pass = new JLabel("Password");
        txt_email =new JTextField(15);
        txt_username = new JTextField(15);
        txt_pass = new JTextField(15);
        
        bt_create = new JButton("Create");
        panel = new JPanel(new GridLayout(6,1));
        panel.add(lbl_email,0);
        panel.add(txt_email,1);
        panel.add(lbl_username,2);
        panel.add(txt_username,3);
        panel.add(lbl_pass,4);
        panel.add(txt_pass,5);
        add(panel, "Center");
        add(bt_create, "South");
        
        setSize(500,300);
        setResizable(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getRootPane().setDefaultButton(bt_create);
        
        bt_create.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                email = txt_email.getText();
                username = txt_username.getText();
                password = txt_pass.getText();
                
                conn = DBconnection.getConnection();
                
                String query = "INSERT INTO Student values ('"+username+"','"+email+"','"+password+"')";
                try (Statement stmt = conn.createStatement()){
                    stmt.executeUpdate(query);
                    MajorsPage maj = new MajorsPage();
                        maj.setVisible(true);
                        setVisible(false);
                } catch (SQLException ex) {
                    System.out.println(ex.getMessage());
                }
            }
        });
    }
}
