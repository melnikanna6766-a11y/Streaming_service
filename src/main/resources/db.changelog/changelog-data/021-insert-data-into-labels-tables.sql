--liquibase formatted SQL

--changeset liquibase:insert-data-into-labels-tables
insert into labels (label_name)
values ('hahaha'),
('none');
--rollback truncate table labels cascade;
