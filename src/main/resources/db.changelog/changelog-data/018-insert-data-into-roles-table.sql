--liquibase formatted SQL

--changeset liquibase:insert-data-into-roles-table
insert into roles (role)
values ('ADMIN'),
('USER'),
('ARTIST');
--rollback truncate table roles cascade;
