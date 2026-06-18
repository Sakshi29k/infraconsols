package com.kalibyte.infraconsole.vendor.controller;

import com.kalibyte.infraconsole.vendor.entity.Vendor;
import com.kalibyte.infraconsole.vendor.service.VendorService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/vendors")
@CrossOrigin(origins = "*")
public class VendorController {

    private final VendorService service;

    public VendorController(VendorService service) {
        this.service = service;
    }

    @PostMapping
    public Vendor addVendor(@RequestBody Vendor vendor) {
        return service.saveVendor(vendor);
    }

    @GetMapping
    public List<Vendor> getAllVendors() {
        return service.getAllVendors();
    }

    @GetMapping("/{id}")
    public Vendor getVendorById(@PathVariable Long id) {
        return service.getVendorById(id);
    }

    @PutMapping("/{id}")
    public Vendor updateVendor(@PathVariable Long id, @RequestBody Vendor vendor) {
        return service.updateVendor(id, vendor);
    }

    @DeleteMapping("/{id}")
    public String deleteVendor(@PathVariable Long id) {
        service.deleteVendor(id);
        return "Vendor deleted successfully";
    }
}