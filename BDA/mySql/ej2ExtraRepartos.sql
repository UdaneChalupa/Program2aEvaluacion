CREATE DATABASE IF NOT EXISTS Repartos;
USE Repartos;


CREATE TABLE IF NOT EXISTS Vehiculos (
    Matricula VARCHAR(10) PRIMARY KEY,
    Modelo VARCHAR(50) NOT NULL,
    Capacidad INT NOT NULL CHECK (Capacidad >= 100),
    Disponible ENUM('Si', 'No') DEFAULT 'Si'
);

CREATE TABLE IF NOT EXISTS Repartidores (
    CodigoR VARCHAR(20) PRIMARY KEY,
    CodigoJefe VARCHAR(20),
    Nombre VARCHAR(50) NOT NULL,
    Telefono VARCHAR(15),
    CONSTRAINT fk_repartidor_jefe FOREIGN KEY (CodigoJefe) REFERENCES Repartidores(CodigoR)
);

CREATE TABLE IF NOT EXISTS Entregas (
    NEntrega INT PRIMARY KEY AUTO_INCREMENT,
    Matricula VARCHAR(10),
    CodigoR VARCHAR(20),
    Fecha DATE DEFAULT (CURRENT_DATE),
    Destino VARCHAR(100) NOT NULL,
    Peso INT NOT NULL CHECK (Peso BETWEEN 1 AND 500),
    Entregada ENUM('Si', 'No'),
    CONSTRAINT fk_entrega_vehiculo FOREIGN KEY (Matricula) REFERENCES Vehiculos(Matricula),
    CONSTRAINT fk_entrega_repartidor FOREIGN KEY (CodigoR) REFERENCES Repartidores(CodigoR)
);
