package com.devconnect.DevConnect.service;

import com.devconnect.DevConnect.dto.request.DeveloperCreateRequest;
import com.devconnect.DevConnect.dto.request.DeveloperPatchRequest;
import com.devconnect.DevConnect.dto.request.DeveloperUpdateRequest;
import com.devconnect.DevConnect.dto.response.DeveloperResponse;

import java.util.List;

public interface DeveloperService {

    /*
    Retrieves all the developer profiles
     */
    List<DeveloperResponse> getAllDevelopers();

    /*
    Retrieves a developer profile by ID
     */
    DeveloperResponse getDeveloperById(Long id);

    /*
    Search developers by skill(Case-Sensitive)
     */
    List<DeveloperResponse> getDeveloperBySkill(String skill);

    /*
    Create a new Developer Profile
     */
    DeveloperResponse createDeveloper(DeveloperCreateRequest request);

    /*
    Update the complete Developer Profile
     */
    DeveloperResponse replaceDeveloper(Long id, DeveloperUpdateRequest request);

    /*
    Partially update a developer profile
     */
    DeveloperResponse updateDeveloper(Long id, DeveloperPatchRequest request);



}
