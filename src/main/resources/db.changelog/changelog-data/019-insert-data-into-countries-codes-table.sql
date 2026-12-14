--liquibase formatted SQL

--changeset liquibase:insert-data-into-countries-codes-table
insert into countries_codes (code, name, is_supported)
values ('RU', 'RUSSIA', true),
('BY', 'BELARUS', true);
--rollback truncate table countries_codes cascade;
