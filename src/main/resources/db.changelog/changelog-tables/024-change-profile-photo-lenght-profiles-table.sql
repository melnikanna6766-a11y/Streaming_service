--liquibase formatted SQL

--changeset liquibase:change-profile-photo-lenght-profiles-table
alter table profiles
alter column profile_photo type varchar(2097152);
--rollback alter table profiles alter column profile_photo type varchar(300);
