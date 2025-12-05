DROP DATABASE IF EXISTS product_management_db;
drop user if exists product_management_user;

create database product_management_db;

create user product_manager_user with password '123456';

\c product_management_db

GRANT ALL PRIVILEGES ON schema public TO product_management_user;

