package com.corporativos.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.corporativos.Biblioteca.model.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
  Usuario findByNameContaining(String name);
}
