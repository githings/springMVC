package com.example.mvcdemo.servlet.web.servletMcv;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet(name = "mvcMemberFormServlet", urlPatterns = "/Servlet-mvc/members/new-form")
public class MvcMemberFormServlet extends HttpServlet {

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String viewPath = "/WEB-INF/views/members/new-form.jsp";
        RequestDispatcher dispatcher = req.getRequestDispatcher(viewPath);
        // 다른 서블랫이나 jsp로 이동하는 기능, 서버 내부에서 다시 호출하는 것
        dispatcher.forward(req, resp);
    }
}
