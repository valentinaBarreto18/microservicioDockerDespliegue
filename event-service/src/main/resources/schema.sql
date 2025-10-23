-- Tabla de Eventos
CREATE TABLE IF NOT EXISTS events (
                                      id BIGSERIAL PRIMARY KEY,
                                      family_id BIGINT NOT NULL,
                                      title VARCHAR(255) NOT NULL,
    description TEXT,
    event_date TIMESTAMP NOT NULL,
    location VARCHAR(255),
    event_type VARCHAR(50),
    is_reminder BOOLEAN DEFAULT FALSE,
    reminder_minutes_before INTEGER DEFAULT 30,
    is_completed BOOLEAN DEFAULT FALSE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
    );

-- Índices
CREATE INDEX IF NOT EXISTS idx_events_family_id ON events(family_id);
CREATE INDEX IF NOT EXISTS idx_events_date ON events(event_date);
CREATE INDEX IF NOT EXISTS idx_events_type ON events(event_type);
CREATE INDEX IF NOT EXISTS idx_events_reminder ON events(is_reminder);

-- Datos de prueba
INSERT INTO events (family_id, title, description, event_date, location, event_type, is_reminder, reminder_minutes_before)
VALUES
    (1, 'Cumpleaños de Pedro', 'Celebración del cumpleaños número 15', '2025-03-10 18:00:00', 'Casa familiar', 'BIRTHDAY', TRUE, 1440),
    (1, 'Consulta médica', 'Revisión anual de Juan', '2025-11-15 10:00:00', 'Hospital Central', 'MEDICAL', TRUE, 60),
    (1, 'Reunión familiar', 'Cena navideña', '2025-12-24 20:00:00', 'Casa de abuela', 'MEETING', TRUE, 120)
    ON CONFLICT DO NOTHING;