CREATE TABLE cart
(
    id         BIGINT PRIMARY KEY AUTO_INCREMENT,                               -- Unique identifier for the cart
    
    total_price bigint,

    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,                             -- Automatically sets the creation time

    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP, -- Automatically updates the timestamp when any changes are made

    user_id    BIGINT,                                                          -- Foreign key that references the user who owns the cart

    CONSTRAINT fk_user
        FOREIGN KEY (user_id)
            REFERENCES shopee_user (id)                                         -- References the id column in the shopee_user table
            ON DELETE SET NULL                                                  -- Sets user_id to NULL if the referenced user is deleted
);

CREATE TABLE `cart_item`
(
    `id`         BIGINT   NOT NULL AUTO_INCREMENT,                                        -- Primary key

    `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,                             -- Automatically set on creation, not nullable

    `updated_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP, -- Automatically update on modification, not nullable

    `amount`     INT      NOT NULL CHECK (`amount` >= 0),                                 -- Not nullable, must be greater than or equal to 0

    `quantity`   INT      NOT NULL CHECK (`quantity` >= 0),                               -- Not nullable, must be greater than or equal to 0

    `unit_price` INT      NOT NULL CHECK (`unit_price` >= 0),                             -- Not nullable, must be greater than or equal to 0

    `cart_id`    BIGINT   NOT NULL,                                                       -- Foreign key, not nullable

    `product_id` BIGINT   NOT NULL,                                                       -- Foreign key, not nullable

    `variant_id` BIGINT   NOT NULL,                                                       -- Foreign key, not nullable

    PRIMARY KEY (`id`),                                                                   -- Primary key on `id`

    -- Foreign key constraints
    CONSTRAINT `fk_cart_item_cart` FOREIGN KEY (`cart_id`) REFERENCES `cart` (`id`) ON DELETE CASCADE,
    CONSTRAINT `fk_cart_item_product` FOREIGN KEY (`product_id`) REFERENCES `product` (`id`) ON DELETE CASCADE,
    CONSTRAINT `fk_cart_item_variant` FOREIGN KEY (`variant_id`) REFERENCES `variant` (`id`) ON DELETE CASCADE

) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4
  COLLATE = utf8mb4_0900_ai_ci;

