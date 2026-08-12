package knowmaj;

import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.util.Map;

// 🔹 Custom Rounded Button
class ColorfulButton extends JButton {
    private Color bgColor;

    public ColorfulButton(String text, Color bgColor) {
        super(text);
        this.bgColor = bgColor;
        setForeground(Color.WHITE);
        setFocusPainted(false);
        setBorderPainted(false);
        setContentAreaFilled(false);
        setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        setFont(new Font("Segoe UI", Font.BOLD, 16));
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(bgColor);
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);
        super.paintComponent(g);
        g2.dispose();
    }
}

// 🔹 Faculties Page
public class FacultiesPage extends JFrame {

    // 🔹 Mapping between button text and DB faculty names
    private static final Map<String, String> facultyMap = new HashMap<>();
    static {
        facultyMap.put("Faculty of Science", "Science");
        facultyMap.put("Faculty of Arts", "Arts");
        facultyMap.put("Faculty of Business", "Business");
        facultyMap.put("Faculty of Engineering", "Engineering");
        facultyMap.put("Faculty of Medicine", "Health");
        facultyMap.put("Faculty of Agriculture", "Agriculture");
        facultyMap.put("Faculty of Eduction", "Education");
        facultyMap.put("Faculty of Social Science", "Social Science");
    }

    public FacultiesPage() {
        setTitle("Faculties");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(3, 2, 20, 20)); 
        panel.setBackground(new Color(31, 45, 77));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        String[] faculties = facultyMap.keySet().toArray(new String[0]);

        Color[] colors = {
            new Color(72, 133, 237),   // Blue
            new Color(219, 68, 55),    // Red
            new Color(244, 180, 0),    // Yellow
            new Color(15, 157, 88),    // Green
            new Color(171, 71, 188),   // Purple
            new Color(72,133,237),
            new Color(244,180,0),
            new Color(255, 109, 0)     // Orange
        };

        for (int i = 0; i < faculties.length; i++) {
            String facultyName = faculties[i];
            ColorfulButton btn = new ColorfulButton(facultyName, colors[i % colors.length]);

            btn.addActionListener(e -> {
                String dbFaculty = facultyMap.get(facultyName);
                new MajorsPage(dbFaculty).setVisible(true);
                
                dispose();
            });

            panel.add(btn);
        }

        add(panel);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new FacultiesPage().setVisible(true);
        });
    }
}
