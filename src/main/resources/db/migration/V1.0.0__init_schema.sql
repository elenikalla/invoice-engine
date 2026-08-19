CREATE TABLE customers (
    id BIGSERIAL PRIMARY KEY,
    shop_id VARCHAR(255) NOT NULL,
    name VARCHAR(255) NOT NULL,
    vat_number VARCHAR(20) NOT NULL,
    tax_office VARCHAR(100),
    address VARCHAR(255),
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT unique_customer_vat_per_shop UNIQUE (shop_id, vat_number)
);

CREATE TABLE products (
    id BIGSERIAL PRIMARY KEY,
    shop_id VARCHAR(255) NOT NULL,
    sku VARCHAR(50) NOT NULL,
    name VARCHAR(255) NOT NULL,
    description TEXT,
    price NUMERIC(10, 2) NOT NULL CHECK (price >= 0),
    vat_category INT NOT NULL DEFAULT 1,
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT unique_product_sku_per_shop UNIQUE (shop_id, sku)
);

CREATE TABLE invoices (
    id BIGSERIAL PRIMARY KEY,
    shop_id VARCHAR(255) NOT NULL,
    invoice_number VARCHAR(50) NOT NULL,
    customer_id BIGINT REFERENCES customers(id),
    issue_date TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    total_net_value NUMERIC(12, 2) NOT NULL,
    total_vat NUMERIC(12, 2) NOT NULL,
    total_gross_value NUMERIC(12, 2) NOT NULL,
    status VARCHAR(30) NOT NULL DEFAULT 'DRAFT',
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT unique_invoice_number_per_shop UNIQUE (shop_id, invoice_number)
);

CREATE TABLE invoice_items (
    id BIGSERIAL PRIMARY KEY,
    shop_id VARCHAR(255) NOT NULL,
    invoice_id BIGINT NOT NULL REFERENCES invoices(id) ON DELETE CASCADE,
    product_id BIGINT NOT NULL REFERENCES products(id),
    quantity INT NOT NULL CHECK (quantity > 0),
    unit_price NUMERIC(10, 2) NOT NULL,
    net_value NUMERIC(12, 2) NOT NULL,
    vat_amount NUMERIC(12, 2) NOT NULL,
    gross_value NUMERIC(12, 2) NOT NULL
);

CREATE TABLE mydata_transmission_logs (
    id BIGSERIAL PRIMARY KEY,
    shop_id VARCHAR(255) NOT NULL,
    invoice_id BIGINT NOT NULL REFERENCES invoices(id),
    request_payload TEXT,
    response_payload TEXT,
    mydata_mark VARCHAR(50),
    mydata_uid VARCHAR(100),
    status VARCHAR(30) NOT NULL,
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);
CREATE TABLE users (
    id BIGSERIAL PRIMARY KEY,
    shop_id VARCHAR(255) NOT NULL,
    username VARCHAR(255) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(50) NOT NULL,
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);
INSERT INTO users (shop_id, username, password, role)
VALUES (
    'default-shop',
    'admin',
    'password',
    'Admin'
);