INSERT INTO category (name_category, images)
VALUES ('Thời Trang Nam',
        'https://firebasestorage.googleapis.com/v0/b/shopee-api-9160d.appspot.com/o/category_items%2Fthoitrangnam.png?alt=media&token=5d16c07a-b302-425b-a6de-dbb1a217a707'),
       ('Thiết Bị Điện Tử',
        'https://firebasestorage.googleapis.com/v0/b/shopee-api-9160d.appspot.com/o/category_items%2Fthietbidientu.png?alt=media&token=cdfc10ab-257d-479e-bb42-b9a53e5effc1'),
       ('Điện Thoại & Phụ Kiện',
        'https://firebasestorage.googleapis.com/v0/b/shopee-api-9160d.appspot.com/o/category_items%2Fdienthoai%26phukien.png?alt=media&token=5b5f2eb6-15b8-437f-b5a2-4b6df18bfabd'),
       ('Máy Tính & Laptop',
        'https://firebasestorage.googleapis.com/v0/b/shopee-api-9160d.appspot.com/o/category_items%2Fmaytinh%26laptop.png?alt=media&token=4f515a02-356a-4d84-bd6b-c7aea1637f34'),
       ('Máy Ảnh & Máy Quay Phim',
        'https://firebasestorage.googleapis.com/v0/b/shopee-api-9160d.appspot.com/o/category_items%2Fmayanh%26mayquayphim.png?alt=media&token=25da5477-a770-4d0d-8df4-5b71651ff0f5'),
       ('Đồng Hồ',
        'https://firebasestorage.googleapis.com/v0/b/shopee-api-9160d.appspot.com/o/category_items%2Fdongho.png?alt=media&token=9dec5971-6e8e-4e33-8ce6-c1d403efee45'),
       ('Giày Dép Nam',
        'https://firebasestorage.googleapis.com/v0/b/shopee-api-9160d.appspot.com/o/category_items%2Fgiaydepnam.png?alt=media&token=e6dda957-2a42-4bc0-96d5-e266bbdc8b8d'),
       ('Thiết Bị Gia Dụng',
        'https://firebasestorage.googleapis.com/v0/b/shopee-api-9160d.appspot.com/o/category_items%2Fthietbigiadun.png?alt=media&token=9c5b5998-a909-4f1d-ab8c-f827247f254a'),
       ('Thể Thao',
        'https://firebasestorage.googleapis.com/v0/b/shopee-api-9160d.appspot.com/o/category_items%2Fthethao.png?alt=media&token=72798f8c-85e0-4704-b24e-06cbe38b2b56'),
       ('Oto & Xe Máy & Xe Đạp',
        'https://firebasestorage.googleapis.com/v0/b/shopee-api-9160d.appspot.com/o/category_items%2Foto%26xemay%26xedap.png?alt=media&token=f879d59c-ba5a-4f04-b9f1-3d35ad72c918'),
       ('Balo & Túi Ví Nam',
        'https://firebasestorage.googleapis.com/v0/b/shopee-api-9160d.appspot.com/o/category_items%2Fbalo%26tuivinam.png?alt=media&token=c888586c-a8b0-4c31-8652-43eaac066fbd'),
       ('Đồ Chơi',
        'https://firebasestorage.googleapis.com/v0/b/shopee-api-9160d.appspot.com/o/category_items%2Fdochoi.png?alt=media&token=9795d962-100c-4c59-b88d-84e8cb116965'),
       ('Chăm Sóc Thú Cưng',
        'https://firebasestorage.googleapis.com/v0/b/shopee-api-9160d.appspot.com/o/category_items%2Fchamsocthucung.png?alt=media&token=a90c0375-26b5-4dd8-824f-5fe0d479db72'),
       ('Dụng Cụ & Thiết Bị Tiện Ích',
        'https://firebasestorage.googleapis.com/v0/b/shopee-api-9160d.appspot.com/o/category_items%2Fdungcu%26thietbitienich.png?alt=media&token=90390229-21be-41ff-bd2f-7c4fa2413722'),
       ('Thời Trang Nữ',
        'https://firebasestorage.googleapis.com/v0/b/shopee-api-9160d.appspot.com/o/category_items%2Fthoitrangnu.png?alt=media&token=3c5cd9aa-ab15-4824-952d-cfd125538c12'),
       ('Mẹ & Bé',
        'https://firebasestorage.googleapis.com/v0/b/shopee-api-9160d.appspot.com/o/category_items%2Fme%26be.png?alt=media&token=48aef16a-fae0-45fa-b167-9ae9b32b011b'),
       ('Nhà Cửa & Đời Sống',
        'https://firebasestorage.googleapis.com/v0/b/shopee-api-9160d.appspot.com/o/category_items%2Fnhacua%26doisong.png?alt=media&token=10aa0825-e8d9-4b81-842b-d84b933e17a3'),
       ('Sắc Đẹp',
        'https://firebasestorage.googleapis.com/v0/b/shopee-api-9160d.appspot.com/o/category_items%2Fsacdep.png?alt=media&token=39ec0be9-f763-49b6-9454-372c7fb24fdd'),
       ('Sức Khỏe',
        'https://firebasestorage.googleapis.com/v0/b/shopee-api-9160d.appspot.com/o/category_items%2Fsuckhoe.png?alt=media&token=e32670ed-4313-477a-a4ce-f46f8d4cf5e3'),
       ('Giày Dép Nữ',
        'https://firebasestorage.googleapis.com/v0/b/shopee-api-9160d.appspot.com/o/category_items%2Fgiaydepnu.png?alt=media&token=3e0f5493-b88b-4d43-beae-1a5aadfccea1'),
       ('Túi Ví Nữ',
        'https://firebasestorage.googleapis.com/v0/b/shopee-api-9160d.appspot.com/o/category_items%2Ftuivinu.png?alt=media&token=869b37c8-61a2-4d4c-821d-f360427d00ed'),
       ('Phụ Kiện & Trang Sức Nữ',
        'https://firebasestorage.googleapis.com/v0/b/shopee-api-9160d.appspot.com/o/category_items%2Fphukientrangsucnu.png?alt=media&token=f6c7ee20-1b6d-48c6-ab41-5acaaea777ce'),
       ('Bách Hóa Online',
        'https://firebasestorage.googleapis.com/v0/b/shopee-api-9160d.appspot.com/o/category_items%2Fbachhoaonline.png?alt=media&token=61d03e6f-0d00-49ef-965b-06d8351c217f'),
       ('Nhà Sách Online',
        'https://firebasestorage.googleapis.com/v0/b/shopee-api-9160d.appspot.com/o/category_items%2Fnhasachonline.png?alt=media&token=99849c15-d43d-471d-a66e-db4badcbebcc'),
       ('Thời Trang Trẻ Em',
        'https://firebasestorage.googleapis.com/v0/b/shopee-api-9160d.appspot.com/o/category_items%2Fthoitrangtreem.png?alt=media&token=e1708a10-2e41-4824-8da4-e98d690e6abe'),
       ('Giặt Giũ & Chăm Sóc Nhà Cửa',
        'https://firebasestorage.googleapis.com/v0/b/shopee-api-9160d.appspot.com/o/category_items%2Fgiatgiu%26chamsocnhacua.png?alt=media&token=9ed1f64b-18fb-49af-b21a-3d9c41a206eb');

