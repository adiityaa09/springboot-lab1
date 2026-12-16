package com.devconnect.DevConnect.service.Impl;

import com.devconnect.DevConnect.dto.project.PatchProjectRequestDTO;
import com.devconnect.DevConnect.dto.project.ProjectRequestDTO;
import com.devconnect.DevConnect.dto.project.ProjectResponseDTO;
import com.devconnect.DevConnect.model.Developer;
import com.devconnect.DevConnect.model.Project;
import com.devconnect.DevConnect.repository.DeveloperRepository;
import com.devconnect.DevConnect.repository.ProjectRepository;
import com.devconnect.DevConnect.service.ProjectService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@Service
@Transactional
public class ProjectServiceImpl implements ProjectService {

    private final ProjectRepository projectRepository;
    private final DeveloperRepository developerRepository;

    public ProjectServiceImpl(ProjectRepository projectRepository, DeveloperRepository developerRepository) {
        this.projectRepository = projectRepository;
        this.developerRepository = developerRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProjectResponseDTO> getAllProjects() {
        return projectRepository.findAll().stream().map(ProjectResponseDTO::from).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public ProjectResponseDTO getProjectById(Long projectId) {
        return ProjectResponseDTO.from(find(projectId));
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProjectResponseDTO> getProjectsBySkill(String skill) {
        return projectRepository.findBySkill(skill).stream().map(ProjectResponseDTO::from).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProjectResponseDTO> getProjectsByDeveloper(Long developerId) {
        findDeveloper(developerId);
        return projectRepository.findByDeveloperId(developerId).stream().map(ProjectResponseDTO::from).toList();
    }

    @Override
    public ProjectResponseDTO addProject(ProjectRequestDTO request) {
        Developer owner = findDeveloper(request.getOwnerId());
        if (projectRepository.existsByOwnerDeveloperIdAndTitleIgnoreCase(request.getOwnerId(), request.getTitle())) {
            throw duplicate();
        }
        Project project = new Project();
        copy(request, project, owner);
        return ProjectResponseDTO.from(projectRepository.saveAndFlush(project));
    }

    @Override
    public ProjectResponseDTO replaceProject(Long projectId, ProjectRequestDTO request) {
        Project project = find(projectId);
        Developer owner = findDeveloper(request.getOwnerId());
        checkDuplicate(request.getOwnerId(), request.getTitle(), projectId);
        copy(request, project, owner);
        return ProjectResponseDTO.from(projectRepository.saveAndFlush(project));
    }

    @Override
    public ProjectResponseDTO updateProject(Long projectId, PatchProjectRequestDTO request) {
        Project project = find(projectId);
        Developer owner = request.getOwnerId() != null ? findDeveloper(request.getOwnerId()) : project.getOwner();
        String title = request.getTitle() != null ? request.getTitle() : project.getTitle();
        checkDuplicate(owner.getDeveloperId(), title, projectId);

        project.setOwner(owner);
        project.setTitle(title);
        if (request.getDescription() != null) project.setDescription(request.getDescription());
        if (request.getStatus() != null) project.setStatus(request.getStatus());

        return ProjectResponseDTO.from(projectRepository.saveAndFlush(project));
    }

    private void copy(ProjectRequestDTO request, Project project, Developer owner) {
        project.setTitle(request.getTitle());
        project.setDescription(request.getDescription());
        project.setStatus(request.getStatus());
        project.setOwner(owner);
    }

    private Project find(Long projectId) {
        return projectRepository.findById(projectId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Project not found"));
    }

    private Developer findDeveloper(Long developerId) {
        return developerRepository.findById(developerId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Developer not found"));
    }

    private void checkDuplicate(Long ownerId, String title, Long projectId) {
        if (projectRepository.existsByOwnerDeveloperIdAndTitleIgnoreCaseAndProjectIdNot(ownerId, title, projectId)) {
            throw duplicate();
        }
    }

    private ResponseStatusException duplicate() {
        return new ResponseStatusException(HttpStatus.CONFLICT, "This owner already has a project with this title");
    }
}
