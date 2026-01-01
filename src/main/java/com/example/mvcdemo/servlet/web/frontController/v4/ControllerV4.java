package com.example.mvcdemo.servlet.web.frontController.v4;

import com.example.mvcdemo.servlet.web.frontController.ModelView;

import java.util.Map;

public interface ControllerV4 {

    /**
     *
     * @param paramMap
     * @param model
     * @return viewName
     */
    String process(Map<String, Object> paramMap, Map<String, Object> model);
}
