package com.example.mvcdemo.servlet.web.frontController.v5.adapter;

import com.example.mvcdemo.servlet.web.frontController.ModelView;
import com.example.mvcdemo.servlet.web.frontController.v3.ControllerV3;
import com.example.mvcdemo.servlet.web.frontController.v4.ControllerV4;
import com.example.mvcdemo.servlet.web.frontController.v5.MyHandlerAdapter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class ControllerV4HandlerAdapter implements MyHandlerAdapter {
    @Override
    public boolean supports(Object handler) {
        return handler instanceof ControllerV4;
    }

    @Override
    public ModelView handle(HttpServletRequest req, HttpServletResponse resp, Object handler) throws ServletException, IOException {
        ControllerV4 controller = (ControllerV4) handler;

        Map<String, Object> paramMap = getParamMap(req);
        Map<String, Object> model = new HashMap<>();

        String viewName = controller.process(paramMap, model);
        ModelView modelView = new ModelView(viewName);
        modelView.setModel(model);

        return modelView;
    }

    private static Map<String, Object> getParamMap(HttpServletRequest req) {
        Map<String, Object> paramMap = new HashMap<>();

        req.getParameterNames().asIterator()
                .forEachRemaining( param -> paramMap.put(param, req.getParameter(param)));
        return paramMap;
    }
}
