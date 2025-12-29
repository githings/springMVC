package com.example.mvcdemo.servlet.web.servletMcv;

import com.example.mvcdemo.domain.member.Member;
import com.example.mvcdemo.domain.member.MemberRepository;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet(name = "mvcMemberSaveServlet", urlPatterns = "/Servlet-mvc/members/save")
public class MvcMemberSaveServlet extends HttpServlet {

    private final MemberRepository memberRepository = MemberRepository.getInstance();

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String username  = req.getParameter("username");
        int age = Integer.parseInt(req.getParameter("age"));

        Member m = new Member(username, age);
        memberRepository.save(m);


        // 이제부터 모델에 데이터를 보관할 것.
        req.setAttribute("member", m);

        String viewPath = "/WEB-INF/views/members/save-result.jsp";
        RequestDispatcher dispatcher = req.getRequestDispatcher(viewPath);
        // 다른 서블랫이나 jsp로 이동하는 기능, 서버 내부에서 다시 호출하는 것
        dispatcher.forward(req, resp);
    }
}
