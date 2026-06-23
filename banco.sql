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

-- insere alguns produtos de exemplo
INSERT INTO produto (nome, descricao, preco, quantidade, peso, tamanho)
VALUES ('Camiseta Basica', 'Camiseta 100% algodao manga curta', 49.90, 100, 0.3, 'M');

INSERT INTO produto (nome, descricao, preco, quantidade, peso, tamanho)
VALUES ('Notebook Gamer', 'Notebook com placa de video dedicada 16GB RAM', 4500.00, 10, 2.5, 'Unico');

INSERT INTO produto (nome, descricao, preco, quantidade, peso, tamanho)
VALUES ('Mouse Sem Fio', 'Mouse wireless 2.4GHz com bateria recarregavel', 89.90, 50, 0.12, 'Unico');
