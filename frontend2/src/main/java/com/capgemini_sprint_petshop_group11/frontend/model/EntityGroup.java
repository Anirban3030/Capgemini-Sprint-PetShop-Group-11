package com.capgemini_sprint_petshop_group11.frontend.model;

import java.util.List;

public class EntityGroup {
    private String id;
    private String name;
    private List<EndpointInfo> endpoints;

    public EntityGroup(String id, String name, List<EndpointInfo> endpoints) {
        this.id = id;
        this.name = name;
        this.endpoints = endpoints;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public List<EndpointInfo> getEndpoints() { return endpoints; }
}
