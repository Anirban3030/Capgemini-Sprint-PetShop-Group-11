package com.capgemini_sprint_petshop_group11.frontend.controller;

import com.capgemini_sprint_petshop_group11.frontend.model.EndpointInfo;
import com.capgemini_sprint_petshop_group11.frontend.model.EntityGroup;
import com.capgemini_sprint_petshop_group11.frontend.model.Member;
import com.capgemini_sprint_petshop_group11.frontend.service.APIservice;
import com.capgemini_sprint_petshop_group11.frontend.service.MemberService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Map;

@Controller
public class EndpointController {

    private final MemberService memberService;
    private final APIservice apiService;

    public EndpointController(MemberService memberService, APIservice apiService) {
        this.memberService = memberService;
        this.apiService = apiService;
    }

    @GetMapping("/member/{id}/entity/{entityName}/endpoint/{endpointId}")
    public String viewEndpoint(@PathVariable String id, @PathVariable String entityName, @PathVariable String endpointId, Model model) {
        Member member = memberService.getMemberById(id);
        if (member == null) return "redirect:/";

        EntityGroup entityGroup = member.getAssignedEntities().stream()
            .filter(e -> e.getId().equals(entityName)).findFirst().orElse(null);
        if (entityGroup == null) return "redirect:/member/" + id;

        EndpointInfo endpointInfo = entityGroup.getEndpoints().stream()
            .filter(e -> e.getId().equals(endpointId)).findFirst().orElse(null);
        if (endpointInfo == null) return "redirect:/member/" + id + "/entity/" + entityName;

        model.addAttribute("member", member);
        model.addAttribute("entity", entityGroup);
        model.addAttribute("endpoint", endpointInfo);
        return "endpoint";
    }

    @PostMapping("/member/{id}/entity/{entityName}/endpoint/{endpointId}")
    public String executeEndpoint(@PathVariable String id, @PathVariable String entityName, @PathVariable String endpointId,
                                  @RequestParam Map<String, String> params, Model model) {
        Member member = memberService.getMemberById(id);
        if (member == null) return "redirect:/";

        EntityGroup entityGroup = member.getAssignedEntities().stream()
            .filter(e -> e.getId().equals(entityName)).findFirst().orElse(null);
        if (entityGroup == null) return "redirect:/member/" + id;

        EndpointInfo endpointInfo = entityGroup.getEndpoints().stream()
            .filter(e -> e.getId().equals(endpointId)).findFirst().orElse(null);
        if (endpointInfo == null) return "redirect:/member/" + id + "/entity/" + entityName;

        String responsePayload = apiService.executeEndpoint(endpointInfo, params);

        model.addAttribute("member", member);
        model.addAttribute("entity", entityGroup);
        model.addAttribute("endpoint", endpointInfo);
        model.addAttribute("responsePayload", responsePayload);
        
        return "endpoint";
    }
}
