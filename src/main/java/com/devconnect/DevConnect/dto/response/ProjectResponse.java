package com.devconnect.DevConnect.dto.response;

import java.time.LocalDateTime;
import java.util.List;

public record ProjectResponse(
        Long projectId,
        String projectTitle,
        String projectDescription,
        List<String> skills,
        Long projectOwnerId,
        LocalDateTime projectCreatedAt,
        LocalDateTime projectUpdatedAt,
        String gitHubUrl,
        List<Long> memberIds
) {}