INSERT INTO `product` (`name_product`, `price`, `description_product`, `thumbnail_url`, `is_active`,
                       `category_id`, `ratings`, `sold`, `star`)
VALUES ('Men\'s T-shirt', 100, 'A stylish men\'s T-shirt',
        "https://firebasestorage.googleapis.com/v0/b/shopee-api-9160d.appspot.com/o/men_fashion%2FMen%5C's%20T-shirt.webp?alt=media&token=cc980788-353c-4191-8807-fe97e71f0204",
        1, 1, 5, 10, 4.5),
       ('Men\'s Jeans', 200, 'Comfortable men\'s jeans',
        "https://firebasestorage.googleapis.com/v0/b/shopee-api-9160d.appspot.com/o/men_fashion%2FMen%5C's%20Jeans.jpeg?alt=media&token=4120acff-913a-438f-a855-c6e7c9e349ba",
        1, 1, 4, 15, 4.0),
       ('Men\'s Jacket', 300, 'Warm men\'s jacket',
        "https://firebasestorage.googleapis.com/v0/b/shopee-api-9160d.appspot.com/o/men_fashion%2FMen%5C's%20jacket.jpeg?alt=media&token=0c336d36-8ada-4a29-b9c7-055c12df9725",
        1, 1, 5, 20, 4.5),
       ('Men\'s Sneakers', 400, 'Trendy men\'s sneakers',
        "https://firebasestorage.googleapis.com/v0/b/shopee-api-9160d.appspot.com/o/men_fashion%2FMen%5C's%20Sneakers.jpeg?alt=media&token=84f4c6af-2b10-452e-adb3-173c58c9eb5a",
        1, 1, 3, 25, 3.5),
       ('Men\'s Watch', 500, 'Elegant men\'s watch',
        "https://firebasestorage.googleapis.com/v0/b/shopee-api-9160d.appspot.com/o/men_fashion%2FMen%5C's%20Watch.jpeg?alt=media&token=71319066-4d34-4183-9a63-079f4472ef1c",
        1, 1, 4, 30, 4.0),
       ('Men\'s Sunglasses', 600, 'Stylish men\'s sunglasses',
        "https://firebasestorage.googleapis.com/v0/b/shopee-api-9160d.appspot.com/o/men_fashion%2FMen%5C's%20Sunglasses.jpeg?alt=media&token=fd65e462-8dcb-4a4e-89b5-241947f84793",
        1, 1, 5, 35, 4.5),
       ('Men\'s Leather Jacket', 700, 'Classic leather jacket',"https://firebasestorage.googleapis.com/v0/b/shopee-api-9160d.appspot.com/o/men_fashion%2F'Men%5C's%20Leather%20Jacket'.jpeg?alt=media&token=a2e44c25-2b39-4f35-9e85-1337934a1468", 1, 1, 2, 40, 3.0),
    ('Men\'s Wallet', 800, 'Premium leather wallet', "https://firebasestorage.googleapis.com/v0/b/shopee-api-9160d.appspot.com/o/men_fashion%2FMen%5C's%20Wallet.jpeg?alt=media&token=ba120753-8acb-4abf-9204-6e5f8397dbdf", 1, 1, 4, 45, 4.0),
    ('Men\'s Boots', 900, 'Durable men\'s boots',  "https://firebasestorage.googleapis.com/v0/b/shopee-api-9160d.appspot.com/o/men_fashion%2FMen%5C's%20Boots.jpeg?alt=media&token=da480f9f-e3a6-4ae9-a103-c82507c6b61b", 1, 1, 5, 50, 4.5),
    ('Men\'s Belt', 1000, 'Stylish men\'s belt',  "https://firebasestorage.googleapis.com/v0/b/shopee-api-9160d.appspot.com/o/men_fashion%2FMen%5C's%20Belt.jpeg?alt=media&token=bbe36580-0b3e-4500-98cc-df4da5ab1fe4", 1, 1, 5, 55, 5.0),
    ('Men\'s Shorts', 1100, 'Comfortable men\'s shorts',  "https://firebasestorage.googleapis.com/v0/b/shopee-api-9160d.appspot.com/o/men_fashion%2FMen%5C's%20Shorts.jpeg?alt=media&token=9b1cd3cc-38d9-4ea5-a35d-b796136de3eb", 1, 1, 4, 60, 4.0),
    ('Men\'s Hat', 1200, 'Stylish men\'s hat',  "https://firebasestorage.googleapis.com/v0/b/shopee-api-9160d.appspot.com/o/men_fashion%2FMen%5C's%20Hat.jpeg?alt=media&token=fa3a980a-5f14-47f1-88bb-75c4a1bde5b5", 1, 1, 3, 65, 3.5),
    ('Men\'s Suit', 1300, 'Formal men\'s suit',  "https://firebasestorage.googleapis.com/v0/b/shopee-api-9160d.appspot.com/o/men_fashion%2FMen%5C's%20Suit.jpeg?alt=media&token=3c8ff8bf-bb7a-46e3-8150-98af38fc5727", 1, 1, 5, 70, 5.0),
    ('Men\'s Tie', 1400, 'Elegant men\'s tie',  "https://firebasestorage.googleapis.com/v0/b/shopee-api-9160d.appspot.com/o/men_fashion%2FMen%5C's%20Tie.jpeg?alt=media&token=2626506a-7151-46e8-9a07-05ba18c3c010", 1, 1, 2, 75, 3.0),
    ('Men\'s Blazer', 1500, 'Stylish men\'s blazer',  "https://firebasestorage.googleapis.com/v0/b/shopee-api-9160d.appspot.com/o/men_fashion%2FMen%5C's%20Blazer.jpeg?alt=media&token=c6b6df83-efa1-49b1-a1b8-95f7d9823326", 1, 1, 4, 80, 4.0),
    ('Men\'s Scarf', 1600, 'Warm men\'s scarf',  "https://firebasestorage.googleapis.com/v0/b/shopee-api-9160d.appspot.com/o/men_fashion%2FMen%5C's%20Scarf.jpeg?alt=media&token=692c6929-8a73-4d24-9639-5955bacd8aef", 1, 1, 5, 85, 4.5),
    ('Men\'s Polo Shirt', 1700, 'Comfortable polo shirt',
        "https://firebasestorage.googleapis.com/v0/b/shopee-api-9160d.appspot.com/o/men_fashion%2FMen%5C's%20Polo%20Shirt.jpeg?alt=media&token=a18c65f2-6374-44da-8b82-4cb944150a15",
        1, 1, 4, 90, 4.0),
       ('Men\'s Sweatshirt', 1800, 'Cozy men\'s sweatshirt',
        "https://firebasestorage.googleapis.com/v0/b/shopee-api-9160d.appspot.com/o/men_fashion%2FMen%5C's%20Sweatshirt.jpeg?alt=media&token=67da649f-e9b4-46fb-bb06-2b37e5ffc89a",
        1, 1, 3, 95, 3.5),
       ('Men\'s Sandals', 1900, 'Casual men\'s sandals',
        "https://firebasestorage.googleapis.com/v0/b/shopee-api-9160d.appspot.com/o/men_fashion%2FMen%5C's%20Sandals.jpeg?alt=media&token=8c261ac8-e9e2-4707-9409-0222cc584d0f",
        1, 1, 5, 100, 5.0),
       ('Men\'s Gloves', 2000, 'Warm men\'s gloves',
        "https://firebasestorage.googleapis.com/v0/b/shopee-api-9160d.appspot.com/o/men_fashion%2FMen%5C's%20Gloves.jpeg?alt=media&token=8bd6bb16-6e78-46c7-9cef-aea8edb626c2",
        1, 1, 4, 105, 4.0),
       ('Men\'s Swimwear', 2100, 'Stylish swimwear', "https://firebasestorage.googleapis.com/v0/b/shopee-api-9160d.appspot.com/o/men_fashion%2FMen%5C's%20Swimwear.jpeg?alt=media&token=a0784cfc-d665-4415-94d9-ae8913e8d813", 1, 1, 5, 110, 4.5),
    ('Men\'s Ring', 2200, 'Elegant men\'s ring',  "https://firebasestorage.googleapis.com/v0/b/shopee-api-9160d.appspot.com/o/men_fashion%2FMen%5C's%20Ring.jpeg?alt=media&token=07352e58-50b6-409c-ae00-7d401843a733", 1, 1, 3, 115, 3.5),
    ('Men\'s Necklace', 2300, 'Stylish men\'s necklace',  "https://firebasestorage.googleapis.com/v0/b/shopee-api-9160d.appspot.com/o/men_fashion%2FMen%5C's%20Necklace.jpeg?alt=media&token=79b4892e-a054-4dd9-b160-eb88ee89f8c2", 1, 1, 4, 120, 4.0),
    ('Men\'s Earrings', 2400, 'Trendy men\'s earrings',  "https://firebasestorage.googleapis.com/v0/b/shopee-api-9160d.appspot.com/o/men_fashion%2FMen%5C's%20Earrings.jpeg?alt=media&token=ffdc6386-e705-4d40-95a9-9883a2961d53", 1, 1, 5, 125, 4.5),
    ('Men\'s Perfume', 2500, 'Luxury men\'s perfume',  "https://firebasestorage.googleapis.com/v0/b/shopee-api-9160d.appspot.com/o/men_fashion%2FMen%5C's%20Perfume.jpeg?alt=media&token=48ad8cb2-a193-4405-a3dc-0da4a260c99b", 1, 1, 5, 130, 5.0),
    ('Men\'s Socks', 2600, 'Comfortable men\'s socks',  "https://firebasestorage.googleapis.com/v0/b/shopee-api-9160d.appspot.com/o/men_fashion%2FMen%5C's%20Socks.jpeg?alt=media&token=704501b7-dd41-4581-9c47-0d837d9f0be1", 1, 1, 4, 135, 4.0),
    ('Men\'s Beanie', 2700, 'Warm men\'s beanie',  "https://firebasestorage.googleapis.com/v0/b/shopee-api-9160d.appspot.com/o/men_fashion%2FMen%5C's%20Beanie.jpeg?alt=media&token=d4ecc457-8740-4d1a-a25a-3bed32dc46e7", 1, 1, 3, 140, 3.5),
    ('Men\'s Cufflinks', 2800, 'Elegant cufflinks',  "https://firebasestorage.googleapis.com/v0/b/shopee-api-9160d.appspot.com/o/men_fashion%2FMen%5C's%20Cufflinks.jpeg?alt=media&token=c8acabe5-1966-4cb4-87f6-07be6163dbca", 1, 1, 5, 145, 5.0),
    ('Men\'s Briefcase', 2900, 'Professional briefcase',
        "https://firebasestorage.googleapis.com/v0/b/shopee-api-9160d.appspot.com/o/men_fashion%2FMen%5C's%20Briefcase.jpeg?alt=media&token=d6d5c7db-1149-4105-bda3-016898168e9f",
        1, 1, 4, 150, 4.0),
    ('Men\'s Backpack', 3000, 'Durable backpack',  "https://firebasestorage.googleapis.com/v0/b/shopee-api-9160d.appspot.com/o/men_fashion%2FMen%5C's%20Backpack.jpeg?alt=media&token=944d6db8-0c8f-4428-98c9-4b79b9787b02", 1, 1, 5, 155, 4.5);

