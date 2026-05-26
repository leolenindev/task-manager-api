package com.leolenindev.taskmanagerapi.dto;

import com.leolenindev.taskmanagerapi.enums.Role;

public class ProjectMemberResponse {

    private UserResponse user;
    private Role role;

    public UserResponse getUser() {
        return user;
    }

    public void setUser(UserResponse user) {
        this.user = user;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

}