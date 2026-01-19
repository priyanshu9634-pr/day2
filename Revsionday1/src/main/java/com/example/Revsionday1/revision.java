package com.example.Revsionday1;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@Controller
@ResponseBody
public class Revisionday1Application{

    @GetMapping("/")
    public String test1() {
        return "index ";
    }
    @GetMapping("/about")
    public String test2() {
        return "about ";
    }
    @GetMapping("/contact")
    public String test3() {
        return "contact ";
    }


}
