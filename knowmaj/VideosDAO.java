package knowmaj;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;



public class VideosDAO {
    private final Connection conn;

    public VideosDAO(Connection conn) {
        this.conn = conn;
    }

    public Video getVideoByMajor(String majorName) {
        String sql = "SELECT TOP 1 VideoID, Title, Description, VideoURL, MajorName " +
                     "FROM Videos WHERE MajorName = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, majorName);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Video v = new Video();
                    v.setVideoID(rs.getInt("VideoID"));
                    v.setTitle(rs.getString("Title"));
                    v.setDescription(rs.getString("Description"));
                    v.setVideoURL(rs.getString("VideoURL"));
                    v.setMajorName(rs.getString("MajorName"));
                    return v;
                }
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return null;
    }
}
