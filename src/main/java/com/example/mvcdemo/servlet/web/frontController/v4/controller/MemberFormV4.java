package com.example.mvcdemo.servlet.web.frontController.v4.controller;

import com.example.mvcdemo.servlet.web.frontController.v4.ControllerV4;

import java.util.Map;

public class MemberFormV4 implements ControllerV4 {

    @Override
    public String process(Map<String, Object> paramMap, Map<String, Object> model) {
        System.out.println("MemberFormV4");
        return "new-form";
    }
}
