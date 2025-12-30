package com.example.mvcdemo.servlet.web.frontController.v3;

import com.example.mvcdemo.servlet.web.frontController.ModelView;
import com.example.mvcdemo.servlet.web.frontController.MyView;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.Map;

public interface ControllerV3 {

    ModelView process(Map<String, Object> paramMap);
}
