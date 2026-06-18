package com.kalibyte.infraconsole.vendor.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "vendors")
public class Vendor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String companyName;
    private String vendorType;
    private String mobile;
    private String alternate;
    private String email;
    private String password;

    @Column(length = 1000)
    private String officeAddress;

    private String gstNumber;
    private String panNumber;
    private String bankName;
    private String accountNumber;
    private String ifscCode;
    private String groupSelection;

    @Column(length = 1000)
    private String specialTerms;

    @Column(length = 1000)
    private String remarks;

    public Vendor() {
    }

    public Long getId() {
        return id;
    }

    public String getCompanyName() {
        return companyName;
    }

    public String getVendorType() {
        return vendorType;
    }

    public String getMobile() {
        return mobile;
    }

    public String getAlternate() {
        return alternate;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public String getOfficeAddress() {
        return officeAddress;
    }

    public String getGstNumber() {
        return gstNumber;
    }

    public String getPanNumber() {
        return panNumber;
    }

    public String getBankName() {
        return bankName;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getIfscCode() {
        return ifscCode;
    }

    public String getGroupSelection() {
        return groupSelection;
    }

    public String getSpecialTerms() {
        return specialTerms;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public void setVendorType(String vendorType) {
        this.vendorType = vendorType;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public void setAlternate(String alternate) {
        this.alternate = alternate;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setOfficeAddress(String officeAddress) {
        this.officeAddress = officeAddress;
    }

    public void setGstNumber(String gstNumber) {
        this.gstNumber = gstNumber;
    }

    public void setPanNumber(String panNumber) {
        this.panNumber = panNumber;
    }

    public void setBankName(String bankName) {
        this.bankName = bankName;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public void setIfscCode(String ifscCode) {
        this.ifscCode = ifscCode;
    }

    public void setGroupSelection(String groupSelection) {
        this.groupSelection = groupSelection;
    }

    public void setSpecialTerms(String specialTerms) {
        this.specialTerms = specialTerms;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }
}