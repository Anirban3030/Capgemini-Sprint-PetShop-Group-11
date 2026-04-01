package com.capgemini_sprint_petshop_group11.frontend.controller;

import com.capgemini_sprint_petshop_group11.frontend.model.EntityGroup;
import com.capgemini_sprint_petshop_group11.frontend.model.Member;
import com.capgemini_sprint_petshop_group11.frontend.service.MemberService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class EntityController {

    private final MemberService memberService;

    public EntityController(MemberService memberService) {
        this.memberService = memberService;
    }

    @GetMapping("/member/{id}/entity/{entityName}")
    public String entityDetails(@PathVariable String id, @PathVariable String entityName, Model model) {
        Member member = memberService.getMemberById(id);
        if (member == null) return "redirect:/";
        
        EntityGroup entityGroup = member.getAssignedEntities().stream()
            .filter(e -> e.getId().equals(entityName))
            .findFirst()
            .orElse(null);
            
        if (entityGroup == null) return "redirect:/member/" + id;

        model.addAttribute("member", member);
        model.addAttribute("entity", entityGroup);
        return "entity";
    }
}
