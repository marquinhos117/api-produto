package com.gestaoprodutos.model;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.Objects;

//entidade mapeada para a tabela 'produto' no banco de dados
@Entity
@Table(name = "produto")
public class Produto implements Serializable {

    private static final long serialVersionUID = 1L;

    //id gerado automaticamente pelo banco
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private String descricao;
    private Double preco;
    private Integer quantidade;
    private Double peso;
    private String tamanho;

    //construtor padrao obrigatorio para o JPA
    public Produto() {}

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Double getPreco() {
        return preco;
    }

    public void setPreco(Double preco) {
        this.preco = preco;
    }

    public Integer getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(Integer quantidade) {
        this.quantidade = quantidade;
    }

    public Double getPeso() {
        return peso;
    }

    public void setPeso(Double peso) {
        this.peso = peso;
    }

    public String getTamanho() {
        return tamanho;
    }

    public void setTamanho(String tamanho) {
        this.tamanho = tamanho;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Produto produto = (Produto) o;
        return Objects.equals(id, produto.id) &&
               Objects.equals(nome, produto.nome) &&
               Objects.equals(descricao, produto.descricao) &&
               Objects.equals(preco, produto.preco) &&
               Objects.equals(quantidade, produto.quantidade) &&
               Objects.equals(peso, produto.peso) &&
               Objects.equals(tamanho, produto.tamanho);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, nome, descricao, preco, quantidade, peso, tamanho);
    }
}
