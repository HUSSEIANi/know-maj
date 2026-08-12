package knowmaj;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AnswersDAO {
    private Connection connection;
    
    public AnswersDAO(Connection connection) {
        this.connection = connection;
    }
    
    // Save a new answer
    public boolean saveAnswer(Answer answer) {
        String sql = "INSERT INTO Answers (QuestionID, ExpID, AnswerText) VALUES (?, ?, ?)";
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setInt(1, answer.getQuestionID());
            pstmt.setInt(2, answer.getExpID());
            pstmt.setString(3, answer.getAnswerText());
            
            int affectedRows = pstmt.executeUpdate();
            
            if (affectedRows > 0) {
                // Get the generated AnswerID
                try (ResultSet generatedKeys = pstmt.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        answer.setAnswerID(generatedKeys.getInt(1));
                    }
                }
                return true;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
    
    // Get answer by question ID
    public Answer getAnswerByQuestionID(int questionID) {
        String sql = "SELECT * FROM Answers WHERE QuestionID = ?";
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, questionID);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                Answer answer = new Answer();
                answer.setAnswerID(rs.getInt("AnswerID"));
                answer.setQuestionID(rs.getInt("QuestionID"));
                answer.setExpID(rs.getInt("ExpID"));
                answer.setAnswerText(rs.getString("AnswerText"));
                answer.setAnsweredAt(rs.getTimestamp("AnsweredAt"));
                
                return answer;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    
    // Get all answers for a list of questions
    public List<Answer> getAnswersByQuestionIDs(List<Integer> questionIDs) {
        List<Answer> answers = new ArrayList<>();
        
        if (questionIDs.isEmpty()) {
            return answers;
        }
        
        // Create placeholders for IN clause
        String placeholders = String.join(",", questionIDs.stream().map(id -> "?").toArray(String[]::new));
        String sql = "SELECT * FROM Answers WHERE QuestionID IN (" + placeholders + ")";
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            // Set parameters
            for (int i = 0; i < questionIDs.size(); i++) {
                pstmt.setInt(i + 1, questionIDs.get(i));
            }
            
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                Answer answer = new Answer();
                answer.setAnswerID(rs.getInt("AnswerID"));
                answer.setQuestionID(rs.getInt("QuestionID"));
                answer.setExpID(rs.getInt("ExpID"));
                answer.setAnswerText(rs.getString("AnswerText"));
                answer.setAnsweredAt(rs.getTimestamp("AnsweredAt"));
                
                answers.add(answer);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return answers;
    }
    
    // Update an existing answer
    public boolean updateAnswer(int answerID, String newAnswerText) {
        String sql = "UPDATE Answers SET AnswerText = ?, AnsweredAt = GETDATE() WHERE AnswerID = ?";
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, newAnswerText);
            pstmt.setInt(2, answerID);
            
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
    
    // Delete answer by ID
    public boolean deleteAnswer(int answerID) {
        String sql = "DELETE FROM Answers WHERE AnswerID = ?";
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, answerID);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
    
    // Check if a question has an answer
    public boolean hasAnswer(int questionID) {
        String sql = "SELECT COUNT(*) FROM Answers WHERE QuestionID = ?";
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, questionID);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
    
    // Get experienced person name by ID (utility method)
    public String getExperiencedPersonNameByID(int expID) {
        String sql = "SELECT FullName FROM ExperiencedPeople WHERE ExpID = ?";
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, expID);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return rs.getString("FullName");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return "Unknown Expert";
    }
}