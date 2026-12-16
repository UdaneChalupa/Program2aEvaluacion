USE Academia;

-- 1. En la tabla Cursos, modificar el campo Precio para que sea de tipo entero
ALTER TABLE Cursos 
MODIFY Precio INT NOT NULL DEFAULT 100;

-- 2. En la tabla Profesores, añadir el campo Departamento con valores restringidos
ALTER TABLE Profesores 
ADD Departamento ENUM('Idiomas', 'Administracion', 'Direccion');

-- 3. En la tabla Matriculas, modificar el campo Duracion a SMALLINT UNSIGNED
ALTER TABLE Matriculas 
MODIFY Duracion SMALLINT UNSIGNED NOT NULL;

-- 4. En la tabla Matriculas, modificar el campo Estado a VARCHAR(20) y obligatorio
ALTER TABLE Matriculas 
MODIFY Estado VARCHAR(20) NOT NULL;

-- 5. Añadir a la tabla Cursos el campo Activo ('Si'/'No') con valor por defecto 'Si'
ALTER TABLE Cursos 
ADD Activo ENUM('Si', 'No') DEFAULT 'Si';
