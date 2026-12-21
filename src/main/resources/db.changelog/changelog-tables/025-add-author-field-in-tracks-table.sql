--liquibase formatted SQL

--changeset liquibase:add-author-field-in-tracks-table
alter table tracks
add column author varchar(50) not null unique;
--rollback alter table tracks drop column author;