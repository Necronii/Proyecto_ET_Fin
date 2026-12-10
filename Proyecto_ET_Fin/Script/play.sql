DROP DATABASE IF EXISTS playstation_db;
CREATE DATABASE playstation_db CHARACTER SET utf8mb4 COLLATE utf8mb4_spanish_ci;
USE playstation_db;


CREATE TABLE tipo_dispositivo (
    id_tipo      INT          NOT NULL,
    descripcion  VARCHAR(30)  NOT NULL,
    CONSTRAINT pk_tipo_dispositivo PRIMARY KEY (id_tipo),
    CONSTRAINT uq_tipo_dispositivo_descripcion UNIQUE (descripcion)
);


CREATE TABLE dispositivo_playstation (
    id                INT          NOT NULL AUTO_INCREMENT,
    id_tipo           INT          NOT NULL,
    nombre_modelo     VARCHAR(60)  NOT NULL,
    cliente           VARCHAR(60)  NOT NULL,
    anio_fabricacion  INT          NOT NULL,
    edicion           VARCHAR(50)  NULL,
    capacidad_tb      INT          NULL,
    lector_disco      BOOLEAN      NULL,
    garantia_activa   BOOLEAN      NULL,
    tipo_conexion     VARCHAR(50)  NULL,
    edicion_pro       BOOLEAN      NULL,
    CONSTRAINT pk_dispositivo_playstation PRIMARY KEY (id),
    CONSTRAINT fk_dispositivo_tipo FOREIGN KEY (id_tipo) REFERENCES tipo_dispositivo (id_tipo),
    CONSTRAINT ck_dispositivo_anio CHECK (anio_fabricacion BETWEEN 2013 AND 2026),
    CONSTRAINT ck_consola_capacidad CHECK (capacidad_tb IS NULL OR (capacidad_tb BETWEEN 1 AND 4))
);


INSERT INTO tipo_dispositivo (id_tipo, descripcion) VALUES (1, 'Consola PlayStation');
INSERT INTO tipo_dispositivo (id_tipo, descripcion) VALUES (2, 'Control PlayStation');