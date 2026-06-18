CREATE DATABASE IF NOT EXISTS gestaoalunos2026;
USE gestaoalunos2026;

CREATE TABLE IF NOT EXISTS aluno (
id BIGINT NOT NULL AUTO_INCREMENT,
nome VARCHAR(255),
sobrenome VARCHAR(255),
endereco VARCHAR(255),
cpf VARCHAR(255),
numero_matricula VARCHAR(255),
curso VARCHAR(255),
periodo VARCHAR(255),
PRIMARY KEY (id)
);

INSERT INTO aluno (nome, sobrenome, endereco, cpf, numero_matricula, curso, periodo) VALUES
('Gabriel', 'Henrique', 'Porto Alegre 71', '111.111.111-11', '2026001', 'Sistemas de Informacao', '3'),
('Guilherme', 'dos Reis', 'Porto Alegre 72', '222.222.222-22', '2026002', 'Engenharia de Software', '2'),
('Ana', 'Clara', 'Porto Alegre 73', '333.333.333-33', '2026003', 'Ciencia da Computacao', '4');
