package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("message", "สวัสดี อภิวิชญ์ เอกะ");
        model.addAttribute("studentId", "673380517-7");
        return "home"; 
    }

    @GetMapping("/about")
    public String about(Model model) {
        model.addAttribute("message", "อภิวิชญ์ เอกะ นักศึกษาชั้นปีที่ 3 สาขาวิทยาการคอมพิวเตอร์");
        return "about";
    }
}
