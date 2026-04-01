package com.capgemini_sprint_petshop_group11.frontend.service;

import com.capgemini_sprint_petshop_group11.frontend.model.Member;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class MemberService {
    
    private final EntityService entityService;
    private final List<Member> members;

    public MemberService(EntityService entityService) {
        this.entityService = entityService;
        this.members = new ArrayList<>();
        initMembers();
    }

    private void initMembers() {
        members.add(new Member("member1", "Roshmita Choudhury", "roshmita@gmail.com", "7054779", "/images/member_1.png", "Pets & Categories", 
            Arrays.asList(entityService.getEntityGroup("pets"), entityService.getEntityGroup("categories"))));

        members.add(new Member("member2", "Anirban Rout", "anirbanrout@gmail.com", "6379846", "/images/member_2.png", "Addresses & Employees", 
            Arrays.asList(entityService.getEntityGroup("addresses"), entityService.getEntityGroup("employees"))));

        members.add(new Member("member3", "Sneha Ghosh", "sneha@gmail.com", "5664478", "/images/member_3.png", "Customers & Transactions", 
            Arrays.asList(entityService.getEntityGroup("customers"), entityService.getEntityGroup("transactions"))));

        members.add(new Member("member4", "Anirban Mondal", "anirban@gmail.com", "6387900", "/images/member_4.png", "Vaccinations & Pet Food", 
            Arrays.asList(entityService.getEntityGroup("vaccinations"), entityService.getEntityGroup("petfoods"))));

        members.add(new Member("member5", "Alex Wheeler", "alexwheeler@gmail.com", "7050266", "/images/member_5.png", "Grooming Services & Suppliers", 
            Arrays.asList(entityService.getEntityGroup("groomingservices"), entityService.getEntityGroup("suppliers"))));
    }

    public List<Member> getAllMembers() {
        return members;
    }

    public Member getMemberById(String id) {
        return members.stream().filter(m -> m.getId().equals(id)).findFirst().orElse(null);
    }
}
