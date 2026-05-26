package com.leolenindev.taskmanagerapi.repository;

import com.leolenindev.taskmanagerapi.model.Project;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ProjectRepository extends JpaRepository<Project, UUID> {
}