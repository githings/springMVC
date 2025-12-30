package com.example.mvcdemo.servlet.web.frontController.v3;

import com.example.mvcdemo.servlet.web.frontController.ModelView;
import com.example.mvcdemo.servlet.web.frontController.MyView;
import com.example.mvcdemo.servlet.web.frontController.v3.controller.MemberFormV3;
import com.example.mvcdemo.servlet.web.frontController.v3.controller.MemberListControllerV3;
import com.example.mvcdemo.servlet.web.frontController.v3.controller.MemberSaveControllerV3;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@WebServlet(name = "frontControllerServletV3", urlPatterns = "/frontController/v3/*")
public class FrontControllerServletV3 extends HttpServlet {

    private Map<String, ControllerV3> controllerMap = new HashMap<>();

    public FrontControllerServletV3() {
        controllerMap.put("/frontController/v3/members/new-form", new MemberFormV3());
        controllerMap.put("/frontController/v3/members/save", new MemberSaveControllerV3());
        controllerMap.put("/frontController/v3/members/list", new MemberListControllerV3());
    }

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
//        super.service(req, resp);
        System.out.println("FrontControllerServletV2" + req.getRequestURI());
        ControllerV3 controller = controllerMap.get(req.getRequestURI().toString());

        if (controller == null) {
            resp.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }

        Map<String, Object> paramMap = getParamMap(req);

        ModelView modelView = controller.process(paramMap);

        viewResolver(modelView).render(req, resp, modelView);
    }

    private static MyView viewResolver(ModelView modelView) {
        return new MyView("/WEB-INF/views/" + modelView.getViewName() + ".jsp");
    }

    private static Map<String, Object> getParamMap(HttpServletRequest req) {
        Map<String, Object> paramMap = new HashMap<>();

        req.getParameterNames().asIterator()
                .forEachRemaining( param -> paramMap.put(param, req.getParameter(param)));
        return paramMap;
    }
}
