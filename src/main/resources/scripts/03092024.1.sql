CREATE TABLE user_address (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    street VARCHAR(255) NOT NULL,
    ward VARCHAR(255) NOT NULL,
    district VARCHAR(255) NOT NULL,
    province VARCHAR(255) NOT NULL,
    country VARCHAR(255) DEFAULT 'Vietnam',
    user_id BIGINT,
    FOREIGN KEY (user_id) REFERENCES shopee_user(id)
);