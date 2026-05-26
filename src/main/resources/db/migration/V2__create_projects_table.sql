CREATE TABLE projects (
   id           UUID PRIMARY KEY DEFAULT gen_random_uuid(),
   name         VARCHAR(255) NOT NULL,
   description  VARCHAR(255) NOT NULL,
   owner_id     UUID NOT NULL REFERENCES users(id),
   created_at   TIMESTAMP NOT NULL DEFAULT now()
);