package com.capgemini_sprint_petshop_group11.frontend.controller;

import com.capgemini_sprint_petshop_group11.frontend.model.Member;
import com.capgemini_sprint_petshop_group11.frontend.service.MemberService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class MemberController {

    private final MemberService memberService;

    public MemberController(MemberService memberService) {
        this.memberService = memberService;
    }

    @GetMapping("/member/{id}")
    public String memberDetails(@PathVariable String id, Model model) {
        Member member = memberService.getMemberById(id);
        if (member == null) return "redirect:/";
        model.addAttribute("member", member);
        return "member";
    }
}
