CREATE DATABASE IF NOT EXISTS brasileirao;
USE brasileirao;

CREATE TABLE IF NOT EXISTS time (
    id INT AUTO_INCREMENT PRIMARY KEY,
    tipo VARCHAR(20) NOT NULL,
    nome VARCHAR(100) NOT NULL,
    sigla CHAR(3) NOT NULL UNIQUE,
    cidade VARCHAR(100) NOT NULL,
    forca INT NOT NULL,
    qtd_titulos INT NULL,
    anos_serie_a INT NULL
);
