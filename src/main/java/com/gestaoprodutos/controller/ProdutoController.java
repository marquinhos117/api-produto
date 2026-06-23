package com.gestaoprodutos.controller;

import com.gestaoprodutos.model.Produto;
import com.gestaoprodutos.services.ProdutoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

//controller com os endpoints REST de CRUD para produto
@RestController
@RequestMapping("/produto")
public class ProdutoController {

    //injecao de dependencia do service
    @Autowired
    private ProdutoService produtoService;

    //GET /produto/{id} - busca um produto pelo id
    @GetMapping("/{id}")
    public Produto buscarPorId(@PathVariable Long id) {
        return produtoService.buscarPorId(id);
    }

    //GET /produto - retorna todos os produtos
    @GetMapping
    public List<Produto> buscarTodos() {
        return produtoService.buscarTodos();
    }

    //POST /produto - cria um novo produto
    @PostMapping(
        consumes = MediaType.APPLICATION_JSON_VALUE,
        produces = MediaType.APPLICATION_JSON_VALUE
    )
    public Produto criar(@RequestBody Produto produto) {
        return produtoService.criar(produto);
    }

    //PUT /produto - atualiza um produto existente
    @PutMapping(
        consumes = MediaType.APPLICATION_JSON_VALUE,
        produces = MediaType.APPLICATION_JSON_VALUE
    )
    public Produto atualizar(@RequestBody Produto produto) {
        return produtoService.atualizar(produto);
    }

    //DELETE /produto/{id} - remove um produto pelo id
    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        produtoService.deletar(id);
    }
}
