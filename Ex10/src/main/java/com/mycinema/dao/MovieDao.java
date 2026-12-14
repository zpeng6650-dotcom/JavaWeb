package com.mycinema.dao;

import com.mycinema.entity.Movie;
import com.mycinema.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class MovieDao {

    public List<Movie> selectAll() {
        List<Movie> movies = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            conn = DBUtil.getConnection();
            String sql = "SELECT Id, MovieCode, CategoryId, Title, Director, DateReleased "
                    + "FROM Movie ORDER BY Id";
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();

            while (rs.next()) {
                movies.add(mapMovie(rs));
            }
        } catch (SQLException e) {
            throw new IllegalStateException("数据库操作失败", e);
        } finally {
            DBUtil.close(conn, ps, rs);
        }

        return movies;
    }

    public Movie selectById(int id) {
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        Movie movie = null;

        try {
            conn = DBUtil.getConnection();
            String sql = "SELECT Id, MovieCode, CategoryId, Title, Director, DateReleased "
                    + "FROM Movie WHERE Id = ?";
            ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            rs = ps.executeQuery();

            if (rs.next()) {
                movie = mapMovie(rs);
            }
        } catch (SQLException e) {
            throw new IllegalStateException("数据库操作失败", e);
        } finally {
            DBUtil.close(conn, ps, rs);
        }

        return movie;
    }

    public boolean insertMovie(Movie movie) {
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            conn = DBUtil.getConnection();
            String sql = "INSERT INTO Movie(MovieCode, CategoryId, Title, Director, DateReleased) "
                    + "VALUES(?, ?, ?, ?, ?)";
            ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, movie.getMovieCode());
            if (movie.getCategoryId() == null) {
                ps.setNull(2, java.sql.Types.INTEGER);
            } else {
                ps.setInt(2, movie.getCategoryId());
            }
            ps.setString(3, movie.getTitle());
            ps.setString(4, movie.getDirector());
            ps.setTimestamp(5, movie.getDateReleased());

            if (ps.executeUpdate() == 0) {
                return false;
            }

            rs = ps.getGeneratedKeys();
            if (rs.next()) {
                movie.setId(rs.getInt(1));
            }
            return true;
        } catch (SQLException e) {
            throw new IllegalStateException("数据库操作失败", e);
        } finally {
            DBUtil.close(conn, ps, rs);
        }
    }

    public boolean deleteById(int id) {
        Connection conn = null;
        PreparedStatement ps = null;

        try {
            conn = DBUtil.getConnection();
            String sql = "DELETE FROM Movie WHERE Id = ?";
            ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new IllegalStateException("数据库操作失败", e);
        } finally {
            DBUtil.close(conn, ps, null);
        }
    }

    private Movie mapMovie(ResultSet rs) throws SQLException {
        Movie movie = new Movie();
        movie.setId(rs.getInt("Id"));
        movie.setMovieCode(rs.getString("MovieCode"));
        movie.setCategoryId(rs.getObject("CategoryId", Integer.class));
        movie.setTitle(rs.getString("Title"));
        movie.setDirector(rs.getString("Director"));
        movie.setDateReleased(rs.getTimestamp("DateReleased"));
        return movie;
    }
}
