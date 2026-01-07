package com.example.mvcdemo.servlet.web.springMVC.v2;

import com.example.mvcdemo.domain.member.Member;
import com.example.mvcdemo.domain.member.MemberRepository;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import java.util.List;

@Controller
@RequestMapping("/springmvc/v2/members/")
public class SpringMemberFormControllerV2 {

    private final MemberRepository memberRepository = MemberRepository.getInstance();


    @RequestMapping("/new-form")
    public ModelAndView process() {
        System.out.println("SpringMemberFormControllerV2");
        return new ModelAndView( "new-form");
    }

    @RequestMapping("/list")
    public ModelAndView list() {
        System.out.println("SpringMemberFormControllerV2List");

        List<Member> members = memberRepository.findAll();
        ModelAndView mav = new ModelAndView("members");
        mav.addObject("members", members);

        return mav;
    }


    @RequestMapping("/save")
    public ModelAndView save(HttpServletRequest req, HttpServletResponse resp) {
        System.out.println("SpringMemberFormControllerV2Save");

        String username  = req.getParameter("username").toString();
        int age = Integer.parseInt(req.getParameter("age").toString());

        Member member = new Member(username, age);
        memberRepository.save(member);

        ModelAndView mav = new ModelAndView("save-result");
        mav.addObject("member", member);

        return mav;
    }


}
