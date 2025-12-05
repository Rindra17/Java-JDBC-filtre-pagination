DROP DATABASE IF EXISTS product_management_db;
DROP user if exists product_manager_user;

create database product_management_db;

create user product_manager_user with password '123456';

\c product_management_db

GRANT ALL PRIVILEGES ON schema public TO product_manager_user;

GRANT ALL PRIVILEGES ON ALL TABLES IN SCHEMA public TO product_manager_user;

GRANT ALL PRIVILEGES ON ALL SEQUENCES IN SCHEMA public TO product_manager_user;

ALTER DEFAULT PRIVILEGES IN SCHEMA public 
GRANT ALL PRIVILEGES ON TABLES TO product_manager_user;

ALTER DEFAULT PRIVILEGES IN SCHEMA public 
GRANT ALL PRIVILEGES ON SEQUENCES TO product_manager_user;


