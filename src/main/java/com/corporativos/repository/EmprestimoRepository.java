package com.corporativos.repository;

import java.io.ObjectInputFilter.Status;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.corporativos.Biblioteca.model.Emprestimo;

public interface EmprestimoRepository extends JpaRepository<Emprestimo, Long> {
  @Query("""
      SELECT emprestimo
      FROM Emprestimo emprestimo
      JOIN FETCH emprestimo.usuario usuario
      JOIN FETCH emprestimo.livros livro
      WHERE usuario.id = :usuarioId
      AND emprestimo.status = :status
      """)
  List<Emprestimo> buscarEmprestimosAtivosComLivros(
      @Param("usuarioId") Long usuarioId,
      @Param("status") Status status);

  @Query("""
      SELECT emp FROM Emprestimo emp
      JOIN FETCH emp.usuario usuario
      JOIN FETCH emp.livro livro
      WHERE emp.dataDevolucaoPrevista < CURRENT_DATE
        AND emp.status = 'ATIVO'
      """)
  List<Emprestimo> BuscarEmprestimosAtrasados();
}
