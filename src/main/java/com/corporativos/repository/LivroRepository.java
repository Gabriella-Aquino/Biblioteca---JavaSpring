package com.corporativos.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.corporativos.Biblioteca.model.Livro;

public interface LivroRepository extends JpaRepository<Livro, Long> {
  List<Livro> findAllByQuantidadeDisponivelGreaterThan(int quant);
  List<Livro> findAllByOrderTitleAsc();
  List<Livro> findByCategoria(String categoria);
}
