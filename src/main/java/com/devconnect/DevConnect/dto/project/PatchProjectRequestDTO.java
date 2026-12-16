package com.devconnect.DevConnect.dto.project;

import com.devconnect.DevConnect.model.ProjectStatus;
import jakarta.validation.constraints.*;

/** PATCH body. A field that is omitted or null is left unchanged. */
public class PatchProjectRequestDTO {

    @Pattern(regexp = "(?s).*\\S.*", message = "Must not be blank")
    @Size(max = 255)
    private String title;

    @Pattern(regexp = "(?s).*\\S.*", message = "Must not be blank")
    @Size(max = 255)
    private String description;

    private ProjectStatus status;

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
