package com.secretsanta.secretsanta.dto;

// UserDto.java
public class UserDto {
    private Long id;
    private String fullName;
    private String email;
    private String teamId;
    private String teamName;
    private String designationId;
    private String designationName;
    private String role;

    public String getTeamId() {
        return teamId;
    }
    public void setTeamId(String teamId) {
        this.teamId = teamId;
    }
    public String getDesignationId() {
        return designationId;
    }
    public void setDesignationId(String designationId) {
        this.designationId = designationId;
    }
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getFullName() {
        return fullName;
    }
    public void setFullName(String fullName) {
        this.fullName = fullName;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public String getTeamName() {
        return teamName;
    }
    public void setTeamName(String teamName) {
        this.teamName = teamName;
    }
    public String getDesignationName() {
        return designationName;
    }
    public void setDesignationName(String designationName) {
        this.designationName = designationName;
    }
    public String getRole() {
        return role;
    }
    public void setRole(String role) {
        this.role = role;
    } 
}
