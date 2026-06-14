CREATE TABLE company (
     company_id BIGSERIAL PRIMARY KEY,
     company_code VARCHAR(50) NOT NULL UNIQUE,
     company_name VARCHAR(200) NOT NULL,
     timezone VARCHAR(100),
     country VARCHAR(100),
     currency VARCHAR(20),
     active BOOLEAN DEFAULT TRUE,
     created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);