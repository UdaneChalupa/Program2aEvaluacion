USE Repartos;

-- 1. En la tabla Vehiculos, modificar el campo Capacidad para que sea de tipo entero
ALTER TABLE Vehiculos 
MODIFY Capacidad INT NOT NULL;

-- 2. En la tabla Repartidores, añadir el campo Zona (alfanumérico, obligatorio, máx. 30 caracteres)
ALTER TABLE Repartidores 
ADD Zona VARCHAR(30) NOT NULL;

-- 3. En la tabla Entregas, modificar el campo Peso para que sea de tipo DECIMAL(7,2)
ALTER TABLE Entregas 
MODIFY Peso DECIMAL(7, 2) NOT NULL;

-- 4. En la tabla Entregas, modificar el campo Destino (máx. 100 caracteres y obligatorio)
ALTER TABLE Entregas 
MODIFY Destino VARCHAR(100) NOT NULL;

-- 5. En la tabla Entregas, añadir el campo Urgente que solo admita 'Si' y 'No'
ALTER TABLE Entregas 
ADD Urgente ENUM('Si', 'No');
