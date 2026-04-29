package com.ebac.usuario.service;

import java.util.List;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ebac.usuario.dto.TelefonoDTO;
import com.ebac.usuario.exception.UsuarioNotFoundException;
import com.ebac.usuario.model.Telefono;
import com.ebac.usuario.model.Usuario;
import com.ebac.usuario.repository.TelefonoRepository;
import com.ebac.usuario.repository.UsuarioRepository;

@Service
@Transactional
public class TelefonoService {

    private static final Logger log = LoggerFactory.getLogger(TelefonoService.class);
    private final TelefonoRepository telefonoRepository;
    private final UsuarioRepository  usuarioRepository;

    public TelefonoService(TelefonoRepository telefonoRepository,
                            UsuarioRepository usuarioRepository) {
        this.telefonoRepository = telefonoRepository;
        this.usuarioRepository  = usuarioRepository;
    }

    public TelefonoDTO crearTelefono(TelefonoDTO dto) {
        log.info("[CREAR TELEFONO] usuarioId={}", dto.getUsuarioId());
        Usuario usuario = usuarioRepository.findById(dto.getUsuarioId())
                .orElseThrow(() -> new UsuarioNotFoundException(dto.getUsuarioId()));
        Telefono guardado = telefonoRepository.save(new Telefono(dto.getNumero(), usuario));
        log.info("[CREAR TELEFONO] OK id={}", guardado.getId());
        return toDTO(guardado);
    }

    @Transactional(readOnly = true)
    public List<TelefonoDTO> obtenerPorUsuario(Long usuarioId) {
        if (!usuarioRepository.existsById(usuarioId)) throw new UsuarioNotFoundException(usuarioId);
        return telefonoRepository.findByUsuarioId(usuarioId)
                .stream().map(this::toDTO).collect(Collectors.toList());
    }

    private TelefonoDTO toDTO(Telefono t) {
        return new TelefonoDTO(t.getId(), t.getNumero(), t.getUsuario().getId());
    }
}
