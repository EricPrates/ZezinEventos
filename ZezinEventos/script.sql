CREATE DATABASE IF NOT EXISTS `zezineventos`;
USE `zezineventos`;


DROP TABLE IF EXISTS `avaliacoes`;
DROP TABLE IF EXISTS `evento_participante`;
DROP TABLE IF EXISTS `evento_atracao`;
DROP TABLE IF EXISTS `evento`;
DROP TABLE IF EXISTS `administrador`;
DROP TABLE IF EXISTS `atracao`;
DROP TABLE IF EXISTS `participante`;


CREATE TABLE `participante` (
  `idParticipante` int NOT NULL AUTO_INCREMENT,
  `nome` varchar(45) NOT NULL,
  `login` varchar(45) NOT NULL,
  `senha` varchar(255) NOT NULL,
  PRIMARY KEY (`idParticipante`),
  UNIQUE KEY `login_UNIQUE` (`login`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4;

CREATE TABLE `administrador` (
  `idAdministrador` int NOT NULL AUTO_INCREMENT,
  `nome` varchar(45) NOT NULL,
  `login` varchar(45) NOT NULL,
  `senha` varchar(255) NOT NULL,
  PRIMARY KEY (`idAdministrador`),
  UNIQUE KEY `login_UNIQUE` (`login`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4;

CREATE TABLE `atracao` (
  `idAtracao` int NOT NULL AUTO_INCREMENT,
  `nome` varchar(45) NOT NULL,
  `login` varchar(45) NOT NULL,
  `senha` varchar(255) NOT NULL,
  `ETipoAtracao` enum('PALESTRANTE','MUSICO','GRUPO','STUNDUP') DEFAULT NULL,
  `preco` double DEFAULT NULL,
  PRIMARY KEY (`idAtracao`),
  UNIQUE KEY `login_UNIQUE` (`login`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4;

CREATE TABLE `evento` (
  `idEvento` int NOT NULL AUTO_INCREMENT,
  `tipoEvento` enum('PALESTRA','CURSO','OFICINA','FEIRA','SHOW') DEFAULT NULL,
  `nome` varchar(45) NOT NULL,
  `ELocal` enum('PALCOM','PRACACITICA','PEC','TEATROCENTRAL','CULTUAL','MUSIKA','TERRACO','DANCE') DEFAULT NULL,
  `dataHora` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  `vagas` int DEFAULT NULL,
  `idAdministrador` int DEFAULT NULL,
  PRIMARY KEY (`idEvento`),
  CONSTRAINT `fk_evento_administrador` FOREIGN KEY (`idAdministrador`) 
    REFERENCES `administrador` (`idAdministrador`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4;


CREATE TABLE `evento_participante` (
  `idEvento` int NOT NULL,
  `idParticipante` int NOT NULL,
  PRIMARY KEY (`idEvento`,`idParticipante`),
  CONSTRAINT `fk_evento_participante_evento` FOREIGN KEY (`idEvento`) 
    REFERENCES `evento` (`idEvento`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `fk_evento_participante_part` FOREIGN KEY (`idParticipante`) 
    REFERENCES `participante` (`idParticipante`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE `evento_atracao` (
  `idEvento` int NOT NULL,
  `idAtracao` int NOT NULL,
  PRIMARY KEY (`idEvento`,`idAtracao`),
  CONSTRAINT `fk_evento_atracao_evento` FOREIGN KEY (`idEvento`) 
    REFERENCES `evento` (`idEvento`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `fk_evento_atracao_atracao` FOREIGN KEY (`idAtracao`) 
    REFERENCES `atracao` (`idAtracao`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE `avaliacoes` (
  `idParticipante` int NOT NULL,
  `idEvento` int NOT NULL,
  `nota` int DEFAULT NULL CHECK (`nota` between 1 and 5),
  PRIMARY KEY (`idParticipante`,`idEvento`),
  CONSTRAINT `fk_avaliacoes_participante` FOREIGN KEY (`idParticipante`) 
    REFERENCES `participante` (`idParticipante`),
  CONSTRAINT `fk_avaliacoes_evento` FOREIGN KEY (`idEvento`) 
    REFERENCES `evento` (`idEvento`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

START TRANSACTION;

INSERT INTO `administrador` (`nome`, `login`, `senha`) 
VALUES ('Admin Principal', 'admin1', 'senhaAdmin123');


INSERT INTO `participante` (`nome`, `login`, `senha`) 
VALUES ('João Silva', 'joao.silva', 'senhaJoao123');


INSERT INTO `atracao` (`nome`, `login`, `senha`, `ETipoAtracao`, `preco`) 
VALUES ('Banda Rock', 'bandarock', 'senhaBanda', 'GRUPO', 5000.00);


INSERT INTO `evento` (`nome`, `tipoEvento`, `ELocal`, `vagas`, `idAdministrador`) 
VALUES ('Festival de Verão', 'SHOW', 'MUSIKA', 500, 1);

INSERT INTO `evento_participante` VALUES (@evento_id, @participante_id);
INSERT INTO `evento_atracao` VALUES (@evento_id, @atracao_id);
INSERT INTO `avaliacoes` VALUES (@participante_id, @evento_id, 5);

SELECT * FROM administrador;
SELECT * FROM participante;
SELECT * FROM atracao;
SELECT * FROM evento;
SELECT * FROM evento_participante;
SELECT * FROM evento_atracao;
SELECT * FROM avaliacoes;

commit;