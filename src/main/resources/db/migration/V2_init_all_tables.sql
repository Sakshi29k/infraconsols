CREATE TABLE vendors (
                         id BIGSERIAL PRIMARY KEY,
                         company_name VARCHAR(255),
                         vendor_type VARCHAR(255),
                         mobile VARCHAR(255),
                         alternate VARCHAR(255),
                         email VARCHAR(255),
                         password VARCHAR(255),
                         office_address VARCHAR(1000),
                         gst_number VARCHAR(255),
                         pan_number VARCHAR(255),
                         bank_name VARCHAR(255),
                         account_number VARCHAR(255),
                         ifsc_code VARCHAR(255),
                         group_selection VARCHAR(255),
                         special_terms VARCHAR(1000),
                         remarks VARCHAR(1000)
);