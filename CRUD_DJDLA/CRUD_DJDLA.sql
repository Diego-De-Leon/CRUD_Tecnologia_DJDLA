-- Creamos base de datos Sistema - DJDLA
CREATE DATABASE Sistema;
-- La utilizamos - DJDLA
USE Sistema;

-- Creamos la tabla de empleados - DJDLA
CREATE TABLE Empleados(
ID INT PRIMARY KEY AUTO_INCREMENT NOT NULL,
Nombre VARCHAR(50),
Correo VARCHAR(60)
);

-- Pruebas y modificaciones realizadas - DJDLA
SELECT * FROM Empleados;

INSERT INTO Empleados(Nombre, Correo) 
VALUES("Diego", "diego@gmail.com");
