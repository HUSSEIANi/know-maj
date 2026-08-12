package knowmaj;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MainPage extends JFrame {
    private JButton btn2;
    MainPage main;
    
    public MainPage() {
        main=this;
        setTitle("User Type");
        setSize(1100,800); // full screen
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setUndecorated(true);

        // 🔹 Load GIF as ImageIcon
        ImageIcon gifIcon = new ImageIcon(getClass().getResource("/knowmaj/resources/background.jpeg"));
        ImageIcon stu = new ImageIcon(getClass().getResource("/knowmaj/resources/student1.jpeg"));
        ImageIcon exp = new ImageIcon(getClass().getResource("/knowmaj/resources/experienced1.jpeg"));

        // 🔹 A JLabel to hold the GIF
        JLabel background = new JLabel(gifIcon) {
            @Override
            protected void paintComponent(Graphics g) {
                // scale the gif to fit the window
                g.drawImage(gifIcon.getImage(), 0, 0, getWidth(), getHeight(), this);
            }
        };

        background.setLayout(new GridBagLayout()); // allow buttons on top

        // 🔹 Buttons
        JButton btn1 = new JButton(stu);
        JButton btn2 = new JButton(exp);
       
        

        btn1.setPreferredSize(new Dimension(520, 290));
        btn2.setPreferredSize(new Dimension(520, 290));

        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.Y_AXIS));
        buttonPanel.setOpaque(false);

        // Center align buttons
        btn1.setAlignmentX(Component.CENTER_ALIGNMENT);
        btn2.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Add with spacing
        
        buttonPanel.add(btn1);
        
        buttonPanel.add(Box.createRigidArea(new Dimension(100, 50))); // spacing between buttons
        buttonPanel.add(btn2);
        

        add(buttonPanel);

        background.add(buttonPanel, new GridBagConstraints());
        setContentPane(background);
    
    
        btn2.addActionListener(e -> {
            new ExperiencedLogin().setVisible(true); // open MajorsPage
            main.setVisible(false);
        });
        
        btn1.addActionListener(e -> {
            new StudentLogin().setVisible(true); // open MajorsPage
            main.setVisible(false);
        });
    }


    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainPage().setVisible(true));
    }
}

