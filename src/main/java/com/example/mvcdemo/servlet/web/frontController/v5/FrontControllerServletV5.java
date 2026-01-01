package com.example.mvcdemo.servlet.web.frontController.v5;

import com.example.mvcdemo.servlet.web.frontController.ModelView;
import com.example.mvcdemo.servlet.web.frontController.MyView;
import com.example.mvcdemo.servlet.web.frontController.v3.controller.MemberFormV3;
import com.example.mvcdemo.servlet.web.frontController.v3.controller.MemberListControllerV3;
import com.example.mvcdemo.servlet.web.frontController.v3.controller.MemberSaveControllerV3;
import com.example.mvcdemo.servlet.web.frontController.v4.ControllerV4;
import com.example.mvcdemo.servlet.web.frontController.v4.controller.MemberFormV4;
import com.example.mvcdemo.servlet.web.frontController.v4.controller.MemberListControllerV4;
import com.example.mvcdemo.servlet.web.frontController.v4.controller.MemberSaveControllerV4;
import com.example.mvcdemo.servlet.web.frontController.v5.adapter.ControllerV3HandlerAdapter;
import com.example.mvcdemo.servlet.web.frontController.v5.adapter.ControllerV4HandlerAdapter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@WebServlet(name = "frontControllerServletV5", urlPatterns = "/frontController/v5/*")
public class FrontControllerServletV5 extends HttpServlet {

    private Map<String, Object> handlerMap = new HashMap<>();
    private List<MyHandlerAdapter> handlerAdapterList = new ArrayList<>();

    public FrontControllerServletV5() {
        handlerMap.put("/frontController/v5/v3/members/new-form", new MemberFormV3());
        handlerMap.put("/frontController/v5/v3/members/save", new MemberSaveControllerV3());
        handlerMap.put("/frontController/v5/v3/members/list", new MemberListControllerV3());
        handlerMap.put("/frontController/v5/v4/members/new-form", new MemberFormV4());
        handlerMap.put("/frontController/v5/v4/members/save", new MemberSaveControllerV4());
        handlerMap.put("/frontController/v5/v4/members/list", new MemberListControllerV4());

        handlerAdapterList.add(new ControllerV3HandlerAdapter());
        handlerAdapterList.add(new ControllerV4HandlerAdapter());
    }

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
//        super.service(req, resp);

        // get Handler
        System.out.println("FrontControllerServletV5" + req.getRequestURI());
        Object handler = handlerMap.get(req.getRequestURI().toString());

        if (handler == null) {
            resp.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }

        MyHandlerAdapter myHandlerAdapter = handlerAdapterList.stream()
                .filter(handlerAdapter -> handlerAdapter.supports(handler))
                .findFirst().orElseThrow(() -> new IllegalStateException("No HandlerAdapter"));

        ModelView modelView = myHandlerAdapter.handle(req, resp, handler);

        String viewName = modelView.getViewName();
        viewResolver(viewName).render(req, resp, modelView.getModel());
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
