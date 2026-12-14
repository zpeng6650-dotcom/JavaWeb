package com.mycinema.servlet;

import com.mycinema.dao.*;
import com.mycinema.entity.*;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.*;

@WebServlet("/movies")
public class MovieServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String q = Objects.toString(req.getParameter("q"), "").strip();
        List<Movie> movies = new MovieDao().selectAll();
        movies.removeIf(m -> !m.getTitle().contains(q) && !m.getDirector().contains(q));
        Map<Integer, String> names = new HashMap<>();
        var categories = (List<?>) getServletContext().getAttribute("categories");
        for (Object item : categories) {
            Category c = (Category) item;
            names.put(c.getId(), c.getName());
        }
        req.setAttribute("categories", names);
        req.setAttribute("movies", movies);
        req.setAttribute("q", q);
        req.getRequestDispatcher("/WEB-INF/movies.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        // req.setCharacterEncoding("UTF-8");
        doGet(req, resp);
    }
}
