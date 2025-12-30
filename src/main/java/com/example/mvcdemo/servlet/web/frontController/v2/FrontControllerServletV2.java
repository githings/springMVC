package com.example.mvcdemo.servlet.web.frontController.v2;

import com.example.mvcdemo.servlet.web.frontController.MyView;
import com.example.mvcdemo.servlet.web.frontController.v1.ControllerV1;
import com.example.mvcdemo.servlet.web.frontController.v1.controller.MemberFormV1;
import com.example.mvcdemo.servlet.web.frontController.v1.controller.MemberListControllerV1;
import com.example.mvcdemo.servlet.web.frontController.v1.controller.MemberSaveControllerV1;
import com.example.mvcdemo.servlet.web.frontController.v2.controller.MemberFormV2;
import com.example.mvcdemo.servlet.web.frontController.v2.controller.MemberListControllerV2;
import com.example.mvcdemo.servlet.web.frontController.v2.controller.MemberSaveControllerV2;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@WebServlet(name = "frontControllerServletV2", urlPatterns = "/frontController/v2/*")
public class FrontControllerServletV2 extends HttpServlet {

    private Map<String, ControllerV2> controllerMap = new HashMap<>();

    public FrontControllerServletV2() {
        controllerMap.put("/frontController/v2/members/new-form", new MemberFormV2());
        controllerMap.put("/frontController/v2/members/save", new MemberSaveControllerV2());
        controllerMap.put("/frontController/v2/members/list", new MemberListControllerV2());
    }

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
//        super.service(req, resp);
        System.out.println("FrontControllerServletV2" + req.getRequestURI());
        ControllerV2 controller = controllerMap.get(req.getRequestURI().toString());

        if (controller == null) {
            resp.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }

        MyView myView = controller.process(req, resp);

        myView.render(req, resp);
    }
}
