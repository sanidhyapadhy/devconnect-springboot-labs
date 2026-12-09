package com.devconnect.DevConnect.service.impl;

import com.devconnect.DevConnect.dto.request.DeveloperCreateRequest;
import com.devconnect.DevConnect.dto.request.DeveloperPatchRequest;
import com.devconnect.DevConnect.dto.request.DeveloperUpdateRequest;
import com.devconnect.DevConnect.dto.response.DeveloperResponse;
import com.devconnect.DevConnect.model.Developer;
import com.devconnect.DevConnect.repository.DeveloperRepository;
import com.devconnect.DevConnect.service.DeveloperService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DeveloperServiceImpl implements DeveloperService {

    private final DeveloperRepository developerRepository;

    public DeveloperServiceImpl(DeveloperRepository developerRepository) {
        this.developerRepository = developerRepository;
    }

    @Override
    public List<DeveloperResponse> getAllDevelopers() {
        return developerRepository.findAll().stream().map(this::toResponse).toList();
    }

    @Override
    public DeveloperResponse getDeveloperById(Long id) {
        return developerRepository.findById(id).map(this::toResponse).orElse(null);
    }

    @Override
    public List<DeveloperResponse> getDeveloperBySkill(String skill) {
        return developerRepository.getDeveloperBySkill(skill).stream().map(this::toResponse).toList();
    }

    @Override
    public DeveloperResponse createDeveloper(DeveloperCreateRequest request) {
        if (request == null || hasDuplicate(request.getEmail(), request.getPhoneNumber(), null)) {
            return null;
        }

        Developer developer = new Developer();
        applyCreateFields(developer, request);
        return toResponse(developerRepository.save(developer));
    }

    @Override
    public DeveloperResponse replaceDeveloper(Long id, DeveloperUpdateRequest request) {
        Optional<Developer> existing = developerRepository.findById(id);
        if (existing.isEmpty() || request == null ||
                hasDuplicate(request.getEmail(), request.getPhoneNumber(), id)) {
            return null;
        }

        Developer developer = existing.get();
        developer.setName(request.getName());
        developer.setEmail(request.getEmail());
        developer.setPhoneNumber(request.getPhoneNumber());
        developer.setBio(request.getBio());
        developer.setCity(request.getCity());
        developer.setSkills(request.getSkills());
        developer.setLinkedInURL(request.getLinkedInUrl());
        developer.setGithubInURL(request.getGithubUrl());
        developer.setYearsOfExperience(request.getYearsOfExperience());
        return toResponse(developerRepository.save(developer));
    }

    @Override
    public DeveloperResponse updateDeveloper(Long id, DeveloperPatchRequest request) {
        Optional<Developer> existing = developerRepository.findById(id);
        if (existing.isEmpty() || request == null) {
            return null;
        }

        Developer developer = existing.get();
        if (request.hasName() && request.getName() != null) developer.setName(request.getName());
        if (request.hasEmail() && request.getEmail() != null &&
                !hasDuplicateEmail(request.getEmail(), id)) developer.setEmail(request.getEmail());
        else if (request.hasEmail() && request.getEmail() != null) return null;
        if (request.hasPhoneNumber() && request.getPhoneNumber() != null &&
                !hasDuplicatePhone(request.getPhoneNumber(), id)) developer.setPhoneNumber(request.getPhoneNumber());
        else if (request.hasPhoneNumber() && request.getPhoneNumber() != null) return null;
        if (request.hasBio() && request.getBio() != null) developer.setBio(request.getBio());
        if (request.hasCity()) developer.setCity(request.getCity());
        if (request.hasSkills()) developer.setSkills(request.getSkills());
        if (request.hasLinkedInUrl()) developer.setLinkedInURL(request.getLinkedInUrl());
        if (request.hasGithubUrl()) developer.setGithubInURL(request.getGithubUrl());
        if (request.hasYearsOfExperience()) developer.setYearsOfExperience(request.getYearsOfExperience());
        return toResponse(developerRepository.save(developer));
    }

    private void applyCreateFields(Developer developer, DeveloperCreateRequest request) {
        developer.setName(request.getName());
        developer.setEmail(request.getEmail());
        developer.setPhoneNumber(request.getPhoneNumber());
        developer.setBio(request.getBio());
        developer.setCity(request.getCity());
        developer.setSkills(request.getSkills());
        developer.setLinkedInURL(request.getLinkedInUrl());
        developer.setGithubInURL(request.getGithubUrl());
        developer.setYearsOfExperience(request.getYearsOfExperience());
    }

    private boolean hasDuplicate(String email, String phoneNumber, Long excludedId) {
        return hasDuplicateEmail(email, excludedId) || hasDuplicatePhone(phoneNumber, excludedId);
    }

    private boolean hasDuplicateEmail(String email, Long excludedId) {
        Optional<Developer> duplicate = developerRepository.findByEmail(email);
        return duplicate.isPresent() && (excludedId == null || !excludedId.equals(duplicate.get().getId()));
    }

    private boolean hasDuplicatePhone(String phoneNumber, Long excludedId) {
        Optional<Developer> duplicate = developerRepository.findByPhoneNumber(phoneNumber);
        return duplicate.isPresent() && (excludedId == null || !excludedId.equals(duplicate.get().getId()));
    }

    private DeveloperResponse toResponse(Developer developer) {
        return new DeveloperResponse(
                developer.getId(),
                developer.getName(),
                developer.getEmail(),
                developer.getPhoneNumber(),
                developer.getBio(),
                developer.getCity(),
                List.copyOf(developer.getSkills()),
                developer.getLinkedInURL(),
                developer.getGithubInURL(),
                developer.getYearsOfExperience(),
                developer.getCreatedAt(),
                developer.getUpdatedAt()
        );
    }
}
