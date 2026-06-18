package com.kalibyte.infraconsole.vendor.service;

import com.kalibyte.infraconsole.vendor.entity.Vendor;
import com.kalibyte.infraconsole.vendor.repository.VendorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VendorService {

    private final VendorRepository repository;

    public VendorService(VendorRepository repository) {
        this.repository = repository;
    }

    public Vendor saveVendor(Vendor vendor) {
        return repository.save(vendor);
    }

    public List<Vendor> getAllVendors() {
        return repository.findAll();
    }

    public Vendor getVendorById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Vendor not found"));
    }

    public Vendor updateVendor(Long id, Vendor vendor) {
        Vendor oldVendor = getVendorById(id);

        oldVendor.setCompanyName(vendor.getCompanyName());
        oldVendor.setVendorType(vendor.getVendorType());
        oldVendor.setMobile(vendor.getMobile());
        oldVendor.setAlternate(vendor.getAlternate());
        oldVendor.setEmail(vendor.getEmail());
        oldVendor.setPassword(vendor.getPassword());
        oldVendor.setOfficeAddress(vendor.getOfficeAddress());
        oldVendor.setGstNumber(vendor.getGstNumber());
        oldVendor.setPanNumber(vendor.getPanNumber());
        oldVendor.setBankName(vendor.getBankName());
        oldVendor.setAccountNumber(vendor.getAccountNumber());
        oldVendor.setIfscCode(vendor.getIfscCode());
        oldVendor.setGroupSelection(vendor.getGroupSelection());
        oldVendor.setSpecialTerms(vendor.getSpecialTerms());
        oldVendor.setRemarks(vendor.getRemarks());

        return repository.save(oldVendor);
    }

    public void deleteVendor(Long id) {
        repository.deleteById(id);
    }
}