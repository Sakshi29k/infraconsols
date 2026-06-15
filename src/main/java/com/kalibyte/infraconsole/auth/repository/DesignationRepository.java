package com.kalibyte.infraconsole.auth.repository;

import com.kalibyte.infraconsole.auth.entity.Designation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DesignationRepository extends JpaRepository<Designation, Long> {
}
