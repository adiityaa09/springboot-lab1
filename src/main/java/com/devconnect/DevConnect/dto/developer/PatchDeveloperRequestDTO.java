package com.devconnect.DevConnect.dto.developer;

import java.util.List;
import jakarta.validation.constraints.*;

/** PATCH body. A field that is omitted or null is left unchanged. */
public class PatchDeveloperRequestDTO {

    @Pattern(regexp = "(?s).*\\S.*", message = "Must not be blank")
    @Size(min = 2, max = 100)
    private String name;

    @Pattern(regexp = "(?s).*\\S.*", message = "Must not be blank")
    @Email
    private String email;

    @Pattern(regexp = "^\\+?[0-9]{10,15}$", message = "Invalid phone number")
    private String phoneNumber;

    @Pattern(regexp = "(?s).*\\S.*", message = "Must not be blank")
    @Size(max = 255)
    private String bio;

    @Size(max = 255)
    private String city;

    @Min(0)
    @Max(60)
    private Double yearsOfExperience;

    @Size(max = 255)
    private String gitHubUrl;

    @Size(max = 255)
    private String linkedInUrl;

    private List<String> skills;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }

    public String getBio() { return bio; }
    public void setBio(String bio) { this.bio = bio; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public Double getYearsOfExperience() { return yearsOfExperience; }
    public void setYearsOfExperience(Double yearsOfExperience) { this.yearsOfExperience = yearsOfExperience; }

    public String getGitHubUrl() { return gitHubUrl; }
    public void setGitHubUrl(String gitHubUrl) { this.gitHubUrl = gitHubUrl; }

    public String getLinkedInUrl() { return linkedInUrl; }
    public void setLinkedInUrl(String linkedInUrl) { this.linkedInUrl = linkedInUrl; }

    public List<String> getSkills() { return skills; }
    public void setSkills(List<String> skills) { this.skills = skills; }
}
