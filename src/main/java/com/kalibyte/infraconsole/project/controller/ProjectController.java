package com.kalibyte.infraconsole.project.controller;

import com.kalibyte.infraconsole.project.dto.ProjectRequestDto;
import com.kalibyte.infraconsole.project.dto.ProjectResponseDto;
import com.kalibyte.infraconsole.project.response.ApiResponse;
import com.kalibyte.infraconsole.project.service.ProjectService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/projects")
@CrossOrigin(origins = "*")
public class ProjectController {

    private final ProjectService projectService;

    public ProjectController(ProjectService projectService) {
        this.projectService = projectService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<ProjectResponseDto>> addProject(
            @RequestBody ProjectRequestDto requestDto
    ) {
        try {
            ProjectResponseDto savedProject = projectService.addProject(requestDto);

            return ResponseEntity.ok(
                    ApiResponse.success("Project added successfully", savedProject)
            );

        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(
                    ApiResponse.error(e.getMessage())
            );
        }
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<ProjectResponseDto>>> getAllProjects() {
        List<ProjectResponseDto> projects = projectService.getAllProjects();

        return ResponseEntity.ok(
                ApiResponse.success("Project list fetched successfully", projects)
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ProjectResponseDto>> getProjectById(
            @PathVariable Long id
    ) {
        try {
            ProjectResponseDto project = projectService.getProjectById(id);

            return ResponseEntity.ok(
                    ApiResponse.success("Project fetched successfully", project)
            );

        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(
                    ApiResponse.error(e.getMessage())
            );
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> deleteProject(
            @PathVariable Long id
    ) {
        try {
            projectService.deleteProject(id);

            return ResponseEntity.ok(
                    ApiResponse.success("Project deleted successfully", null)
            );

        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(
                    ApiResponse.error(e.getMessage())
            );
        }
    }
}