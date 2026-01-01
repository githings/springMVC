package com.example.mvcdemo.servlet.web.frontController.v4;

import com.example.mvcdemo.servlet.web.frontController.ModelView;
import com.example.mvcdemo.servlet.web.frontController.MyView;
import com.example.mvcdemo.servlet.web.frontController.v4.controller.MemberFormV4;
import com.example.mvcdemo.servlet.web.frontController.v4.controller.MemberListControllerV4;
import com.example.mvcdemo.servlet.web.frontController.v4.controller.MemberSaveControllerV4;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@WebServlet(name = "frontControllerServletV4", urlPatterns = "/frontController/v4/*")
public class FrontControllerServletV4 extends HttpServlet {

    private Map<String, ControllerV4> controllerMap = new HashMap<>();

    public FrontControllerServletV4() {
        controllerMap.put("/frontController/v4/members/new-form", new MemberFormV4());
        controllerMap.put("/frontController/v4/members/save", new MemberSaveControllerV4());
        controllerMap.put("/frontController/v4/members/list", new MemberListControllerV4());
    }

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
//        super.service(req, resp);
        System.out.println("FrontControllerServletV2" + req.getRequestURI());
        ControllerV4 controller = controllerMap.get(req.getRequestURI().toString());

        if (controller == null) {
            resp.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }

        Map<String, Object> paramMap = getParamMap(req);
        Map<String, Object> model = new HashMap<>();

        String viewName = controller.process(paramMap, model);

        viewResolver(viewName).render(req, resp, model);
    }

    private static MyView viewResolver(String viewName) {
        return new MyView("/WEB-INF/views/" + viewName + ".jsp");
    }

    private static Map<String, Object> getParamMap(HttpServletRequest req) {
        Map<String, Object> paramMap = new HashMap<>();

        req.getParameterNames().asIterator()
                .forEachRemaining( param -> paramMap.put(param, req.getParameter(param)));
        return paramMap;
    }
}
