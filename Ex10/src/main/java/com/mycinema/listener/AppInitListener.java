package com.mycinema.listener;

import com.mycinema.dao.CategoryDao;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebListener;
import java.util.concurrent.atomic.AtomicInteger;

@WebListener
public class AppInitListener implements ServletContextListener {
    @Override
    public void contextInitialized(ServletContextEvent event) {
        ServletContext app = event.getServletContext();
        var categories = new CategoryDao().selectAll();
        app.setAttribute("categories", categories);
        app.setAttribute("onlineCount", new AtomicInteger());
        System.out.println("电影商城系统启动，已加载 " + categories.size() + " 个分类");
    }

    @Override
    public void contextDestroyed(ServletContextEvent event) {
        System.out.println("电影商城系统关闭");
    }
}
