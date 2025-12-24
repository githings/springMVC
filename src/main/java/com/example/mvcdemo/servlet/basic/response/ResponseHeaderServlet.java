package com.example.mvcdemo.servlet.basic.response;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;

import java.io.IOException;

@WebServlet(name = "responseHeaderServlet", urlPatterns = "/responseHeader")
public class ResponseHeaderServlet extends HttpServlet {

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setStatus(HttpServletResponse.SC_FOUND);
        resp.setHeader("Content-Type", "text/plain; charset=UTF-8");
        resp.setHeader("gogog", "Servlet 4.0");
        Cookie cookie = new Cookie("usernamrerr", "admin3");
        cookie.setMaxAge(60 * 60 * 24);
        resp.addCookie(cookie);

//        resp.setHeader("Location", "https://www.naver.com");
        resp.sendRedirect("https://www.naver.com");






        resp.getWriter().write("Hello Servlet");
    }
}
