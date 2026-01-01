package com.example.mvcdemo.servlet.web.frontController.v4.controller;

import com.example.mvcdemo.domain.member.Member;
import com.example.mvcdemo.domain.member.MemberRepository;
import com.example.mvcdemo.servlet.web.frontController.ModelView;
import com.example.mvcdemo.servlet.web.frontController.v4.ControllerV4;

import java.util.Map;

public class MemberSaveControllerV4 implements ControllerV4 {

    private final MemberRepository memberRepository = MemberRepository.getInstance();

    @Override
    public String process(Map<String, Object> paramMap, Map<String, Object> model) {
        System.out.println("MemberSaveV3");

        String name = paramMap.get("username").toString();
        int age = Integer.parseInt(paramMap.get("age").toString());

        Member member = new Member(name, age);
        memberRepository.save(member);

        model.put("member", member);
        return "save-result";
    }
}
