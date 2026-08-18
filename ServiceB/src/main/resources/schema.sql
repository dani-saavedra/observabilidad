CREATE TABLE IF NOT EXISTS customers
(
    id    SERIAL PRIMARY KEY,
    name  VARCHAR(100) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE
    );

INSERT INTO customers (name, email)
VALUES
    ('Juan Perez', 'juan@example.com'),
    ('Maria Gomez', 'maria@example.com'),
    ('Carlos Rodriguez', 'carlos@example.com')
    ON CONFLICT (email) DO NOTHING;