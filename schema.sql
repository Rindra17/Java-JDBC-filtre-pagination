\c product_management_db

CREATE TABLE Product (
  id int PRIMARY KEY,
  name varchar(50),
  price numeric(10,2),
  creation_datetime timestamp
);

CREATE TABLE Product_category (
  id int PRIMARY KEY,
  name varchar(50),
  product_id int references Product(id)
);
