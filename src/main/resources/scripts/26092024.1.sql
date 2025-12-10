ALTER TABLE order_item DROP FOREIGN KEY order_item_ibfk_1;
ALTER TABLE order_item DROP INDEX product_id;
ALTER TABLE order_item ADD CONSTRAINT order_item_ibfk_1 FOREIGN KEY (product_id) REFERENCES product(id);
