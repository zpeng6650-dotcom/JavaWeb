package com.mycinema.util;

import java.sql.*;

public final class DBUtil {
    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    private DBUtil() {}

    public static Connection getConnection() throws SQLException {
        String url = System.getenv().getOrDefault("MYCINEMA_URL",
                "jdbc:mysql://localhost:3306/MyCinema?characterEncoding=UTF-8&serverTimezone=Asia/Shanghai");
        return DriverManager.getConnection(url, System.getenv("MYCINEMA_USER"),
                System.getenv("MYCINEMA_PASSWORD"));
    }

    public static void close(Connection conn, Statement stmt, ResultSet rs) {
        try (conn; stmt; rs) {
            // 按结果集、语句、连接的顺序释放资源。
        } catch (SQLException e) {
            throw new IllegalStateException("关闭数据库资源失败", e);
        }
    }
}
