CREATE TABLE product
(
    id                  BIGINT AUTO_INCREMENT PRIMARY KEY,                                            -- ID của sản phẩm, là khóa chính
    name_product        VARCHAR(255)  NOT NULL,                                                       -- Tên sản phẩm
    price               INT           NOT NULL CHECK (price > 0),                                     -- Giá của sản phẩm
    sold                INT CHECK (sold > 0),                                                         -- Số lượng sản phẩm đã bán
    ratings             INT NOT NULL CHECK (ratings > 0),
    star                INT NOT NULL CHECK (star > 0),
    description_product TEXT,                                                                         -- Mô tả sản phẩm
    video_url           VARCHAR(2048),                                                                -- Link video mô tả sản phẩm
    thumbnail_url       VARCHAR(2048) NOT NULL,                                                       -- Link hình ảnh mô tả sản phẩm
    is_active           BOOLEAN       NOT NULL DEFAULT TRUE,                                          -- Trạng thái hoạt động của sản phẩm

    created_at          TIMESTAMP              DEFAULT CURRENT_TIMESTAMP,                             -- Thời gian tạo (tự động sinh)

    updated_at          TIMESTAMP              DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP, -- Thời gian cập nhật (tự động sinh khi cập nhật)

    category_id         BIGINT,                                                                       -- Khóa ngoại liên kết với bảng category

    CONSTRAINT fk_category
        FOREIGN KEY (category_id)
            REFERENCES category (id)                                                                  -- Liên kết với bảng category
            ON DELETE SET NULL                                                                        -- Khi xóa category, đặt category_id của product thành NULL
);

CREATE TABLE variant
(
    id               BIGINT AUTO_INCREMENT PRIMARY KEY,                               -- ID của biến thể, là khóa chính
    color            VARCHAR(20),                                                     -- Màu của biến thể
    size             VARCHAR(20),                                                     -- Kích thước của biến thể
    quantity_variant INT NOT NULL CHECK (quantity_variant > 0),
    product_id       BIGINT,                                                          -- Khóa ngoại liên kết với bảng product
    image_url       VARCHAR(2048) NOT NULL,
    created_at       TIMESTAMP DEFAULT CURRENT_TIMESTAMP,                             -- Thời gian tạo (tự động sinh)
    updated_at       TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP, -- Thời gian cập nhật (tự động sinh khi cập nhật)
    category_id      BIGINT,                                                          -- Khóa ngoại liên kết với bảng category

    CONSTRAINT fk_product
        FOREIGN KEY (product_id)
            REFERENCES product (id)                                                   -- Liên kết với bảng product
            ON DELETE CASCADE                                                         -- Khi xóa product, tự động xóa các biến thể liên quan
);