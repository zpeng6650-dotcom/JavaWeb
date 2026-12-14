package com.mycinema.dao;

import com.mycinema.entity.Category;
import com.mycinema.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class CategoryDao {

    public List<Category> selectAll() {
        List<Category> categories = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            conn = DBUtil.getConnection();
            String sql = "SELECT Id, Name FROM Category ORDER BY Id";
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();

            while (rs.next()) {
                Category category = new Category();
                category.setId(rs.getInt("Id"));
                category.setName(rs.getString("Name"));
                categories.add(category);
            }
        } catch (SQLException e) {
            throw new IllegalStateException("数据库操作失败", e);
        } finally {
            DBUtil.close(conn, ps, rs);
        }

        return categories;
    }

    public Category selectById(int id) {
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        Category category = null;

        try {
            conn = DBUtil.getConnection();
            String sql = "SELECT Id, Name FROM Category WHERE Id = ?";
            ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            rs = ps.executeQuery();

            if (rs.next()) {
                category = new Category();
                category.setId(rs.getInt("Id"));
                category.setName(rs.getString("Name"));
            }
        } catch (SQLException e) {
            throw new IllegalStateException("数据库操作失败", e);
        } finally {
            DBUtil.close(conn, ps, rs);
        }

        return category;
    }

    public boolean insert(Category category) {
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            conn = DBUtil.getConnection();
            String sql = "INSERT INTO Category(Name) VALUES(?)";
            ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, category.getName());

            if (ps.executeUpdate() == 0) {
                return false;
            }

            rs = ps.getGeneratedKeys();
            if (rs.next()) {
                category.setId(rs.getInt(1));
            }
            return true;
        } catch (SQLException e) {
            throw new IllegalStateException("数据库操作失败", e);
        } finally {
            DBUtil.close(conn, ps, rs);
        }
    }

    public boolean update(Category category) {
        Connection conn = null;
        PreparedStatement ps = null;

        try {
            conn = DBUtil.getConnection();
            String sql = "UPDATE Category SET Name = ? WHERE Id = ?";
            ps = conn.prepareStatement(sql);
            ps.setString(1, category.getName());
            ps.setInt(2, category.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new IllegalStateException("数据库操作失败", e);
        } finally {
            DBUtil.close(conn, ps, null);
        }
    }

    public boolean deleteById(int id) {
        Connection conn = null;
        PreparedStatement ps = null;

        try {
            conn = DBUtil.getConnection();
            String sql = "DELETE FROM Category WHERE Id = ?";
            ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new IllegalStateException("数据库操作失败", e);
        } finally {
            DBUtil.close(conn, ps, null);
        }
    }
}
