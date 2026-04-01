package com.capgemini_sprint_petshop_group11.frontend.controller;

import com.capgemini_sprint_petshop_group11.frontend.service.MemberService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {
    
    private final MemberService memberService;
    
    public HomeController(MemberService memberService) {
        this.memberService = memberService;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("members", memberService.getAllMembers());
        return "index";
    }
}
