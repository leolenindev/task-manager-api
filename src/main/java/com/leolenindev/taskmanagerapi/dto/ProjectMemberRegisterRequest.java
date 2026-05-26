package com.leolenindev.taskmanagerapi.dto;

import com.leolenindev.taskmanagerapi.enums.Role;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public class ProjectMemberRegisterRequest {

    @NotNull
    private UUID userId;

    @NotNull
    private Role role;

    public UUID getUserId() {
        return userId;
    }

    public void setUserId(UUID userId) {
        this.userId = userId;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

}