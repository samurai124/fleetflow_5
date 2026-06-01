ALTER TABLE client
DROP COLUMN nom,
DROP COLUMN email,
DROP COLUMN ville,
DROP COLUMN telephone,
MODIFY COLUMN id BIGINT NOT NULL;

ALTER TABLE client
    ADD CONSTRAINT fk_user_client
        FOREIGN KEY (id)
            REFERENCES user(id);



ALTER TABLE chauffeur
DROP COLUMN telephone,
DROP COLUMN nom,
MODIFY COLUMN id BIGINT NOT NULL;

ALTER TABLE chauffeur
    ADD CONSTRAINT fk_user_chauffeur
        FOREIGN KEY (id)
            REFERENCES user(id);