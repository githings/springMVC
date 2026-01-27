package com.example.mvcdemo.basic.response;

import com.example.mvcdemo.basic.HelloDate;
import jakarta.servlet.http.HttpServletResponse;
import lombok.Getter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;

import java.io.IOException;

@Slf4j
@Controller
public class ResponseBodyController {

    @GetMapping("/res-body-string-v1")
    public void resViewV1(HttpServletResponse response) throws IOException {
        response.getWriter().write("ok");
    }

    @GetMapping("/res-body-string-v2")
    public ResponseEntity<String> resViewV2() throws IOException {
        return ResponseEntity.ok("ok");
    }

    @ResponseBody
    @GetMapping("/res-body-string-v3")
    public String resViewV3() throws IOException {
        return "ok";
    }

    @ResponseStatus(HttpStatus.OK)
    @ResponseBody
    @GetMapping("/res-body-string-v4")
    public HelloDate resViewV4() throws IOException {
        HelloDate  helloDate = new HelloDate();
        return helloDate;
    }
}
