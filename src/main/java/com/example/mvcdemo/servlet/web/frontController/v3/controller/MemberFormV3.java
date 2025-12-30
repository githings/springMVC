package com.example.mvcdemo.servlet.web.frontController.v3.controller;

import com.example.mvcdemo.servlet.web.frontController.ModelView;
import com.example.mvcdemo.servlet.web.frontController.MyView;
import com.example.mvcdemo.servlet.web.frontController.v2.ControllerV2;
import com.example.mvcdemo.servlet.web.frontController.v3.ControllerV3;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.Map;

public class MemberFormV3 implements ControllerV3 {

    @Override
    public ModelView process(Map<String, Object> paramMap) {
        System.out.println("MemberFormV1");
        return new ModelView("new-form");
    }
}
