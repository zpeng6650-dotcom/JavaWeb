package com.mycinema.filter;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebFilter("/*")
public class LogFilter extends HttpFilter {
    @Override
    protected void doFilter(HttpServletRequest req, HttpServletResponse resp,
                            FilterChain chain) throws IOException, ServletException {
        String path = req.getServletPath();
        boolean open = path.equals("/") || path.equals("/movies")
                || path.equals("/login") || path.equals("/favicon.ico")
                || path.startsWith("/static/");
        HttpSession session = req.getSession(false);
        if (open || (session != null && session.getAttribute("user") != null)) {
            chain.doFilter(req, resp);
            return;
        }
        String login = req.getContextPath() + "/login";
        resp.sendRedirect(path.equals("/addMovie") ? login + "?from=addMovie" : login);
    }
}
