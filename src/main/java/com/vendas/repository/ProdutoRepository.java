package com.vendas.repository;

import com.vendas.entity.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;
import java.util.List;

@Repository
public interface ProdutoRepository extends JpaRepository<Produto, Long> {
    Optional<Produto> findBySku(String sku);
    List<Produto> findByCategoria(String categoria);
    List<Produto> findByAtivo(boolean ativo);
}
