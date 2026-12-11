DROP DATABASE IF EXISTS transmutaciones_amestris;
CREATE DATABASE transmutaciones_amestris CHARACTER SET utf8mb4 COLLATE utf8mb4_spanish_ci;
USE transmutaciones_amestris;

CREATE TABLE tipo_transmutacion (
    id_tipo             INT                 NOT NULL,
    descripcion         VARCHAR(30)         NOT NULL,
    CONSTRAINT pk_tipo_transmutacion PRIMARY KEY (id_tipo),
    CONSTRAINT uq_tipo_transmutacion_descripcion UNIQUE (descripcion)
);

CREATE TABLE alquimista (
    codigo_alquimista       VARCHAR(20)         NOT NULL,
    nombre_completo         VARCHAR (100)       NOT NULL,
    rango                   VARCHAR (20)        NOT NULL,
    CONSTRAINT pk_alquimista PRIMARY KEY (codigo_alquimista),
    CONSTRAINT ck_alquimista_rango CHECK ( rango IN ('Estatal', 'Investigador', 'Aprendiz'))
);

-- Transmutaciones registradas.
-- nombre_transmutacion, masa_materia_prima, estado_fisico y cambia_estado se usan solo para TransmutacionMaterial.
-- complejidad_circulo y materialidad_circulo se usan solo para GrabadoCirculo.

CREATE TABLE transmutacion (
    codigo_operacion        VARCHAR(50)         NOT NULL,
    id_tipo                 INT                 NOT NULL,
    codigo_alquimista       VARCHAR(20)         NOT NULL,
    ubicacion               VARCHAR(50)         NOT NULL,
    factor_estabilidad      DECIMAL(4,1)        NOT NULL,
    proceso                 VARCHAR(30)         NOT NULL DEFAULT 'Solicitada',
    nombre_transmutacion    VARCHAR(50)         NULL,
    masa_materia_prima      DECIMAL(5,1)        NULL,
    estado_fisico           VARCHAR(20)         NULL,
    cambia_estado           BOOLEAN             NULL,
    complejidad_circulo     INT                 NULL,
    materialidad_circulo    VARCHAR(50)         NULL,
    CONSTRAINT pk_transmutacion PRIMARY KEY (codigo_operacion),
    CONSTRAINT fk_transmutacion_tipo FOREIGN KEY (id_tipo) REFERENCES tipo_transmutacion (id_tipo),
    CONSTRAINT fk_transmutacion_alquimista FOREIGN KEY (codigo_alquimista) REFERENCES alquimista(codigo_alquimista),
    CONSTRAINT ck_transmutacion_ubicacion CHECK ( ubicacion IN ('Central', 'Resembool', 'Liore', 'Briggs') ),
    CONSTRAINT ck_transmutacion_estabilidad CHECK ( factor_estabilidad BETWEEN 1.0 AND 100.0),
    CONSTRAINT ck_transmutacion_proceso CHECK ( proceso IN ('Solicitada', 'En_Proceso', 'Completada', 'Anulada')),
    CONSTRAINT ck_transmutacion_masa CHECK ( masa_materia_prima BETWEEN 1 AND 500),
    CONSTRAINT ck_transmutacion_estado CHECK ( estado_fisico IN ('Solido', 'Liquido', 'Gaseoso') ),
    CONSTRAINT ck_grabado_complejidad CHECK ( complejidad_circulo BETWEEN 1 AND 10),
    CONSTRAINT ck_grabado_materialidad CHECK ( materialidad_circulo IN ('Tiza', 'Metal', 'Tinta'))
);

INSERT INTO tipo_transmutacion (id_tipo, descripcion) VALUES (1, 'TransmutacionMaterial');
INSERT INTO tipo_transmutacion (id_tipo, descripcion) VALUES (2, 'GrabadoCirculo');