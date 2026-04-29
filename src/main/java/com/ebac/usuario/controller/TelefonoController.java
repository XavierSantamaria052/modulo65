package com.ebac.usuario.controller;

import com.ebac.usuario.dto.TelefonoDTO;
import com.ebac.usuario.service.TelefonoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/telefonos")
public class TelefonoController {

    private final TelefonoService telefonoService;

    public TelefonoController(TelefonoService telefonoService) {
        this.telefonoService = telefonoService;
    }

    @PostMapping
    public ResponseEntity<TelefonoDTO> crear(@Valid @RequestBody TelefonoDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(telefonoService.crearTelefono(dto));
    }

    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<List<TelefonoDTO>> listar(@PathVariable Long usuarioId) {
        return ResponseEntity.ok(telefonoService.obtenerPorUsuario(usuarioId));
    }
}
