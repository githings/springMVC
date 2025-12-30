package com.example.mvcdemo.servlet.web.frontController.v1.controller;

import com.example.mvcdemo.domain.member.Member;
import com.example.mvcdemo.domain.member.MemberRepository;
import com.example.mvcdemo.servlet.web.frontController.v1.ControllerV1;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public class MemberSaveControllerV1 implements ControllerV1 {

    private final MemberRepository memberRepository = MemberRepository.getInstance();

    @Override
    public void process(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String name = req.getParameter("username");
        int age = Integer.parseInt(req.getParameter("age"));

        Member member = new Member(name, age);
        memberRepository.save(member);

        req.setAttribute("member", member);

        String viewPath = "/WEB-INF/views/save-result.jsp";
        req.getRequestDispatcher(viewPath).forward(req, resp);
    }
}