INSERT INTO `variant` (`color`, `size`, `quantity_variant`, `product_id`, `category_id`, `image_url`)
VALUES
    ('Red', 'M', 50, 1, 1, "https://firebasestorage.googleapis.com/v0/b/shopee-api-9160d.appspot.com/o/variant%2Ft-shirt%2F2.jpeg?alt=media&token=a00e6f91-1ba5-421e-a0bc-dfe7840b5ea3"), -- Variant for Product 1
    ('Blue', 'L', 40, 1, 1,"https://firebasestorage.googleapis.com/v0/b/shopee-api-9160d.appspot.com/o/variant%2Ft-shirt%2F3.jpeg?alt=media&token=322821e5-946a-4623-b115-ec00c897258b"), -- Variant for Product 2
    ('Green', 'S', 60, 1, 1,"https://firebasestorage.googleapis.com/v0/b/shopee-api-9160d.appspot.com/o/variant%2Ft-shirt%2Fdownload.jpeg?alt=media&token=e9e71bd4-5501-4b8d-9039-cf7cc1094f3b"), -- Variant for Product 3
    ('Black', 'XL', 30, 3, 1,"https://firebasestorage.googleapis.com/v0/b/shopee-api-9160d.appspot.com/o/variant%2Fjacket%2Fdownload%20(1).jpeg?alt=media&token=17c98707-49cd-4bec-aeab-9d6ff8681a84"), -- Variant for Product 4
    ('White', 'L', 20, 3, 1,"https://firebasestorage.googleapis.com/v0/b/shopee-api-9160d.appspot.com/o/variant%2Fjacket%2Fdownload%20(4).jpeg?alt=media&token=90e5c642-6a5c-4cbe-8308-3d17dd3d1d40"), -- Variant for Product 5
    ('Grey', 'M', 70, 3, 1,"https://firebasestorage.googleapis.com/v0/b/shopee-api-9160d.appspot.com/o/variant%2Fjacket%2Fdownload.jpeg?alt=media&token=34622971-b5d1-459d-9311-1517d2324a2d"), -- Variant for Product 6
    ('Brown', 'S', 90, 2, 1,"https://firebasestorage.googleapis.com/v0/b/shopee-api-9160d.appspot.com/o/variant%2Fjean%2Fdownload%20(1).jpeg?alt=media&token=df285f2d-3238-47aa-b169-9e1deea7f3df"), -- Variant for Product 7
    ('Navy', 'M', 80, 2, 1,"https://firebasestorage.googleapis.com/v0/b/shopee-api-9160d.appspot.com/o/variant%2Fjean%2Fdownload%20(2).jpeg?alt=media&token=e894027c-be93-4864-ae0e-ef21c28ce9a5"), -- Variant for Product 8
    ('Beige', 'L', 55, 2, 1,"https://firebasestorage.googleapis.com/v0/b/shopee-api-9160d.appspot.com/o/variant%2Fjean%2Fdownload%20(3).jpeg?alt=media&token=a0f687b6-ada7-405b-a9ff-ebf8c5c604a0"), -- Variant for Product 9
    ('Charcoal', 'XL', 65, 2, 1,"https://firebasestorage.googleapis.com/v0/b/shopee-api-9160d.appspot.com/o/variant%2Fjean%2Fdownload.jpeg?alt=media&token=e0f66c34-f412-43df-b136-5827fe824d9b"); -- Variant for Product 10


INSERT INTO `shopee_user` (`username`, `phone`, `email`, `password`)
VALUES
    ('john_doe', 1234567890, 'john@example.com', 'password123'),
        ('jane_doe', 9876543210, 'jane@example.com', 'password456'),
        ('alice_smith', 1122334455, 'alice@example.com', 'password789');

INSERT INTO cart (total_price, user_id)
VALUES (600, 1);

INSERT INTO `cart_item` (`amount`, `quantity`, `unit_price`, `cart_id`, `product_id`, `variant_id`)
VALUES (100, 1, 100, 1, 1, 1),
       (200, 1, 200, 1, 2, 7),
       (300, 1, 300, 1, 3, 4);