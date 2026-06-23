package com.gestaoprodutos.repository;

import com.gestaoprodutos.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

//repositorio do produto, o JpaRepository ja traz os metodos de CRUD prontos
@Repository
public interface ProdutoRepository extends JpaRepository<Produto, Long> {

}
