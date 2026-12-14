package com.mycinema.listener;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebListener;
import jakarta.servlet.http.HttpServletRequest;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@WebListener
public class AccessLogListener implements ServletRequestListener {
    private static final DateTimeFormatter FORMAT =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    @Override
    public void requestInitialized(ServletRequestEvent event) {
        if (event.getServletRequest() instanceof HttpServletRequest req) {
            String time = LocalDateTime.now().format(FORMAT);
            System.out.printf("[%s] %s %s %s%n", time, req.getRemoteAddr(),
                    req.getMethod(), req.getRequestURI());
        }
    }
}
