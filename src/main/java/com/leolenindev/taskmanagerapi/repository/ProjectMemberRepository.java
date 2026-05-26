package com.leolenindev.taskmanagerapi.repository;

import com.leolenindev.taskmanagerapi.model.ProjectMember;
import com.leolenindev.taskmanagerapi.model.ProjectMemberId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProjectMemberRepository extends JpaRepository<ProjectMember, ProjectMemberId> {
}