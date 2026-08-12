package knowmaj;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Dao {

    // Get all questions for a major
    public static List<Question> getQuestionsByMajor(int majorID) {
        List<Question> questions = new ArrayList<>();
        try (Connection conn = DBconnection.getConnection()) {
            String sql = "SELECT * FROM Questions WHERE MajorID = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, majorID);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                questions.add(new Question(
                        rs.getInt("QuestionID"),
                        rs.getInt("StudentID"),
                        rs.getInt("MajorID"),
                        rs.getString("QuestionText")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return questions;
    }

    // Get all answers for a question
    public static List<Answer> getAnswersByQuestion(int questionID) {
        List<Answer> answers = new ArrayList<>();
        try (Connection conn = DBconnection.getConnection()) {
            String sql = "SELECT * FROM Answers WHERE QuestionID = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, questionID);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                answers.add(new Answer(
                        rs.getInt("AnswerID"),
                        rs.getInt("QuestionID"),
                        rs.getInt("ExpID"),
                        rs.getString("AnswerText")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return answers;
    }

    // Add a new question
    public static void addQuestion(int studentID, int majorID, String questionText) {
        try (Connection conn = DBconnection.getConnection()) {
            String sql = "INSERT INTO Questions (StudentID, MajorID, QuestionText) VALUES (?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, studentID);
            ps.setInt(2, majorID);
            ps.setString(3, questionText);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Add a new answer
    public static void addAnswer(int questionID, int expID, String answerText) {
        try (Connection conn = DBconnection.getConnection()) {
            String sql = "INSERT INTO Answers (QuestionID, ExpID, AnswerText) VALUES (?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, questionID);
            ps.setInt(2, expID);
            ps.setString(3, answerText);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
