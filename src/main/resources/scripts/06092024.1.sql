CREATE TABLE banner
(
    id         BIGINT AUTO_INCREMENT PRIMARY KEY,
    images     VARCHAR(255),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

INSERT INTO banner (images) value ('https://firebasestorage.googleapis.com/v0/b/shopee-api-9160d.appspot.com/o/banner_items%2Fbannergiamgia.jpeg?alt=media&token=030780d9-ef60-4eba-8bd9-fefe4880aa0a'),
('https://firebasestorage.googleapis.com/v0/b/shopee-api-9160d.appspot.com/o/banner_items%2Fbannerlamdep.jpeg?alt=media&token=f95540f7-e6c4-40bf-9e04-1e33fffca17b'),
('https://firebasestorage.googleapis.com/v0/b/shopee-api-9160d.appspot.com/o/banner_items%2Fbannervoucher.jpeg?alt=media&token=0b691c03-6a0d-4ccb-9f19-97742731b7b2'),
('https://firebasestorage.googleapis.com/v0/b/shopee-api-9160d.appspot.com/o/banner_items%2Fbannerquockhanh.jpeg?alt=media&token=dbaa9352-de17-43ec-a720-e362b7144aa3'),
('https://firebasestorage.googleapis.com/v0/b/shopee-api-9160d.appspot.com/o/banner_items%2Fbannerchamsocnhacua.jpeg?alt=media&token=f62e1094-9161-4dd0-ba20-1725263897b0');
