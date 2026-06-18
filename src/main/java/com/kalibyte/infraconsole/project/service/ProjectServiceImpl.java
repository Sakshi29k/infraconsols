package com.kalibyte.infraconsole.project.service;

import com.kalibyte.infraconsole.project.dto.ProjectRequestDto;
import com.kalibyte.infraconsole.project.dto.ProjectResponseDto;
import com.kalibyte.infraconsole.project.entity.Project;
import com.kalibyte.infraconsole.project.entity.ProjectContactPerson;
import com.kalibyte.infraconsole.project.repository.ProjectRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProjectServiceImpl implements ProjectService {

    private final ProjectRepository projectRepository;

    public ProjectServiceImpl(ProjectRepository projectRepository) {
        this.projectRepository = projectRepository;
    }

    @Override
    public ProjectResponseDto addProject(ProjectRequestDto dto) {

        if (projectRepository.existsByProjectName(dto.getProjectName())) {
            throw new RuntimeException("Project name already exists");
        }

        Project project = new Project();

        project.setProjectName(dto.getProjectName());
        project.setAliasName(dto.getAliasName());
        project.setDepartment(dto.getDepartment());
        project.setLocation(dto.getLocation());
        project.setDivision(dto.getDivision());
        project.setZone(dto.getZone());

        project.setEstimatedAmount(dto.getEstimatedAmount());
        project.setEmd(dto.getEmd());
        project.setProjectFees(dto.getProjectFees());

        project.setPostedDate(dto.getPostedDate());
        project.setEndDate(dto.getEndDate());

        project.setDescription(dto.getDescription());

        List<ProjectContactPerson> contactPersonList = new ArrayList<>();

        if (dto.getContactPersons() != null) {
            for (ProjectRequestDto.ContactPersonDto contactDto : dto.getContactPersons()) {

                ProjectContactPerson contactPerson = new ProjectContactPerson();

                contactPerson.setName(contactDto.getName());
                contactPerson.setEmail(contactDto.getEmail());
                contactPerson.setPhone1(contactDto.getPhone1());
                contactPerson.setProject(project);

                contactPersonList.add(contactPerson);
            }
        }

        project.setContactPersons(contactPersonList);

        Project savedProject = projectRepository.save(project);

        return convertToResponse(savedProject);
    }

    @Override
    public List<ProjectResponseDto> getAllProjects() {
        return projectRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public ProjectResponseDto getProjectById(Long id) {
        Project project = projectRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Project not found"));

        return convertToResponse(project);
    }

    @Override
    public void deleteProject(Long id) {
        Project project = projectRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Project not found"));

        projectRepository.delete(project);
    }

    private ProjectResponseDto convertToResponse(Project project) {

        List<ProjectResponseDto.ContactPersonResponseDto> contactPersons =
                project.getContactPersons()
                        .stream()
                        .map(contact -> new ProjectResponseDto.ContactPersonResponseDto(
                                contact.getId(),
                                contact.getName(),
                                contact.getEmail(),
                                contact.getPhone1()
                        ))
                        .collect(Collectors.toList());

        return new ProjectResponseDto(
                project.getId(),
                project.getProjectName(),
                project.getAliasName(),
                project.getDepartment(),
                project.getLocation(),
                project.getDivision(),
                project.getZone(),
                project.getEstimatedAmount(),
                project.getEmd(),
                project.getProjectFees(),
                project.getPostedDate(),
                project.getEndDate(),
                project.getDescription(),
                project.getCreatedAt(),
                contactPersons
        );
    }
}