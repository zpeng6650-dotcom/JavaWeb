package com.mycinema.servlet;

import com.mycinema.dao.*;
import com.mycinema.entity.Movie;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.Timestamp;
import java.time.*;
import java.time.format.DateTimeParseException;

@WebServlet("/addMovie")
public class AddMovieServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        resp.setHeader("Cache-Control", "no-store");
        req.setAttribute("categories", new CategoryDao().selectAll());
        req.getRequestDispatcher("/WEB-INF/add.jsp").forward(req, resp);
    }

    private String field(HttpServletRequest req, String name, int max) {
        String value = req.getParameter(name);
        if (value == null || value.isBlank() || value.strip().length() > max)
            throw new IllegalArgumentException();
        return value.strip();
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        try {
            int category = Integer.parseInt(field(req, "category", 10));
            if (new CategoryDao().selectById(category) == null) throw new IllegalArgumentException();
            LocalDate date = LocalDate.parse(field(req, "date", 10));
            Movie movie = new Movie(0, field(req, "code", 30), category, field(req, "title", 100),
                    field(req, "director", 100), Timestamp.valueOf(date.atStartOfDay()));
            if (new MovieDao().insertMovie(movie)) {
                resp.sendRedirect(req.getContextPath() + "/movies");
                return;
            }
            req.setAttribute("error", "电影未保存，请检查编号。");
        } catch (IllegalArgumentException | DateTimeParseException e) {
            req.setAttribute("error", "请检查电影信息、类型和上映日期。");
        }
        doGet(req, resp);
    }
}
