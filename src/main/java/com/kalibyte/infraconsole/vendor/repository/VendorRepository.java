package com.kalibyte.infraconsole.vendor.repository;

import com.kalibyte.infraconsole.vendor.entity.Vendor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VendorRepository extends JpaRepository<Vendor, Long> {
}