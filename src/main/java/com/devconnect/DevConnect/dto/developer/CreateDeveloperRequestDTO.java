package com.devconnect.DevConnect.dto.developer;

import jakarta.validation.constraints.*;

public class CreateDeveloperRequestDTO {

    @NotBlank(message = "Name is required and must not be blank")
    @Size(min = 2, max = 100, message = "Name must be between 2 and 100 characters")
    private String name;

    @NotBlank(message = "Email is required and must not be blank")
    @Email(message = "Email must be a valid email address")
    private String email;

    @NotBlank(message = "Phone Number is required and must not be blank")
    @Pattern(regexp = "^\\+?[0-9]{10,15}$", message = "Invalid phone number")
    private String phoneNumber;

    @Size(max = 255, message = "Bio must not exceed 255 characters")
    @NotBlank
    private String bio;

    @NotNull(message = "Years of experience is required")
    @Min(value = 0, message = "Years of experience cannot be negative")
    @Max(value = 60, message = "Years of experience cannot exceed 60")
    private Double yearsOfExperience;

    @Size(max = 255, message = "GitHub URL must not exceed 255 characters")
    private String gitHubUrl;

    @Size(max = 255, message = "LinkedIn URL must not exceed 255 characters")
    private String linkedInUrl;

    // -------------------------------------------------------------------------
    // Constructors
    // -------------------------------------------------------------------------

    public CreateDeveloperRequestDTO() {
        // Default constructor required by Jackson for JSON deserialization
    }

    public CreateDeveloperRequestDTO(
            String name,
            String email,
            String phoneNumber,
            String bio,
            Double yearsOfExperience,
            String gitHubUrl,
            String linkedInUrl) {
        this.name = name;
        this.email = email;
        this.bio = bio;
        this.yearsOfExperience = yearsOfExperience;
        this.phoneNumber = phoneNumber;
        this.gitHubUrl = gitHubUrl;
        this.linkedInUrl = linkedInUrl;
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getBio() {
        return bio;
    }

    public void setBio(String bio) {
        this.bio = bio;
    }

    public Double getYearsOfExperience() {
        return yearsOfExperience;
    }

    public void setYearsOfExperience(Double yearsOfExperience) {
        this.yearsOfExperience = yearsOfExperience;
    }

    public String getGitHubUrl() {
        return gitHubUrl;
    }

    public void setGitHubUrl(String gitHubUrl) {
        this.gitHubUrl = gitHubUrl;
    }

    public String getLinkedInUrl() {
        return linkedInUrl;
    }

    public void setLinkedInUrl(String linkedInUrl) {
        this.linkedInUrl = linkedInUrl;
    }

    @Size(max = 255)
    private String city;

    private java.util.List<String> skills;

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
    public java.util.List<String> getSkills() { return skills; }
    public void setSkills(java.util.List<String> skills) { this.skills = skills; }
}
