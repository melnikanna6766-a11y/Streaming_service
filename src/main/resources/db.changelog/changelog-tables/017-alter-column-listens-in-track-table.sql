--liquibase formatted SQL

--changeset liquibase:alter-column-listens-in-track-table
alter table tracks
add column listens bigint;
--rollback alter table tracks drop column listens;
