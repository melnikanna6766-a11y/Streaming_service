--liquibase formatted SQL

--changeset liquibase:insert-data-into-album-types-tables
insert into album_types (album_type)
values ('SINGLE'),
('ALBUM');
--rollback truncate table album_types cascade;
