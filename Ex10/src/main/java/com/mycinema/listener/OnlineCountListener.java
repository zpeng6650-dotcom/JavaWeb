package com.mycinema.listener;

import jakarta.servlet.annotation.WebListener;
import jakarta.servlet.http.*;
import java.util.concurrent.atomic.AtomicInteger;

@WebListener
public class OnlineCountListener implements HttpSessionListener {
    private AtomicInteger counter(HttpSessionEvent event) {
        var app = event.getSession().getServletContext();
        return (AtomicInteger) app.getAttribute("onlineCount");
    }

    @Override
    public void sessionCreated(HttpSessionEvent event) {
        int n = counter(event).incrementAndGet();
        System.out.println("Session 创建，在线人数：" + n);
    }

    @Override
    public void sessionDestroyed(HttpSessionEvent event) {
        int n = counter(event).decrementAndGet();
        System.out.println("Session 销毁，在线人数：" + n);
    }
}
