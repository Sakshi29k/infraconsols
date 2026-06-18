package com.kalibyte.infraconsole.project.service;

import com.kalibyte.infraconsole.project.dto.ProjectRequestDto;
import com.kalibyte.infraconsole.project.dto.ProjectResponseDto;

import java.util.List;

public interface ProjectService {

    ProjectResponseDto addProject(ProjectRequestDto requestDto);

    List<ProjectResponseDto> getAllProjects();

    ProjectResponseDto getProjectById(Long id);

    void deleteProject(Long id);
}