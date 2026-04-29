package com.re.studentapp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping
public class HomeController {

    @GetMapping("/")
    public String getHomepage() {
        return "home/index";
//        return "layout/main";
    }

    @GetMapping("/about")
    public String getAboutPage() {
        return "home/about";
    }

    @GetMapping("/contact")
    public String getContactPage() {
        return "home/contact";
    }
}
