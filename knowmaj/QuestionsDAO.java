package knowmaj;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class QuestionsDAO {
    private Connection connection;
    
    public QuestionsDAO(Connection connection) {
        this.connection = connection;
    }
    
    // Save a new question
    public boolean saveQuestion(Question question) {
        String sql = "INSERT INTO Questions (StudentID, QuestionText, MajorID) VALUES (?, ?, ?)";
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setInt(1, question.getStudentID());
            pstmt.setString(2, question.getQuestionText());
            pstmt.setInt(3, question.getMajorID());
            
            int affectedRows = pstmt.executeUpdate();
            
            if (affectedRows > 0) {
                // Get the generated QuestionID
                try (ResultSet generatedKeys = pstmt.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        question.setQuestionID(generatedKeys.getInt(1));
                    }
                }
                return true;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
    
    // Get questions by major ID
    public List<Question> getQuestionsByMajorID(int majorID) {
        List<Question> questions = new ArrayList<>();
        String sql = "SELECT * FROM Questions WHERE MajorID = ? ORDER BY CreatedAt DESC";
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, majorID);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                Question question = new Question();
                question.setQuestionID(rs.getInt("QuestionID"));
                question.setStudentID(rs.getInt("StudentID"));
                question.setQuestionText(rs.getString("QuestionText"));
                question.setMajorID(rs.getInt("MajorID"));
                question.setCreatedAt(rs.getTimestamp("CreatedAt"));
                
                questions.add(question);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return questions;
    }
    
    // Get question by ID
    public Question getQuestionByID(int questionID) {
        String sql = "SELECT * FROM Questions WHERE QuestionID = ?";
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, questionID);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                Question question = new Question();
                question.setQuestionID(rs.getInt("QuestionID"));
                question.setStudentID(rs.getInt("StudentID"));
                question.setQuestionText(rs.getString("QuestionText"));
                question.setMajorID(rs.getInt("MajorID"));
                question.setCreatedAt(rs.getTimestamp("CreatedAt"));
                
                return question;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    
    // Get all questions
    public List<Question> getAllQuestions() {
        List<Question> questions = new ArrayList<>();
        String sql = "SELECT * FROM Questions ORDER BY CreatedAt DESC";
        
        try (Statement stmt = connection.createStatement()) {
            ResultSet rs = stmt.executeQuery(sql);
            
            while (rs.next()) {
                Question question = new Question();
                question.setQuestionID(rs.getInt("QuestionID"));
                question.setStudentID(rs.getInt("StudentID"));
                question.setQuestionText(rs.getString("QuestionText"));
                question.setMajorID(rs.getInt("MajorID"));
                question.setCreatedAt(rs.getTimestamp("CreatedAt"));
                
                questions.add(question);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return questions;
    }
    
    // Delete question by ID
    public boolean deleteQuestion(int questionID) {
        String sql = "DELETE FROM Questions WHERE QuestionID = ?";
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, questionID);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
    
    // Get student name by student ID (utility method)
    public String getStudentNameByID(int studentID) {
        String sql = "SELECT username FROM Student WHERE studentID = ?";
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, studentID);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return rs.getString("username");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return "Unknown Student";
    }
}