package com.capgemini_sprint_petshop_group11.frontend.model;

import java.util.List;

public class Member {
    private String id;
    private String name;
    private String email;
    private String supersetId;
    private String imageUrl;
    private String subtitle;
    private List<EntityGroup> assignedEntities;

    public Member(String id, String name, String email, String supersetId, String imageUrl, String subtitle, List<EntityGroup> assignedEntities) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.supersetId = supersetId;
        this.imageUrl = imageUrl;
        this.subtitle = subtitle;
        this.assignedEntities = assignedEntities;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getSupersetId() { return supersetId; }
    public String getImageUrl() { return imageUrl; }
    public String getSubtitle() { return subtitle; }
    public List<EntityGroup> getAssignedEntities() { return assignedEntities; }
}
