package com.example.mvcdemo.servlet.web.springMVC.v3;

import com.example.mvcdemo.domain.member.Member;
import com.example.mvcdemo.domain.member.MemberRepository;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import java.util.List;

@Controller
@RequestMapping("/springmvc/v3/members/")
public class SpringMemberFormControllerV3 {

    private final MemberRepository memberRepository = MemberRepository.getInstance();


    @RequestMapping("/new-form")
    public String process() {
        System.out.println("SpringMemberFormControllerV3");
        return "new-form";
    }

    @RequestMapping("/list")
    public String list(Model model) {
        System.out.println("SpringMemberFormControllerV3List");

        List<Member> members = memberRepository.findAll();

        model.addAttribute("members", members);

        return "members";
    }


    @RequestMapping("/save")
    public String save(HttpServletRequest req, HttpServletResponse resp,
                       @RequestParam("username") String username,
                       @RequestParam("age") int age,
                       Model model) {

        System.out.println("SpringMemberFormControllerV3Save");


        Member member = new Member(username, age);
        memberRepository.save(member);

        model.addAttribute("member", member);

        return "save-result";
    }


}
