package com.devconnect.DevConnect.service.Impl;

import com.devconnect.DevConnect.dto.developer.CreateDeveloperRequestDTO;
import com.devconnect.DevConnect.dto.developer.DeveloperResponseDTO;
import com.devconnect.DevConnect.dto.developer.PatchDeveloperRequestDTO;
import com.devconnect.DevConnect.model.Developer;
import com.devconnect.DevConnect.model.Skill;
import com.devconnect.DevConnect.repository.DeveloperRepository;
import com.devconnect.DevConnect.repository.SkillRepository;
import com.devconnect.DevConnect.service.DeveloperService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
@Transactional
public class DeveloperServiceImpl implements DeveloperService {

    private final DeveloperRepository developerRepository;
    private final SkillRepository skillRepository;

    public DeveloperServiceImpl(DeveloperRepository developerRepository, SkillRepository skillRepository) {
        this.developerRepository = developerRepository;
        this.skillRepository = skillRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<DeveloperResponseDTO> getAllDevelopers() {
        return developerRepository.findAll().stream().map(DeveloperResponseDTO::from).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public DeveloperResponseDTO getDeveloperByID(Long developerId) {
        return DeveloperResponseDTO.from(find(developerId));
    }

    @Override
    @Transactional(readOnly = true)
    public List<DeveloperResponseDTO> getDevelopersBySkill(String skill) {
        return developerRepository.findDevelopersBySkill(skill).stream().map(DeveloperResponseDTO::from).toList();
    }

    @Override
    public DeveloperResponseDTO addDeveloper(CreateDeveloperRequestDTO request) {
        checkDuplicates(null, request.getEmail(), request.getPhoneNumber(),
                clean(request.getGitHubUrl()), clean(request.getLinkedInUrl()));
        Developer developer = new Developer();
        copy(request, developer);
        return DeveloperResponseDTO.from(developerRepository.saveAndFlush(developer));
    }

    @Override
    public DeveloperResponseDTO replaceDeveloper(Long developerId, CreateDeveloperRequestDTO request) {
        Developer developer = find(developerId);
        checkDuplicates(developerId, request.getEmail(), request.getPhoneNumber(),
                clean(request.getGitHubUrl()), clean(request.getLinkedInUrl()));
        copy(request, developer);
        return DeveloperResponseDTO.from(developerRepository.saveAndFlush(developer));
    }

    @Override
    public DeveloperResponseDTO updateDeveloper(Long developerId, PatchDeveloperRequestDTO request) {
        Developer developer = find(developerId);
        checkDuplicates(developerId, request.getEmail(), request.getPhoneNumber(),
                clean(request.getGitHubUrl()), clean(request.getLinkedInUrl()));

        if (request.getName() != null) developer.setName(request.getName());
        if (request.getEmail() != null) developer.setEmail(request.getEmail());
        if (request.getPhoneNumber() != null) developer.setPhoneNumber(request.getPhoneNumber());
        if (request.getBio() != null) developer.setBio(request.getBio());
        if (request.getCity() != null) developer.setCity(request.getCity());
        if (request.getYearsOfExperience() != null) developer.setYearsOfExperience(request.getYearsOfExperience());
        if (request.getGitHubUrl() != null) developer.setGithubInURL(clean(request.getGitHubUrl()));
        if (request.getLinkedInUrl() != null) developer.setLinkedInURL(clean(request.getLinkedInUrl()));
        if (request.getSkills() != null) developer.setSkills(resolveSkills(request.getSkills()));

        return DeveloperResponseDTO.from(developerRepository.saveAndFlush(developer));
    }

    private void copy(CreateDeveloperRequestDTO request, Developer developer) {
        developer.setName(request.getName());
        developer.setEmail(request.getEmail());
        developer.setPhoneNumber(request.getPhoneNumber());
        developer.setBio(request.getBio());
        developer.setCity(request.getCity());
        developer.setYearsOfExperience(request.getYearsOfExperience());
        developer.setGithubInURL(clean(request.getGitHubUrl()));
        developer.setLinkedInURL(clean(request.getLinkedInUrl()));
        developer.setSkills(resolveSkills(request.getSkills()));
    }

    private Developer find(Long developerId) {
        return developerRepository.findById(developerId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Developer not found"));
    }

    // Empty optional URLs are stored as null so they do not clash on the unique columns
    private String clean(String value) {
        return value == null || value.isBlank() ? null : value.trim();
    }

    private List<Skill> resolveSkills(List<String> names) {
        if (names == null) return new ArrayList<>();
        Map<String, String> unique = new LinkedHashMap<>();
        for (String name : names) {
            if (name != null && !name.isBlank()) unique.putIfAbsent(name.trim().toLowerCase(), name.trim());
        }
        List<Skill> skills = new ArrayList<>();
        for (String name : unique.values()) {
            skills.add(skillRepository.findByNameIgnoreCase(name)
                    .orElseGet(() -> skillRepository.save(new Skill(name, "General"))));
        }
        return skills;
    }

    private void checkDuplicates(Long selfId, String email, String phone, String github, String linkedin) {
        if (email != null) reject(developerRepository.findByEmail(email), selfId, "Email");
        if (phone != null) reject(developerRepository.findByPhoneNumber(phone), selfId, "Phone number");
        if (github != null) reject(developerRepository.findByGithubInURL(github), selfId, "GitHub URL");
        if (linkedin != null) reject(developerRepository.findByLinkedInURL(linkedin), selfId, "LinkedIn URL");
    }

    private void reject(Optional<Developer> found, Long selfId, String field) {
        if (found.isPresent() && !found.get().getDeveloperId().equals(selfId)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, field + " already exists");
        }
    }
}
