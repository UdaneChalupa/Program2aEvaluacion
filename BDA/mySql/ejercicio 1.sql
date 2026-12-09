
CREATE DATABASE IF NOT EXISTS recaudacion;

USE recaudacion;

CREATE TABLE IF NOT EXISTS Vehiculo (
    matricula VARCHAR(7) PRIMARY KEY,
    marcaModelo VARCHAR(50),
    impuesto DECIMAL(6,2) NOT NULL DEFAULT 50.00,
    CHECK (impuesto >= 10.00)
);

CREATE TABLE IF NOT EXISTS Guardia (
    codigoG VARCHAR(5) PRIMARY KEY,
    codigojefe VARCHAR(5),
    nombre VARCHAR(50),
    FOREIGN KEY (codigojefe) REFERENCES Guardia(codigoG)
);

CREATE TABLE IF NOT EXISTS Multas (
    Nmulta INT PRIMARY KEY,
    codigoG VARCHAR(5),
    matricula VARCHAR(7),
    fecha DATE,
    lugar VARCHAR(100),
    descripcion VARCHAR(50),
    importe DECIMAL(6,2),
    CHECK (importe BETWEEN 15.00 AND 600.00),
    pagada ENUM('si', 'no')NOT NULL,
    FOREIGN KEY (codigoG) REFERENCES Guardia(codigoG),
    FOREIGN KEY (matricula) REFERENCES Vehiculo(matricula)
);
