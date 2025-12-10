CREATE TABLE user_address
(
    id         BIGINT AUTO_INCREMENT PRIMARY KEY,
    street     VARCHAR(255) NOT NULL,
    ward       VARCHAR(255) NOT NULL,
    district   VARCHAR(255) NOT NULL,
    province   VARCHAR(255) NOT NULL,
    country    VARCHAR(255) DEFAULT 'Vietnam',
    user_id    BIGINT,
    created_at TIMESTAMP    DEFAULT CURRENT_TIMESTAMP,

    updated_at TIMESTAMP    DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES shopee_user (id)
);

INSERT INTO user_address (street, ward, district, province, country, user_id)
VALUES
    ('Street 1', 'Ward 1', 'District 1', 'Province 1', 'Vietnam', 1),
    ('Street 2', 'Ward 2', 'District 2', 'Province 2', 'Vietnam', 1),
    ('Street 3', 'Ward 3', 'District 3', 'Province 3', 'Vietnam', 1),
    ('Street 4', 'Ward 4', 'District 4', 'Province 4', 'Vietnam', 1),
    ('Street 5', 'Ward 5', 'District 5', 'Province 5', 'Vietnam', 1),
    ('Street 6', 'Ward 6', 'District 6', 'Province 6', 'Vietnam', 1),
    ('Street 7', 'Ward 7', 'District 7', 'Province 7', 'Vietnam', 1),
    ('Street 8', 'Ward 8', 'District 8', 'Province 8', 'Vietnam', 1),
    ('Street 9', 'Ward 9', 'District 9', 'Province 9', 'Vietnam', 1),
    ('Street 10', 'Ward 10', 'District 10', 'Province 10', 'Vietnam', 1);




CREATE TABLE `order_table`
(
    `id`          BIGINT   NOT NULL AUTO_INCREMENT,                                        -- Primary key, tự động tăng
    `created_at`  DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,                             -- Ngày tạo
    `updated_at`  DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP, -- Ngày cập nhật

    `total_price` INT      NOT NULL CHECK (`total_price` > 0),                             -- Tổng giá của đơn hàng, phải lớn hơn 0
    `user_id`     BIGINT   NOT NULL,                                                       -- Khóa ngoại tới bảng `user`
    `address_id`  BIGINT   NOT NULL,                                                       -- Khóa ngoại tới bảng `address`

    PRIMARY KEY (`id`),                                                                    -- Khóa chính là cột `id`

    -- Ràng buộc khóa ngoại

    CONSTRAINT `fk_order_user` FOREIGN KEY (`user_id`) REFERENCES `shopee_user` (`id`) ON DELETE CASCADE,
    CONSTRAINT `fk_order_address` FOREIGN KEY (`address_id`) REFERENCES `user_address` (`id`) ON DELETE CASCADE
);

ALTER TABLE `cart_item`
    ADD COLUMN `order_id` BIGINT;

ALTER TABLE `cart_item`
    ADD CONSTRAINT `fk_cart_item_order`
        FOREIGN KEY (`order_id`) REFERENCES `order_table` (`id`)
            ON DELETE CASCADE;
