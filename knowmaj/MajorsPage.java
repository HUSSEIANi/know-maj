package knowmaj;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.io.File;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.util.ArrayList;

public class MajorsPage extends JFrame {

    private String faculty;
    private JPanel gridPanel;
    private JTextField searchField;
    private ArrayList<JPanel> cardList = new ArrayList<>();
    private ArrayList<String> nameList = new ArrayList<>();
    

    public MajorsPage(String faculty) {
        this.faculty = faculty;
        setTitle("Majors - " + faculty);
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        setUndecorated(false);

        // 🔹 Top search bar
        // 🔹 Top panel with Back button + Search
        JPanel topPanel = new JPanel(new BorderLayout());

        // Back button
        JButton backButton = new JButton("⬅ Back");
//        backButton.setForeground(new Color(100,100,100));
        backButton.setForeground(new Color(0, 0, 0));
        backButton.setBorderPainted(false);
        backButton.setFont(new Font("sansserif", 1, 12));
        backButton.setContentAreaFilled(false);
        backButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        backButton.setBackground(Color.WHITE);
        backButton.addActionListener(e -> {
            new FacultiesPage().setVisible(true);  // reopen FacultiesPage
            dispose(); // close current MajorsPage
        });

        // Search bar panel
        JPanel searchPanel = new JPanel(new BorderLayout());
        searchPanel.setBorder(BorderFactory.createEmptyBorder(15, 50, 15, 200));
        JLabel searchLabel = new JLabel("🔍 Search: ");
        searchField = new JTextField();
        searchPanel.add(searchLabel, BorderLayout.WEST);
        searchPanel.add(searchField, BorderLayout.CENTER);

        // Add both Back button and Search bar to top panel
        topPanel.add(backButton, BorderLayout.WEST);
        topPanel.add(searchPanel, BorderLayout.CENTER);

        add(topPanel, BorderLayout.NORTH);

        // 🔹 Grid of cards
        gridPanel = new JPanel(new GridLayout(0, 4, 20, 20));
        gridPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        gridPanel.setBackground(new Color(212, 207, 208));
        JScrollPane scrollPane = new JScrollPane(gridPanel);
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        add(scrollPane, BorderLayout.CENTER);

        loadMajorsFromDB();

        // 🔹 Search filter
        searchField.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            public void changedUpdate(javax.swing.event.DocumentEvent e) { filterMajors(); }
            public void removeUpdate(javax.swing.event.DocumentEvent e) { filterMajors(); }
            public void insertUpdate(javax.swing.event.DocumentEvent e) { filterMajors(); }
        });
    }

    private void loadMajorsFromDB() {
        
        try (Connection conn = DBconnection.getConnection()) {
            String sql = "SELECT MajorID, MajorName, ImageUrl, Description FROM Majors WHERE faculty = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, faculty);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                int majorID = rs.getInt("MajorID");
                String majorName = rs.getString("MajorName");
                String imageUrl = rs.getString("ImageUrl");
                String description = rs.getString("Description");

                JPanel card = new RoundedPanel(20);
                card.setLayout(new BorderLayout(10, 10));
                card.setBackground(new Color(151,172,219));
                card.setPreferredSize(new Dimension(200, 240));

                JLabel imgLabel = new JLabel("📘", SwingConstants.CENTER);
                imgLabel.setPreferredSize(new Dimension(180, 120));
                card.add(imgLabel, BorderLayout.NORTH);

                JLabel nameLabel = new JLabel("<html><div style='text-align:center;'>" 
                          + majorName + "</div></html>", SwingConstants.CENTER);
                nameLabel.setFont(new Font("Arial", Font.BOLD, 14));
                card.add(nameLabel, BorderLayout.CENTER);

                JLabel descLabel = new JLabel("<html><div style='text-align:center;'>" +
                        description.substring(0, Math.min(description.length(), 50)) + "...</div></html>",
                        SwingConstants.CENTER);
                descLabel.setFont(new Font("Segoe UI", Font.PLAIN, 11));
                card.add(descLabel, BorderLayout.SOUTH);

                // Tooltip full description
                card.setToolTipText("<html><p width='250'>" + description + "</p></html>");

                // Async image loader
                new SwingWorker<ImageIcon, Void>() {
                    @Override
                    protected ImageIcon doInBackground() {
                        return loadImageWithCache(imageUrl, 180, 120);
                    }
                    @Override
                    protected void done() {
                        try {
                            ImageIcon icon = get();
                            if (icon != null) {
                                imgLabel.setText("");
                                imgLabel.setIcon(icon);
                            }
                        } catch (Exception ignored) {}
                    }
                }.execute();
                
                
                
                card.addMouseListener(new java.awt.event.MouseAdapter() {
                    @Override
                    public void mouseClicked(java.awt.event.MouseEvent e) {
                        
                        MajorDetails detailsPage = new MajorDetails(
                            majorName,
                            majorID
                            

                        );
                        detailsPage.setSize(1000, 700);
                        detailsPage.setResizable(true);
                        detailsPage.setLocationRelativeTo(null);
                        detailsPage.setVisible(true);
                    }

                    @Override
                    public void mouseEntered(java.awt.event.MouseEvent e) {
                        card.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
                    }

                    @Override
                    public void mouseExited(java.awt.event.MouseEvent e) {
                        card.setCursor(Cursor.getDefaultCursor());
                    }
                });


                gridPanel.add(card);
                cardList.add(card);
                nameList.add(majorName.toLowerCase());
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void filterMajors() {
        String searchText = searchField.getText().toLowerCase();
        gridPanel.removeAll();
        for (int i = 0; i < cardList.size(); i++) {
            if (nameList.get(i).contains(searchText)) {
                gridPanel.add(cardList.get(i));
            }
        }
        gridPanel.revalidate();
        gridPanel.repaint();
    }

    private ImageIcon loadImageWithCache(String imageUrl, int width, int height) {
        try {
            File cacheDir = new File("cache/majors");
            if (!cacheDir.exists()) cacheDir.mkdirs();

            String fileName = Integer.toHexString(imageUrl.hashCode()) + ".jpg";
            File cachedFile = new File(cacheDir, fileName);

            BufferedImage img;
            if (cachedFile.exists()) {
                img = ImageIO.read(cachedFile);
            } else {
                java.net.URL url = new java.net.URL(imageUrl);
                java.net.HttpURLConnection conn = (java.net.HttpURLConnection) url.openConnection();
                conn.setRequestProperty("User-Agent", "Mozilla/5.0");
                try (java.io.InputStream in = conn.getInputStream()) {
                    img = ImageIO.read(in);
                }
                ImageIO.write(img, "jpg", cachedFile);
            }
            if (img != null) {
                Image scaled = img.getScaledInstance(width, height, Image.SCALE_SMOOTH);
                return new ImageIcon(scaled);
            }
        } catch (Exception e) {
            System.out.println("Image load failed: " + e.getMessage());
        }
        return null;
    }

    static class RoundedPanel extends JPanel {
        private int cornerRadius;
        public RoundedPanel(int radius) {
            super();
            this.cornerRadius = radius;
            setOpaque(false);
        }
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Dimension arcs = new Dimension(cornerRadius, cornerRadius);
            int width = getWidth();
            int height = getHeight();
            Graphics2D graphics = (Graphics2D) g;
            graphics.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            graphics.setColor(getBackground());
            graphics.fillRoundRect(0, 0, width-1, height-1, arcs.width, arcs.height);
            graphics.setColor(new Color(200,200,200));
            graphics.drawRoundRect(0, 0, width-1, height-1, arcs.width, arcs.height);
        }
    }
}
