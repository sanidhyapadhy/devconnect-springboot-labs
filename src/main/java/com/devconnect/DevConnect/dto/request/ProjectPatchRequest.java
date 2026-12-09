package com.devconnect.DevConnect.dto.request;

import java.util.ArrayList;
import java.util.List;

public class ProjectPatchRequest {
    private String projectTitle;
    private String projectDescription;
    private List<String> skills;
    private Long projectOwnerId;
    private String gitHubUrl;
    private List<Long> memberIds;

    private boolean projectTitleSet;
    private boolean projectDescriptionSet;
    private boolean skillsSet;
    private boolean projectOwnerIdSet;
    private boolean gitHubUrlSet;
    private boolean memberIdsSet;

    public String getProjectTitle() { return projectTitle; }
    public void setProjectTitle(String projectTitle) { this.projectTitle = projectTitle; projectTitleSet = true; }
    public String getProjectDescription() { return projectDescription; }
    public void setProjectDescription(String projectDescription) { this.projectDescription = projectDescription; projectDescriptionSet = true; }
    public List<String> getSkills() { return skills; }
    public void setSkills(List<String> skills) { this.skills = skills == null ? new ArrayList<>() : new ArrayList<>(skills); skillsSet = true; }
    public Long getProjectOwnerId() { return projectOwnerId; }
    public void setProjectOwnerId(Long projectOwnerId) { this.projectOwnerId = projectOwnerId; projectOwnerIdSet = true; }
    public String getGitHubUrl() { return gitHubUrl; }
    public void setGitHubUrl(String gitHubUrl) { this.gitHubUrl = gitHubUrl; gitHubUrlSet = true; }
    public List<Long> getMemberIds() { return memberIds; }
    public void setMemberIds(List<Long> memberIds) { this.memberIds = memberIds == null ? new ArrayList<>() : new ArrayList<>(memberIds); memberIdsSet = true; }

    public boolean hasProjectTitle() { return projectTitleSet; }
    public boolean hasProjectDescription() { return projectDescriptionSet; }
    public boolean hasSkills() { return skillsSet; }
    public boolean hasProjectOwnerId() { return projectOwnerIdSet; }
    public boolean hasGitHubUrl() { return gitHubUrlSet; }
    public boolean hasMemberIds() { return memberIdsSet; }
}
