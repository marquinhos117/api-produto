package com.gestaoprodutos.services;

import com.gestaoprodutos.exceptions.ProdutoNaoEncontradoException;
import com.gestaoprodutos.model.Produto;
import com.gestaoprodutos.repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

//camada de servico responsavel pelas operacoes no banco
@Service
public class ProdutoService {

    //injecao do repositorio para acessar o banco
    @Autowired
    private ProdutoRepository produtoRepository;

    //busca um produto pelo id, lanca excecao se nao encontrar
    public Produto buscarPorId(Long id) {
        return produtoRepository.findById(id)
                .orElseThrow(() -> new ProdutoNaoEncontradoException("Produto com id " + id + " nao encontrado."));
    }

    //retorna todos os produtos do banco
    public List<Produto> buscarTodos() {
        return produtoRepository.findAll();
    }

    //salva um novo produto no banco
    public Produto criar(Produto produto) {
        return produtoRepository.save(produto);
    }

    //atualiza um produto existente no banco
    public Produto atualizar(Produto produto) {
        return produtoRepository.save(produto);
    }

    //remove um produto pelo id
    public void deletar(Long id) {
        produtoRepository.deleteById(id);
    }
}
