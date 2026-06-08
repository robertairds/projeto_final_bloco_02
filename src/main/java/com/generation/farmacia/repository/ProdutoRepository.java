package com.generation.farmacia.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.generation.farmacia.model.Produto;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
    
    // Método para buscar produtos por parte do nome ex: "dipirona"
    public List<Produto> findAllByNomeContainingIgnoreCase(String nome);
}