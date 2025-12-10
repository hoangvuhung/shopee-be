use shopee;

create table order_item (
	id BIGINT AUTO_INCREMENT PRIMARY KEY,
    product_id BIGINT NOT NULL UNIQUE,
    variant_id BIGINT NOT NULL,
    quantity BIGINT,
    subtotal_price BIGINT,
    order_id BIGINT,
    order_item_status VARCHAR(50),
    FOREIGN KEY (product_id) REFERENCES product(id),
	FOREIGN KEY (variant_id) REFERENCES variant(id),
    FOREIGN KEY (order_id) REFERENCES order_table(id)
);


ALTER TABLE product
ADD  owner VARCHAR(50);

