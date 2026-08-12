/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package knowmaj;

/**
 *
 * @author Hasan
 */
import java.sql.*;
import java.util.ArrayList;

public class MajorsDAO {
    public static ArrayList<Majors> getAllMajors() {
        ArrayList<Majors> list = new ArrayList<>();
        try {
            Connection conn = DBconnection.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT MajorID, MajorName, faculty, ImageURL FROM Majors where faculty=?");

            while(rs.next()) {
                list.add(new Majors(
                    rs.getInt("MajorID"),
                    rs.getString("MajorName"),
                    rs.getString("Faculty"),
                    rs.getString("ImageURL")
                ));
            }

            rs.close();
            stmt.close();
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}

