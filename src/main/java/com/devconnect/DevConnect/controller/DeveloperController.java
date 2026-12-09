package com.devconnect.DevConnect.controller;

import com.devconnect.DevConnect.dto.request.DeveloperCreateRequest;
import com.devconnect.DevConnect.dto.request.DeveloperPatchRequest;
import com.devconnect.DevConnect.dto.request.DeveloperUpdateRequest;
import com.devconnect.DevConnect.dto.response.DeveloperResponse;
import com.devconnect.DevConnect.service.DeveloperService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/developers")
public class DeveloperController {

    private final DeveloperService developerService;

    DeveloperController(DeveloperService developerService) {
        this.developerService = developerService;
    }


    @GetMapping
    public ResponseEntity<List<DeveloperResponse>> getAllDevelopers() {
        return ResponseEntity.ok(developerService.getAllDevelopers());
    }

    // Path Variable
    @GetMapping("/{id}")
    public ResponseEntity<DeveloperResponse> getDeveloperByID(@PathVariable Long id) {
        DeveloperResponse developer = developerService.getDeveloperById(id);
        if (developer == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(developer);
    }

    @GetMapping("/search")
    public ResponseEntity<List<DeveloperResponse>> getDevelopersBySkill(
            @RequestParam String skill,
            @RequestParam(required = false) String name,
            @RequestParam(defaultValue = "0") int count
    ) {
        List<DeveloperResponse> developers = developerService.getDeveloperBySkill(skill);
        return developers.isEmpty()
                ? ResponseEntity.notFound().build()
                : ResponseEntity.ok(developers);
    }

    @PostMapping

    public ResponseEntity<DeveloperResponse> createDeveloper(@RequestBody DeveloperCreateRequest request) {
        DeveloperResponse newDeveloper = developerService.createDeveloper(request);
        if(newDeveloper == null) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }
        return ResponseEntity.status(HttpStatus.CREATED).
                body(newDeveloper);
    }

    @PutMapping("/{id}")
    public ResponseEntity<DeveloperResponse> replaceDeveloper(@PathVariable Long id,
                                                               @RequestBody DeveloperUpdateRequest request) {
        if (developerService.getDeveloperById(id) == null) {
            return ResponseEntity.notFound().build();
        }
        DeveloperResponse updated = developerService.replaceDeveloper(id, request);
        return updated == null ? ResponseEntity.status(HttpStatus.CONFLICT).build() :
                ResponseEntity.ok(updated);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<DeveloperResponse> updateDeveloper(@PathVariable Long id,
                                                              @RequestBody DeveloperPatchRequest request) {
        if (developerService.getDeveloperById(id) == null) {
            return ResponseEntity.notFound().build();
        }
        DeveloperResponse updated = developerService.updateDeveloper(id, request);
        return updated == null ? ResponseEntity.status(HttpStatus.CONFLICT).build() :
                ResponseEntity.ok(updated);
    }

}
