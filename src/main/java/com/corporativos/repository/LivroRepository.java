package com.corporativos.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.corporativos.Biblioteca.model.Categoria;
import com.corporativos.Biblioteca.model.Livro;

public interface LivroRepository extends JpaRepository<Livro, Long> {
  List<Livro> findAllByQuantidadeDisponivelGreaterThan(int quant);

  List<Livro> findAllByOrderTitleAsc();

  List<Livro> findByCategoria(String categoria);

  List<Livro> findAllByAutoresNomeOrderByAnoPublicacaoDesc(String nomeAutor);

  public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
    @Query("""
        SELECT categ.id, categ.name, COUNT(l)
        FROM Livro
        GROUP BY categ.id, categ.nome
        ORDER BY COUNT(l) DESC
        """)
    List<Object[]> NumeroLivrosPorCategoria();
  }
}
