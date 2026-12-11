CREATE DATABASE IF NOT EXISTS rutapet_db
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;

USE rutapet_db;

DROP TABLE IF EXISTS traslado;
DROP TABLE IF EXISTS cliente;

CREATE TABLE cliente (
    rut VARCHAR(12) NOT NULL,
    nombre_completo VARCHAR(100) NOT NULL,
    telefono VARCHAR(9) NOT NULL,
    PRIMARY KEY (rut),
    CHECK (CHAR_LENGTH(telefono) = 9)
);

CREATE TABLE traslado (
    codigo VARCHAR(8) NOT NULL,
    tipo_traslado VARCHAR(15) NOT NULL,
    nombre_mascota VARCHAR(60) NOT NULL,
    especie VARCHAR(20) NOT NULL,
    peso_kg DECIMAL(5,2) NOT NULL,
    ciudad_destino VARCHAR(80) NOT NULL,
    estado VARCHAR(30) NOT NULL DEFAULT 'Pendiente de documentos',
    costo_total INT NOT NULL,
    tamano_jaula VARCHAR(20) NULL,
    horas_vuelo INT NULL,
    distancia_km INT NULL,
    tipo_vehiculo VARCHAR(30) NULL,
    rut_cliente VARCHAR(12) NOT NULL,
    PRIMARY KEY (codigo),
    FOREIGN KEY (rut_cliente) REFERENCES cliente(rut)
        ON UPDATE CASCADE
        ON DELETE RESTRICT,
    CHECK (tipo_traslado IN ('AEREO', 'TERRESTRE')),
    CHECK (especie IN ('Perro', 'Gato', 'Otro')),
    CHECK (peso_kg BETWEEN 1.00 AND 60.00),
    CHECK (estado IN ('Pendiente de documentos', 'Programado', 'En tránsito', 'Entregado')),
    CHECK (tamano_jaula IS NULL OR tamano_jaula IN ('Pequeña', 'Mediana', 'Grande')),
    CHECK (horas_vuelo IS NULL OR (horas_vuelo BETWEEN 1 AND 24)),
    CHECK (distancia_km IS NULL OR (distancia_km BETWEEN 10 AND 3000)),
    CHECK (tipo_vehiculo IS NULL OR tipo_vehiculo IN ('Van climatizada', 'Camioneta cerrada'))
);

INSERT INTO cliente (rut, nombre_completo, telefono) VALUES
('19.456.789-2', 'Camila Rojas Soto', '987654321'),
('18.234.567-K', 'Matías Paredes Vega', '912345678'),
('20.987.654-3', 'Valentina Muñoz Díaz', '955443322');

INSERT INTO traslado (
    codigo, tipo_traslado, nombre_mascota, especie, peso_kg, ciudad_destino,
    estado, costo_total, tamano_jaula, horas_vuelo, distancia_km, tipo_vehiculo, rut_cliente
) VALUES
('TRS-1001', 'AEREO', 'Luna', 'Gato', 4.50, 'Puerto Montt', 'Pendiente de documentos', 74000, 'Mediana', 3, NULL, NULL, '19.456.789-2'),
('TRS-1002', 'AEREO', 'Max', 'Perro', 28.00, 'Madrid', 'Programado', 107500, 'Grande', 10, NULL, NULL, '18.234.567-K'),
('TRS-1003', 'TERRESTRE', 'Toby', 'Perro', 12.30, 'Viña del Mar', 'En tránsito', 74000, NULL, NULL, 120, 'Van climatizada', '19.456.789-2'),
('TRS-1004', 'TERRESTRE', 'Milo', 'Otro', 2.10, 'Concepción', 'Entregado', 218000, NULL, NULL, 500, 'Camioneta cerrada', '20.987.654-3');
