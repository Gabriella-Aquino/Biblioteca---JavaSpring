package com.corporativos.Biblioteca.model;

import java.time.LocalDate;

import com.corporativos.Biblioteca.enums.Status;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Emprestimo {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private long id;
  private LocalDate dataEmprestimo;
  private LocalDate dataDevolucaoPrevista;
  private LocalDate dataDevolucaoEfetiva;
  private Status status;
  private Integer valorMulta;
  @ManyToOne
  private Usuario usuario;

  public long getId() {
    return id;
  }

  public void setId(long id) {
    this.id = id;
  }

  public LocalDate getDataEmprestimo() {
    return dataEmprestimo;
  }

  public void setDataEmprestimo(LocalDate dataEmprestimo) {
    this.dataEmprestimo = dataEmprestimo;
  }

  public LocalDate getDataDevolucaoPrevista() {
    return dataDevolucaoPrevista;
  }

  public void setDataDevolucaoPrevista(LocalDate dataDevolucaoPrevista) {
    this.dataDevolucaoPrevista = dataDevolucaoPrevista;
  }

  public LocalDate getDataDevolucaoEfetiva() {
    return dataDevolucaoEfetiva;
  }

  public void setDataDevolucaoEfetiva(LocalDate dataDevolucaoEfetiva) {
    this.dataDevolucaoEfetiva = dataDevolucaoEfetiva;
  }

  public Status getStatus() {
    return status;
  }

  public void setStatus(Status status) {
    this.status = status;
  }

  public Integer getValorMulta() {
    return valorMulta;
  }

  public void setValorMulta(Integer valorMulta) {
    this.valorMulta = valorMulta;
  }

  public Usuario getUsuario() {
    return usuario;
  }

  public void setUsuario(Usuario usuario) {
    this.usuario = usuario;
  }
}
