-- ============================================================================
-- EP3 FORMA B — Logística EnvíoYa (Gestión de Envíos y Encomiendas)
-- Ejecutar conectado como: usuario_desarrollador
--   * Laboratorio Duoc: SID = ORCL (localhost:1521)
--   * Docker en casa  : Service Name = FREEPDB1 (localhost:1521)
-- ============================================================================

CREATE TABLE envios (
    id NUMBER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    tipo VARCHAR2(20) NOT NULL,                 -- 'NACIONAL' o 'INTERNACIONAL'
    destinatario VARCHAR2(100) NOT NULL,
    tarifa_base NUMBER(10) NOT NULL,
    peso_kg NUMBER(6) NOT NULL,
    -- Columnas exclusivas de NACIONAL (NULL si es INTERNACIONAL)
    distancia_km NUMBER(6),
    es_fragil CHAR(1),                          -- 'S' = Sí, 'N' = No
    -- Columnas exclusivas de INTERNACIONAL (NULL si es NACIONAL)
    dias_estimados NUMBER(3),
    impuesto_aduana NUMBER(10)
);

INSERT INTO envios (tipo, destinatario, tarifa_base, peso_kg, distancia_km, es_fragil)
VALUES ('NACIONAL', 'Sebastián Morales', 6500, 3, 420, 'S');

INSERT INTO envios (tipo, destinatario, tarifa_base, peso_kg, dias_estimados, impuesto_aduana)
VALUES ('INTERNACIONAL', 'Fernanda Castro', 28000, 5, 10, 14500);

INSERT INTO envios (tipo, destinatario, tarifa_base, peso_kg, distancia_km, es_fragil)
VALUES ('NACIONAL', 'Diego Paredes', 4900, 1, 120, 'N');

COMMIT;

-- Verificación rápida
SELECT * FROM envios ORDER BY id ASC;
