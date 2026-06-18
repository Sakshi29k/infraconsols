CREATE TABLE IF NOT EXISTS projects (
    id BIGSERIAL PRIMARY KEY,

    project_name VARCHAR(255) NOT NULL,
    alias_name VARCHAR(255),
    department VARCHAR(255),
    location VARCHAR(255),
    division VARCHAR(255),
    zone VARCHAR(255),

    estimated_amount DOUBLE PRECISION,
    emd DOUBLE PRECISION,
    project_fees DOUBLE PRECISION,

    posted_date DATE,
    end_date DATE,

    description TEXT,

    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS project_contact_persons (
    id BIGSERIAL PRIMARY KEY,

    name VARCHAR(255),
    email VARCHAR(255),
    phone1 VARCHAR(50),

    project_id BIGINT,

    CONSTRAINT fk_project_contact_project
        FOREIGN KEY (project_id)
        REFERENCES projects(id)
        ON DELETE CASCADE
);