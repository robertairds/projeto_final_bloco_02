package com.generation.farmacia.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.generation.farmacia.model.Categoria;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
    
    // Método personalizado para buscar por parte da descrição (Ex: "Med")
    public List<Categoria> findAllByDescricaoContainingIgnoreCase(String descricao);
}