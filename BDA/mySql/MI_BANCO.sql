CREATE DATABASE IF NOT EXISTS MI_BANCO;


USE MI_BANCO;


CREATE TABLE IF NOT EXISTS BANCOS(
	cod_banco INT PRIMARY KEY, 
    nf_banco INT,
    nombre_banc varchar(20) , 
    dom_fiscal varchar(20) ,
    poblacion varchar(20) 
);

CREATE TABLE IF NOT EXISTS SUCURSALES(
	cod_banco INT, 
    cod_sucur varchar(20), 
    nombre_suc VARCHAR(20),
    direc_suc varchar(20)  , 
    loc_suc varchar(20) ,
    prov_suc varchar(20),
    		PRIMARY KEY(cod_banco,cod_sucur),


	FOREIGN KEY (cod_banco) REFERENCES BANCOS(cod_banco)	
);


CREATE TABLE IF NOT EXISTS CUENTAS(
	cod_banco INT, 
    cod_sucur varchar(20), 
    num_cta INT,
   fecha_alta date, 
   nombre_cta varchar(20),
   direc_cta varchar(20),
   pobla_cta varchar(20),
   saldo_debe int,
   saldo_haber int,
   		PRIMARY KEY(cod_banco,cod_sucur,num_cta),
	FOREIGN KEY (cod_banco, cod_sucur) REFERENCES SUCURSALES(cod_banco, cod_sucur)
);






CREATE TABLE IF NOT EXISTS MOVIMIENTOS(
	cod_banco INT, 
    cod_sucur varchar(20), 
		PRIMARY KEY(num_cta,cod_banco,fecha_mov ,tipo_mov),
    num_cta INT,
   fecha_mov date, 
   tipo_mov char,
   importe int,
   	FOREIGN KEY (cod_banco, cod_sucur) REFERENCES CUENTAS(cod_banco, cod_sucur)


);


INSERT INTO BANCOS VALUES
(1111, 122322223, 'BANCO DE ESPAÑA', 'GRAN VIA','MADRID'),
(1112, 222322223, 'BANCO DE GUADALAJARA', 'MAYOR','GUADALAJARA'),
(1113, 422322223, 'CAJA CM', 'RIO DULCE','TOLEDO');


INSERT INTO SUCURSALES VALUES
(1111, 5000, 'SUCURSAL 1 ', 'ANCHA 24 ','TOLEDO','TOLEDO'),
(1111, 5001, 'SUCURSAL 2', 'PILON 33','PASTRANA','GUADALAJARA'),
(1112, 6000, 'SUCURSAL 6000', 'MAYOR 55 ','ALCALA','ALCALA'),
(1113, 4000, 'SUCURSAL 4000', 'ERAS 77 ','ARANJUEZ','MADRID');


INSERT INTO CUENTAS VALUES
(1111, 5000, 123456789, '01-02-12','JUAN','TOLEDO','TOLEDO',200,400),
(1111, 5000, 123456788, '02-02-12','PEDRO','TOLEDO','TOLEDO',0,200),
(1111, 5001, 123456787, '31-10-11','ANA','GUADALAJARA','GUADALAJARA',198,NULL),
(1111, 5001, 123456786, '02-02-12','MANUEL','GUADALAJARA','GUADALAJARA',0,998);


INSERT INTO MOVIMIENTOS VALUES
(1111, 5000, 13456789, '08-02-12','l',1000),
(1111, 5000, 123456789, '07-02-12','l',2000),
(1111, 5001, 123456788, '06-02-12','R',100);


SELECT * FROM BANCOS;
SELECT * FROM SUCURSALES;
SELECT * FROM CUENTAS;
SELECT * FROM MOVIMIENTOS;	