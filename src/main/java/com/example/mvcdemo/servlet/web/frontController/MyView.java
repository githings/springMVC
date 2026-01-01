package com.example.mvcdemo.servlet.web.frontController;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.Map;

public class MyView {
    private final String viewPath;

    public MyView(String viewPath) {
        this.viewPath = viewPath;
    }

    public void render(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher(viewPath).forward(req, resp);
    }

    public void render(HttpServletRequest req, HttpServletResponse resp, ModelView modelView) throws ServletException, IOException {
        modelView.getModel().forEach(req::setAttribute);
        req.getRequestDispatcher(viewPath).forward(req, resp);
    }

    public void render(HttpServletRequest req, HttpServletResponse resp, Map<String, Object> model) throws ServletException, IOException {
        model.forEach(req::setAttribute);
        req.getRequestDispatcher(viewPath).forward(req, resp);
    }
}
