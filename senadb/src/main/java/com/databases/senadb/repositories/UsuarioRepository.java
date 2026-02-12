package com.databases.senadb.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.databases.senadb.models.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

}
