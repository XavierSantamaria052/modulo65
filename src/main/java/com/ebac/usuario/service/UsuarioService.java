package com.ebac.usuario.service;

import java.util.List;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ebac.usuario.dto.UsuarioDTO;
import com.ebac.usuario.exception.EmailDuplicadoException;
import com.ebac.usuario.exception.UsuarioNotFoundException;
import com.ebac.usuario.model.Usuario;
import com.ebac.usuario.repository.UsuarioRepository;

@Service
@Transactional
public class UsuarioService {

    private static final Logger log = LoggerFactory.getLogger(UsuarioService.class);
    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public UsuarioDTO crearUsuario(UsuarioDTO dto) {
        log.info("[CREAR] Email: {}", dto.getEmail());
        if (usuarioRepository.existsByEmail(dto.getEmail())) {
            throw new EmailDuplicadoException(dto.getEmail());
        }
        Usuario guardado = usuarioRepository.save(new Usuario(dto.getNombre(), dto.getEmail()));
        log.info("[CREAR] OK id={}", guardado.getId());
        return toDTO(guardado);
    }

    @Transactional(readOnly = true)
    public UsuarioDTO obtenerUsuarioPorId(Long id) {
        log.debug("[BUSCAR] id={}", id);
        return toDTO(usuarioRepository.findById(id)
                .orElseThrow(() -> new UsuarioNotFoundException(id)));
    }

    @Transactional(readOnly = true)
    public List<UsuarioDTO> obtenerTodos() {
        return usuarioRepository.findAll().stream().map(this::toDTO).collect(Collectors.toList());
    }

    public UsuarioDTO actualizarUsuario(Long id, UsuarioDTO dto) {
        log.info("[ACTUALIZAR] id={}", id);
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new UsuarioNotFoundException(id));
        if (!usuario.getEmail().equals(dto.getEmail())
                && usuarioRepository.existsByEmail(dto.getEmail())) {
            throw new EmailDuplicadoException(dto.getEmail());
        }
        usuario.setNombre(dto.getNombre());
        usuario.setEmail(dto.getEmail());
        log.info("[ACTUALIZAR] OK {}", usuario);
        return toDTO(usuarioRepository.save(usuario));
    }

    public void eliminarUsuario(Long id) {
        log.info("[ELIMINAR] id={}", id);
        if (!usuarioRepository.existsById(id)) throw new UsuarioNotFoundException(id);
        usuarioRepository.deleteById(id);
        log.info("[ELIMINAR] OK id={}", id);
    }

    @Transactional(readOnly = true)
    public Usuario obtenerEntidadPorId(Long id) {
        return usuarioRepository.findById(id).orElse(null);
    }

    private UsuarioDTO toDTO(Usuario u) {
        return new UsuarioDTO(u.getId(), u.getNombre(), u.getEmail());
    }
}
