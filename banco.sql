-- cria o banco se nao existir
CREATE DATABASE IF NOT EXISTS gestaoprodutos;

USE gestaoprodutos;

-- cria a tabela de produtos
CREATE TABLE IF NOT EXISTS produto (
    id         BIGINT         NOT NULL AUTO_INCREMENT,
    nome       VARCHAR(100)   NOT NULL,
    descricao  VARCHAR(255),
    preco      DOUBLE         NOT NULL,
    quantidade INT            NOT NULL,
    peso       DOUBLE,
    tamanho    VARCHAR(50),
    PRIMARY KEY (id)
);
