package com.ebac.usuario.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ebac.usuario.model.Telefono;

@Repository
public interface TelefonoRepository extends JpaRepository<Telefono, Long> {
    List<Telefono> findByUsuarioId(Long usuarioId);
    void deleteByUsuarioId(Long usuarioId);
}
