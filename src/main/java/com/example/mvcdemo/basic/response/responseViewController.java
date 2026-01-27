package com.example.mvcdemo.basic.response;


import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Slf4j
@Controller
public class responseViewController {

    @RequestMapping("/res-view-v1")
    public ModelAndView resViewV1() {
        log.info("res-view-v1");

        ModelAndView modelAndView = new ModelAndView();
        modelAndView.setViewName("response/hello");
        modelAndView.addObject("message", "Hello World");

        return modelAndView;
    }


    @RequestMapping("/res-view-v2")
    public String resViewV2(Model model) {
        log.info("res-view-v2");
        model.addAttribute("message", "Hello World");

        return "response/hello";
    }

    @RequestMapping("/response/hello")
    public void resViewV3(Model model) {
        log.info("res-view-v3");
        model.addAttribute("message", "Hello World");
    }
}
