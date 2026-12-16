package com.devconnect.DevConnect.controller;

import com.devconnect.DevConnect.dto.project.ProjectRequestDTO;
import com.devconnect.DevConnect.dto.project.PatchProjectRequestDTO;
import com.devconnect.DevConnect.dto.project.ProjectResponseDTO;
import com.devconnect.DevConnect.service.ProjectService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/projects")
public class ProjectController {

    private final ProjectService projectService;

    public ProjectController(ProjectService projectService) {
        this.projectService = projectService;
    }

    @GetMapping
    public ResponseEntity<List<ProjectResponseDTO>> getAll() {
        return ResponseEntity.ok(projectService.getAllProjects());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProjectResponseDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(projectService.getProjectById(id));
    }

    @GetMapping("/search")
    public ResponseEntity<List<ProjectResponseDTO>> searchBySkill(@RequestParam String skill) {
        return ResponseEntity.ok(projectService.getProjectsBySkill(skill));
    }

    @GetMapping("/developer/{developerId}")
    public ResponseEntity<List<ProjectResponseDTO>> getByDeveloper(@PathVariable Long developerId) {
        return ResponseEntity.ok(projectService.getProjectsByDeveloper(developerId));
    }

    @PostMapping
    public ResponseEntity<ProjectResponseDTO> create(@Valid @RequestBody ProjectRequestDTO request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(projectService.addProject(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProjectResponseDTO> replace(@PathVariable Long id, @Valid @RequestBody ProjectRequestDTO request) {
        return ResponseEntity.ok(projectService.replaceProject(id, request));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ProjectResponseDTO> update(@PathVariable Long id, @Valid @RequestBody PatchProjectRequestDTO request) {
        return ResponseEntity.ok(projectService.updateProject(id, request));
    }
}
