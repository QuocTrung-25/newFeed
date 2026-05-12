package Model;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import Controller.DBConnection;
import Model.User; // Cần thêm dòng này
import Model.Post; // Cần thêm dòng này

public class SeachDAO {

    // 1. Tìm kiếm người dùng theo tên
    public List<User> timKiem(String keyword) {
        List<User> list = new ArrayList<>();
        String sql = "SELECT * FROM Users WHERE full_name LIKE ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, "%" + keyword + "%");
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                // Đảm bảo constructor User khớp với các cột này
                list.add(new User(
                    rs.getInt("user_id"), 
                    rs.getString("full_name"), 
                    rs.getString("username")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }


    // 2. Lấy News Feed (Bài viết từ những người đang theo dõi)
    public List<Post> getNewsFeed(int currentUserId) {
        List<Post> list = new ArrayList<>();
        String sql = "SELECT p.*, u.full_name FROM Posts p " +
                     "JOIN Users u ON p.user_id = u.user_id " +
                     "WHERE p.user_id IN (SELECT following_id FROM Follows WHERE follower_id = ?) " +
                     "OR p.user_id = ? " +
                     "ORDER BY p.created_at DESC";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, currentUserId);
            ps.setInt(2, currentUserId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Post(rs.getInt("post_id"), rs.getString("full_name"), 
                                  rs.getString("content"), rs.getTimestamp("created_at")));
            }
        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }
    
}