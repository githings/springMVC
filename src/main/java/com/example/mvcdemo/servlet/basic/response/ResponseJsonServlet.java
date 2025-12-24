package com.example.mvcdemo.servlet.basic.response;

import com.example.mvcdemo.servlet.basic.request.SampleData;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet(name = "responseHeaderServlet3", urlPatterns = "/responseHeader3")
public class ResponseJsonServlet extends HttpServlet {

    private static final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/json; charset=UTF-8");

        SampleData sd = new SampleData();
        sd.setName("admin");
        sd.setAge(20);

        String json = objectMapper.writeValueAsString(sd);

        resp.getWriter().write(json);
    }
}
