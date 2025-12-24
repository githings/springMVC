package com.example.mvcdemo.servlet.basic.request;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet(name = "requestHeaderServlet", urlPatterns = "/requestHeader")
public class RequestHeaderServlet extends HttpServlet {

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
//        super.service(req, resp);
        printRequestInfo(req);
    }

    private static void printRequestInfo(HttpServletRequest req) throws IOException {
        System.out.println("request.getMethod = " + req.getMethod());
        System.out.println("request.getRequestURI = " + req.getRequestURI());
        System.out.println("request.getQueryString = " + req.getQueryString());
        System.out.println("request.getRemoteAddr = " + req.getRemoteAddr());
        req.getHeaderNames().asIterator()
                .forEachRemaining(h -> System.out.println("request.getHeaderNames = " + h + " : " + req.getHeader(h)));
        System.out.println("request.getHeader = " + req.getHeader("User-Agent"));
        System.out.println("request.getContentType = " + req.getContentType());
        System.out.println("request.getCharacterEncoding = " + req.getCharacterEncoding());
        System.out.println("request.getContentLength = " + req.getContentLength());
        System.out.println("request.getInputStream = " + req.getInputStream());
        System.out.println("request.getParameterMap = " + req.getParameterMap());
        System.out.println("request.getParameterNames = " + req.getParameterNames());
        System.out.println("request.getProtocol = " + req.getProtocol());
    }
}
