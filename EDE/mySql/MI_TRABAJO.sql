CREATE DATABASE IF NOT EXISTS MI_TRABAJO;

USE MI_TRABAJO;


CREATE TABLE IF NOT EXISTS departamento(
	dept_no INTEGER(2)PRIMARY KEY ,
   dnombre VARCHAR(14),
   loc VARCHAR(14)
);

CREATE TABLE IF NOT EXISTS empleado(
	emp_no INTEGER(4)PRIMARY KEY,
    apellido VARCHAR(10),
    oficio VARCHAR(10),
    dir INTEGER(4),
    fecha_alt DATE,
    salario INTEGER(10),
   comision INTEGER(10),
   dept_no INTEGER(2) , 
   FOREIGN KEY (dept_no) REFERENCES departamento(dept_no)
);
	INSERT INTO departamento(dept_no,dnombre,loc) VALUES ("10","contavilidad","sevilla");
    INSERT INTO departamento(dept_no,dnombre,loc) VALUES ("20","investigacion","madrid");
    INSERT INTO departamento(dept_no,dnombre,loc) VALUES ("30","ventas","barcelona");
    INSERT INTO departamento(dept_no,dnombre,loc) VALUES ("40","produccion","bilbao");
    
   SELECT * FROM departamento;
  
INSERT INTO empleado (emp_no, apellido, oficio, dir, fecha_alt, salario, comision, dept_no)
VALUES
(7369, 'SANCHEZ', 'EMPLEADO', 7902, '1990-12-17', 1040, NULL, 20),
(7499, 'ARROYO', 'VENDEDOR', 7698, '1990-02-20', 1500, 390, 30),
(7521, 'SALA', 'VENDEDOR', 7698, '1991-02-22', 1625, 650, 30),
(7566, 'JIMENEZ', 'DIRECTOR', 7839, '1991-04-02', 2900, NULL, 20),
(7654, 'MARTIN', 'VENDEDOR', 7698, '1991-09-29', 1600, 1020, 30),
(7698, 'NEGRO', 'DIRECTOR', 7839, '1991-05-01', 3005, NULL, 30),
(7782, 'CEREZO', 'DIRECTOR', 7839, '1991-06-09', 2885, NULL, 10),
(7788, 'GIL', 'ANALISTA', 7566, '1991-11-09', 3000, NULL, 20),
(7839, 'REY', 'PRESIDENTE', NULL, '1991-11-17', 4100, NULL, 10),
(7844, 'TOVAR', 'VENDEDOR', 7698, '1991-09-08', 1350, 0, 30),
(7876, 'ALONSO', 'EMPLEADO', 7788, '1991-09-23', 1430, NULL, 20),
(7900, 'JIMENO', 'EMPLEADO', 7698, '1991-12-03', 1335, NULL, 30),
(7902, 'FERNANDEZ', 'ANALISTA', 7566, '1991-12-03', 3000, NULL, 20),
(7934, 'MUÑOZ', 'EMPLEADO', 7782, '1992-01-23', 1690, NULL, 10);   SELECT * FROM empleado;
