CREATE TABLE tasks (
   id           UUID PRIMARY KEY DEFAULT gen_random_uuid(),
   title        VARCHAR(255) NOT NULL,
   description  VARCHAR(255),
   status       VARCHAR(50) NOT NULL,
   priority     VARCHAR(50) NOT NULL,
   due_date     TIMESTAMP,
   project_id   UUID NOT NULL REFERENCES projects(id),
   assignee_id  UUID REFERENCES users(id),
   created_by   UUID NOT NULL REFERENCES users(id),
   created_at   TIMESTAMP NOT NULL DEFAULT now()
);