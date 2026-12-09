package com.devconnect.DevConnect.dto.request;

import java.util.ArrayList;
import java.util.List;

public class DeveloperPatchRequest {
    private String name;
    private String email;
    private String phoneNumber;
    private String bio;
    private String city;
    private List<String> skills;
    private String linkedInUrl;
    private String githubUrl;
    private Double yearsOfExperience;

    private boolean nameSet;
    private boolean emailSet;
    private boolean phoneNumberSet;
    private boolean bioSet;
    private boolean citySet;
    private boolean skillsSet;
    private boolean linkedInUrlSet;
    private boolean githubUrlSet;
    private boolean yearsOfExperienceSet;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; nameSet = true; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; emailSet = true; }
    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; phoneNumberSet = true; }
    public String getBio() { return bio; }
    public void setBio(String bio) { this.bio = bio; bioSet = true; }
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; citySet = true; }
    public List<String> getSkills() { return skills; }
    public void setSkills(List<String> skills) { this.skills = skills == null ? new ArrayList<>() : new ArrayList<>(skills); skillsSet = true; }
    public String getLinkedInUrl() { return linkedInUrl; }
    public void setLinkedInUrl(String linkedInUrl) { this.linkedInUrl = linkedInUrl; linkedInUrlSet = true; }
    public String getGithubUrl() { return githubUrl; }
    public void setGithubUrl(String githubUrl) { this.githubUrl = githubUrl; githubUrlSet = true; }
    public Double getYearsOfExperience() { return yearsOfExperience; }
    public void setYearsOfExperience(Double yearsOfExperience) { this.yearsOfExperience = yearsOfExperience; yearsOfExperienceSet = true; }

    public boolean hasName() { return nameSet; }
    public boolean hasEmail() { return emailSet; }
    public boolean hasPhoneNumber() { return phoneNumberSet; }
    public boolean hasBio() { return bioSet; }
    public boolean hasCity() { return citySet; }
    public boolean hasSkills() { return skillsSet; }
    public boolean hasLinkedInUrl() { return linkedInUrlSet; }
    public boolean hasGithubUrl() { return githubUrlSet; }
    public boolean hasYearsOfExperience() { return yearsOfExperienceSet; }
}
