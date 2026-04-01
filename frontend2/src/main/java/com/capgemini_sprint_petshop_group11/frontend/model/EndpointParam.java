package com.capgemini_sprint_petshop_group11.frontend.model;

public class EndpointParam {
    private String name;
    private String type;
    private boolean required;
    private boolean isPathVariable;

    public EndpointParam(String name, String type, boolean required, boolean isPathVariable) {
        this.name = name;
        this.type = type;
        this.required = required;
        this.isPathVariable = isPathVariable;
    }

    public String getName() { return name; }
    public String getType() { return type; }
    public boolean isRequired() { return required; }
    public boolean isPathVariable() { return isPathVariable; }
}
