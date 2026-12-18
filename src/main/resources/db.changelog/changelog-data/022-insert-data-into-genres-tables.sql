--liquibase formatted SQL

--changeset liquibase:insert-data-into-genres-tables
insert into genres (genre)
values ('Russian rock'),
('Gothic rock'),
('Local indie music'),
('Pop pank'),
('Rusian rap'),
('Rap and hip-hop');
--rollback truncate table genres cascade;
