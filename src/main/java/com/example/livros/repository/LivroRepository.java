package com.example.livros.repository;

import com.example.livros.model.Livro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LivroRepository extends JpaRepository<Livro, Long> {
    // Métodos de busca customizados podem ser adicionados aqui se necessário
    // Por exemplo:
    // List<Livro> findByAutor(String autor);
    // List<Livro> findByTituloContaining(String titulo);
}