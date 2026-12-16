package com.devconnect.DevConnect.dto.project;

import com.devconnect.DevConnect.model.ProjectStatus;
import jakarta.validation.constraints.*;

/** Used by POST and PUT: both need the same complete set of fields. */
public class ProjectRequestDTO {

    @NotBlank
    @Size(max = 255)
    private String title;

    @NotBlank
    @Size(max = 255)
    private String description;

    @NotNull
    private ProjectStatus status;

    @NotNull
    private Long ownerId;

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public ProjectStatus getStatus() { return status; }
    public void setStatus(ProjectStatus status) { this.status = status; }

    public Long getOwnerId() { return ownerId; }
    public void setOwnerId(Long ownerId) { this.ownerId = ownerId; }
}
