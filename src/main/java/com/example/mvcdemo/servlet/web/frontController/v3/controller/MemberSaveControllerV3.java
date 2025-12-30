package com.example.mvcdemo.servlet.web.frontController.v3.controller;

import com.example.mvcdemo.domain.member.Member;
import com.example.mvcdemo.domain.member.MemberRepository;
import com.example.mvcdemo.servlet.web.frontController.ModelView;
import com.example.mvcdemo.servlet.web.frontController.MyView;
import com.example.mvcdemo.servlet.web.frontController.v2.ControllerV2;
import com.example.mvcdemo.servlet.web.frontController.v3.ControllerV3;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.Map;

public class MemberSaveControllerV3 implements ControllerV3 {

    private final MemberRepository memberRepository = MemberRepository.getInstance();

    @Override
    public ModelView process(Map<String, Object> paramMap) {
        System.out.println("MemberSaveV3");

        String name = paramMap.get("username").toString();
        int age = Integer.parseInt(paramMap.get("age").toString());

        Member member = new Member(name, age);
        memberRepository.save(member);

        ModelView modelView=  new ModelView("save-result");
        modelView.getModel().put("member", member);
        return modelView;
    }
}
