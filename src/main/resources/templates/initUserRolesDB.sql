CREATE TABLE IF NOT EXISTS user_roles (

    user_id   BIGSERIAL NOT NULL,
    user_role TEXT[] NOT NULL,

    -- Definiert user_id als Primary Key
     CONSTRAINT pk_user_roles PRIMARY KEY (user_id),

    -- Definiert user_id a ls Foreign Key, der auf die Tabelle 'users' verweist
    CONSTRAINT fk_user_roles_users FOREIGN KEY (user_id) REFERENCES users (user_id) ON DELETE CASCADE
);