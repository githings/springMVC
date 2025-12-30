package com.example.mvcdemo.servlet.web.frontController.v1;

import com.example.mvcdemo.servlet.web.frontController.v1.controller.MemberFormV1;
import com.example.mvcdemo.servlet.web.frontController.v1.controller.MemberListControllerV1;
import com.example.mvcdemo.servlet.web.frontController.v1.controller.MemberSaveControllerV1;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@WebServlet(name = "frontControllerServletV1", urlPatterns = "/frontController/v1/*")
public class FrontControllerServletV1 extends HttpServlet {

    private Map<String, ControllerV1> controllerMap = new HashMap<>();

    public FrontControllerServletV1() {
        controllerMap.put("/frontController/v1/members/new-form", new MemberFormV1());
        controllerMap.put("/frontController/v1/members/save", new MemberSaveControllerV1());
        controllerMap.put("/frontController/v1/members/list", new MemberListControllerV1());
    }

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
//        super.service(req, resp);
        System.out.println("FrontControllerServletV1" + req.getRequestURI());
        ControllerV1 controller = controllerMap.get(req.getRequestURI().toString());

        if (controller == null) {
            resp.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }

        controller.process(req, resp);
    }
}
