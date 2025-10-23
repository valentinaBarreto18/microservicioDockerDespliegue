-- Tabla de Familias
CREATE TABLE IF NOT EXISTS families (
                                        id BIGSERIAL PRIMARY KEY,
                                        name VARCHAR(255) NOT NULL,
    description TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
    );

-- Tabla de Miembros de la Familia
CREATE TABLE IF NOT EXISTS members (
                                       id BIGSERIAL PRIMARY KEY,
                                       family_id BIGINT NOT NULL,
                                       name VARCHAR(255) NOT NULL,
    relationship VARCHAR(100),
    birth_date DATE,
    email VARCHAR(255),
    phone VARCHAR(50),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (family_id) REFERENCES families(id) ON DELETE CASCADE
    );

-- Índices
CREATE INDEX IF NOT EXISTS idx_members_family_id ON members(family_id);
CREATE INDEX IF NOT EXISTS idx_families_name ON families(name);

-- Datos de prueba
INSERT INTO families (name, description)
VALUES ('Familia García', 'Familia principal para pruebas')
    ON CONFLICT DO NOTHING;

INSERT INTO members (family_id, name, relationship, birth_date, email, phone)
VALUES
    (1, 'Juan García', 'Padre', '1980-05-15', 'juan@example.com', '555-0101'),
    (1, 'María García', 'Madre', '1982-08-20', 'maria@example.com', '555-0102'),
    (1, 'Pedro García', 'Hijo', '2010-03-10', 'pedro@example.com', '555-0103')
    ON CONFLICT DO NOTHING;