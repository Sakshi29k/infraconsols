package com.kalibyte.infraconsole.project.repository;

import com.kalibyte.infraconsole.project.entity.ProjectContactPerson;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProjectContactPersonRepository extends JpaRepository<ProjectContactPerson, Long> {
}