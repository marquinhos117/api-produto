# Gestão de Produtos

## O que é

Essa aplicação é uma API REST feita com Spring Boot pra gerenciar produtos. Ela permite cadastrar, buscar, atualizar e deletar produtos com os dados salvos no MySQL. Foi desenvolvida seguindo o padrão MVC com as camadas separadas entre model, repository, service, controller e tratamento de exceções.

## O que foi usado

Java 21, Spring Boot 3.3.0, Spring Web, Spring Data JPA, MySQL com XAMPP e Maven pra rodar o projeto.

## Estrutura de pastas

```
gestao-produtos/
├── banco.sql
├── pom.xml
└── src/main/java/com/gestaoprodutos/
    ├── GestaoProdutosApplication.java
    ├── model/
    │   └── Produto.java
    ├── repository/
    │   └── ProdutoRepository.java
    ├── services/
    │   └── ProdutoService.java
    ├── controller/
    │   └── ProdutoController.java
    ├── exceptions/
    │   ├── ExceptionResponse.java
    │   └── ProdutoNaoEncontradoException.java
    └── handle/
        └── CustomExceptionHandler.java
```

## A entidade Produto

A classe `Produto` tem os atributos id, nome, descricao, preco, quantidade, peso e tamanho. Ela é mapeada pra tabela produto no banco usando as anotações do JPA.

## Os endpoints

A API tem cinco endpoints: GET /produto pra listar tudo, GET /produto/{id} pra buscar um por id, POST /produto pra criar, PUT /produto pra atualizar e DELETE /produto/{id} pra deletar.

## Como rodar

Abre o XAMPP Control Panel e clica em Start no MySQL. Depois abre o HeidiSQL e executa o arquivo banco.sql que está na raiz do projeto, ele cria o banco, a tabela e já insere três produtos de exemplo. Se precisar, ajusta a senha do MySQL no application.properties. Depois é só rodar com o comando abaixo:

```powershell
mvnd spring-boot:run
```

A API sobe na porta 8070.

## Como foi testado

Os testes foram feitos no navegador pra os métodos GET e no Insomnia pra os métodos POST, PUT e DELETE que precisam enviar JSON no corpo.

Primeiro acessei `http://localhost:8070/produto` e a API retornou os três produtos que foram inseridos pelo script SQL, confirmando que a conexão com o banco estava funcionando.

Depois acessei `http://localhost:8070/produto/1` e recebeu os dados do produto Camiseta Basica corretamente.

Pra testar o erro, acessei `http://localhost:8070/produto/999` que não existe no banco. A aplicação retornou 404 com esse JSON:

```json
{
  "timestamp": "2026-06-22T21:20:00.000+00:00",
  "message": "Produto com id 999 nao encontrado.",
  "detail": "uri=/produto/999"
}
```

Isso confirmou que o tratamento de exceções está funcionando.

Pra criar um produto enviei um POST com o corpo abaixo e a API retornou o produto com o id gerado pelo banco. Confirmei no HeidiSQL que o registro apareceu na tabela.

```json
{
  "nome": "Tenis Esportivo",
  "descricao": "Tenis leve para corrida",
  "preco": 299.90,
  "quantidade": 30,
  "peso": 0.8,
  "tamanho": "42"
}
```

Pra atualizar enviei um PUT com o mesmo produto mas com o preco alterado pra 249.90. A API retornou o produto atualizado e o HeidiSQL confirmou a mudança na tabela.

Por último enviei um DELETE pra `/produto/4`. A API retornou 200 sem corpo e consultando no HeidiSQL o registro tinha sido removido.

Todos os cenários funcionaram como esperado.
