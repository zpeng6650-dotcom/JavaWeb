package com.mycinema.dao;

import com.mycinema.util.DBUtil;
import java.sql.*;

public class UserDao {
    public boolean authenticate(String username, String password) throws SQLException {
        // 沿用实验数据库的 User 表，登录后仅将用户名放入会话。
        String sql = "SELECT 1 FROM User WHERE Username = ? AND BINARY Password = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username);
            ps.setString(2, password);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }
}
