/**
 *
 * @author Hasan
 */
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package knowmaj;

/**
 *
 * @author Hasan
 */
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ExpDAO {

    // Register new user
    public boolean registerExp(String name, String email, String password, String major, String uni, String job, String exp) {
        String sql = "INSERT INTO ExperiencedPeople (FullName, email, passwordHash, MajorName, university, currentJob, expYears) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBconnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, name);
            stmt.setString(2, email);
            stmt.setString(3, password);  // ⚠️ You should hash this in real apps
            stmt.setString(4, major);
            stmt.setString(5, uni);
            stmt.setString(6, job);
            stmt.setString(7, exp);

            int rows = stmt.executeUpdate();
            return rows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Authenticate user
    public boolean authenticateExp(String name, String password) {
        String sql = "SELECT * FROM ExperiencedPeople WHERE FullName=? AND passwordHash=?";
        try (Connection conn = DBconnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, name);
            stmt.setString(2, password);

            ResultSet rs = stmt.executeQuery();
            return rs.next(); // true if user exists

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}


