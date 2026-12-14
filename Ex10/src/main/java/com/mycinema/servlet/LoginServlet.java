package com.mycinema.servlet;

import com.mycinema.dao.UserDao;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet({"/login", "/logout"})
public class LoginServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        if ("/logout".equals(req.getServletPath())) {
            resp.sendError(405);
            return;
        }
        req.getRequestDispatcher("/WEB-INF/login.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        if ("/logout".equals(req.getServletPath())) {
            req.getSession().invalidate();
            resp.sendRedirect(req.getContextPath() + "/movies");
            return;
        }
        String username = req.getParameter("username");
        try {
            if (new UserDao().authenticate(username, req.getParameter("password"))) {
                HttpSession session = req.getSession();
                req.changeSessionId();
                session.setAttribute("user", username);
                String target = "addMovie".equals(req.getParameter("from")) ? "/addMovie" : "/movies";
                resp.sendRedirect(req.getContextPath() + target);
            } else {
                req.setAttribute("error", "用户名或密码错误，请重新输入。");
                doGet(req, resp);
            }
        } catch (SQLException e) {
            throw new ServletException("用户查询失败", e);
        }
    }
}
