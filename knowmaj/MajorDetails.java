package knowmaj;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.util.List;

import javafx.application.Platform;
import javafx.embed.swing.JFXPanel;
import javafx.scene.Scene;
import javafx.scene.web.WebEngine;
import javafx.scene.web.WebView;

public class MajorDetails extends JFrame {

    public MajorDetails(String majorName, int majorID) {
        setTitle("Major Details - " + majorName);
        setSize(950, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // ===== Main panel inside scroll =====
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // ===== Video Section =====
        Video video = null;
        try (Connection conn = DBconnection.getConnection()) {
            VideosDAO dao = new VideosDAO(conn);
            video = dao.getVideoByMajor(majorName);
        } catch (Exception ex) {
            ex.printStackTrace();
        }

        if (video != null) {
            JLabel lblTitle = new JLabel(video.getTitle(), SwingConstants.CENTER);
            lblTitle.setFont(new Font("Arial", Font.BOLD, 22));
            lblTitle.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
            lblTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
            mainPanel.add(lblTitle);

            final JFXPanel fxPanel = new JFXPanel();
            fxPanel.setPreferredSize(new Dimension(900, 450));
            fxPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
            mainPanel.add(fxPanel);

            String urlToLoad = toEmbeddableYouTubeUrl(video.getVideoURL());
            Platform.runLater(() -> {
                WebView webView = new WebView();
                WebEngine engine = webView.getEngine();
                engine.load(urlToLoad);
                fxPanel.setScene(new Scene(webView));
            });

            JTextArea txt = new JTextArea(video.getDescription() == null ? "" : video.getDescription());
            txt.setFont(new Font("Roman", Font.PLAIN, 16));
            txt.setLineWrap(true);
            txt.setWrapStyleWord(true);
            txt.setEditable(false);
            txt.setBorder(BorderFactory.createTitledBorder("Description"));
            txt.setPreferredSize(new Dimension(900, 150));
            mainPanel.add(txt);
        }

        // ===== Q&A Section =====
        JPanel qaPanel = new JPanel();
        qaPanel.setLayout(new BoxLayout(qaPanel, BoxLayout.Y_AXIS));
        qaPanel.setBorder(BorderFactory.createTitledBorder("Questions & Answers"));

        refreshQuestionsAndAnswers(qaPanel, majorID);

        // ===== Ask question panel =====
        JPanel askPanel = new JPanel(new BorderLayout());
        askPanel.setBorder(BorderFactory.createTitledBorder("Ask a Question"));
        JTextField questionField = new JTextField();
        JButton askBtn = new JButton("Ask Question");
        askBtn.setBackground(new Color(100, 150, 255));
        askBtn.setForeground(Color.WHITE);
        askBtn.setFocusPainted(false);

        askBtn.addActionListener(e -> {
            String qText = questionField.getText();
            if (!qText.isEmpty()) {
                Dao.addQuestion(0, majorID, qText); // public question
                questionField.setText("");
                qaPanel.removeAll();
                refreshQuestionsAndAnswers(qaPanel, majorID);
                qaPanel.revalidate();
                qaPanel.repaint();
            }
        });

        askPanel.add(questionField, BorderLayout.CENTER);
        askPanel.add(askBtn, BorderLayout.EAST);

        mainPanel.add(qaPanel);
        mainPanel.add(Box.createVerticalStrut(10));
        mainPanel.add(askPanel);

        // ===== Scroll Pane for everything =====
        JScrollPane scrollPane = new JScrollPane(mainPanel);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        add(scrollPane);

        setVisible(true);
    }

    private void refreshQuestionsAndAnswers(JPanel qaPanel, int majorID) {
        List<Question> questions = Dao.getQuestionsByMajor(majorID);
        for (Question q : questions) {
            JPanel singleQ = new JPanel();
            singleQ.setLayout(new BoxLayout(singleQ, BoxLayout.Y_AXIS));
            singleQ.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(Color.GRAY, 1, true),
                    BorderFactory.createEmptyBorder(10, 10, 10, 10)
            ));
            singleQ.setBackground(new Color(245, 245, 245)); // light gray
            singleQ.setMaximumSize(new Dimension(900, 180));

            JLabel qLabel = new JLabel("<html><b>Q: </b>" + q.getQuestionText() + "</html>");
            qLabel.setFont(new Font("Arial", Font.BOLD, 16));
            singleQ.add(qLabel);
            singleQ.add(Box.createVerticalStrut(6));

            List<Answer> answers = Dao.getAnswersByQuestion(q.getQuestionID());
            for (Answer a : answers) {
                JPanel ansPanel = new JPanel(new BorderLayout());
                ansPanel.setBackground(new Color(220, 245, 250)); // light cyan
                ansPanel.setBorder(BorderFactory.createEmptyBorder(5, 15, 5, 5)); // indent
                JLabel aLabel = new JLabel("<html><i>A: </i>" + a.getAnswerText() + "</html>");
                aLabel.setFont(new Font("Arial", Font.BOLD, 15));
                ansPanel.add(aLabel, BorderLayout.CENTER);
                singleQ.add(ansPanel);
                singleQ.add(Box.createVerticalStrut(4));
            }

            JTextField answerField = new JTextField();
            answerField.setMaximumSize(new Dimension(900, 30));
            JButton answerBtn = new JButton("Submit Answer");
            answerBtn.setBackground(new Color(100, 200, 150));
            answerBtn.setForeground(Color.WHITE);
            answerBtn.setFocusPainted(false);

            answerBtn.addActionListener(e -> {
                String answerText = answerField.getText();
                if (!answerText.isEmpty()) {
                    Dao.addAnswer(q.getQuestionID(), 0, answerText); // public answer
                    answerField.setText("");
                    qaPanel.removeAll();
                    refreshQuestionsAndAnswers(qaPanel, majorID);
                    qaPanel.revalidate();
                    qaPanel.repaint();
                }
            });

            singleQ.add(answerField);
            singleQ.add(Box.createVerticalStrut(4));
            singleQ.add(answerBtn);
            qaPanel.add(singleQ);
            qaPanel.add(Box.createVerticalStrut(8));
        }
    }

    private String toEmbeddableYouTubeUrl(String raw) {
        if (raw == null) return "";
        String url = raw.trim();
        try {
            if (url.contains("youtube.com/watch?v=")) {
                String id = url.substring(url.indexOf("watch?v=") + 8);
                int amp = id.indexOf('&'); if (amp > -1) id = id.substring(0, amp);
                return "https://www.youtube.com/embed/" + id + "?autoplay=0&rel=0";
            }
            if (url.contains("youtu.be/")) {
                String id = url.substring(url.indexOf("youtu.be/") + 9);
                int q = id.indexOf('?'); if (q > -1) id = id.substring(0, q);
                return "https://www.youtube.com/embed/" + id + "?autoplay=0&rel=0";
            }
            if (url.contains("youtube.com/shorts/")) {
                String id = url.substring(url.indexOf("shorts/") + 7);
                int q = id.indexOf('?'); if (q > -1) id = id.substring(0, q);
                return "https://www.youtube.com/embed/" + id + "?autoplay=0&rel=0";
            }
        } catch (Exception ignored) {}
        return url;
    }
}
