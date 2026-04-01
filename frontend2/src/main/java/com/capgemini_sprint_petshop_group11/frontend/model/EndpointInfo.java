package com.capgemini_sprint_petshop_group11.frontend.model;

import java.util.List;

public class EndpointInfo {
    private String id;
    private String name;
    private String method;
    private String urlPattern;
    private List<EndpointParam> params;

    public EndpointInfo(String id, String name, String method, String urlPattern, List<EndpointParam> params) {
        this.id = id;
        this.name = name;
        this.method = method;
        this.urlPattern = urlPattern;
        this.params = params;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getMethod() { return method; }
    public String getUrlPattern() { return urlPattern; }
    public List<EndpointParam> getParams() { return params; }
}
