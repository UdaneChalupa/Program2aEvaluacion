CREATE DATABASE IF NOT EXISTS Academia;
USE Academia;

-- 1. Eliminar la tabla Matriculas (primero, por ser la tabla hija con las claves foráneas)
DROP TABLE IF EXISTS Matriculas;

-- 2. Eliminar la tabla Profesores
DROP TABLE IF EXISTS Profesores;

-- 3. Eliminar la tabla Cursos
DROP TABLE IF EXISTS Cursos;

-- 4. Eliminar la base de datos Academia
DROP DATABASE IF EXISTS Academia;

CREATE TABLE IF NOT EXISTS Cursos (
    CodigoC INT PRIMARY KEY,
    Nombre VARCHAR(50) NOT NULL,
    Precio DECIMAL(6, 2) NOT NULL DEFAULT 100.00,
    CHECK (Precio >= 50.00)
);

CREATE TABLE IF NOT EXISTS Profesores (
    CodigoP INT PRIMARY KEY,
    CodigoJefe INT,
    Nombre VARCHAR(50) NOT NULL,
    FOREIGN KEY (CodigoJefe) REFERENCES Profesores(CodigoP)
);

CREATE TABLE IF NOT EXISTS Matriculas (
    NMatricula INT PRIMARY KEY AUTO_INCREMENT,
    CodigoC INT NOT NULL,
    CodigoP INT NOT NULL,
    Fecha DATE NOT NULL DEFAULT (CURRENT_DATE),
    Duracion INT NOT NULL,
    Estado ENUM('Activa', 'Finalizada'),
    CHECK (Duracion BETWEEN 1 AND 24),
   CONSTRAINT  FOREIGN KEY (CodigoC) REFERENCES Cursos(CodigoC),
   CONSTRAINT  FOREIGN KEY (CodigoP) REFERENCES Profesores(CodigoP)
);
