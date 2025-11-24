package com.example.livros.controller;

import com.example.livros.model.Livro;
import com.example.livros.repository.LivroRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/livros")
@CrossOrigin(origins = "*")
public class LivroController {
    
    @Autowired
    private LivroRepository livroRepository;
    
    // POST /livros - Salvar um novo livro
    @PostMapping
    public ResponseEntity<Livro> criarLivro(@Valid @RequestBody Livro livro) {
        try {
            Livro novoLivro = livroRepository.save(livro);
            return new ResponseEntity<>(novoLivro, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    
    // GET /livros - Listar todos os livros
    @GetMapping
    public ResponseEntity<List<Livro>> listarTodosLivros() {
        try {
            List<Livro> livros = livroRepository.findAll();
            if (livros.isEmpty()) {
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            }
            return new ResponseEntity<>(livros, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    
    // GET /livros/{id} - Buscar um livro por ID
    @GetMapping("/{id}")
    public ResponseEntity<Livro> buscarLivroPorId(@PathVariable("id") Long id) {
        try {
            Optional<Livro> livro = livroRepository.findById(id);
            if (livro.isPresent()) {
                return new ResponseEntity<>(livro.get(), HttpStatus.OK);
            } else {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    
    // PUT /livros/{id} - Atualizar as informações de um livro existente
    @PutMapping("/{id}")
    public ResponseEntity<Livro> atualizarLivro(@PathVariable("id") Long id, @Valid @RequestBody Livro livro) {
        try {
            Optional<Livro> livroExistente = livroRepository.findById(id);
            if (livroExistente.isPresent()) {
                Livro livroAtualizado = livroExistente.get();
                livroAtualizado.setTitulo(livro.getTitulo());
                livroAtualizado.setAutor(livro.getAutor());
                livroAtualizado.setCodigoIsbn(livro.getCodigoIsbn());
                livroAtualizado.setPreco(livro.getPreco());
                livroAtualizado.setAnoPublicacao(livro.getAnoPublicacao());
                
                Livro livroSalvo = livroRepository.save(livroAtualizado);
                return new ResponseEntity<>(livroSalvo, HttpStatus.OK);
            } else {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    
    // DELETE /livros/{id} - Excluir um livro
    @DeleteMapping("/{id}")
    public ResponseEntity<HttpStatus> excluirLivro(@PathVariable("id") Long id) {
        try {
            Optional<Livro> livro = livroRepository.findById(id);
            if (livro.isPresent()) {
                livroRepository.deleteById(id);
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            } else {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}