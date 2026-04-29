package com.ebac.usuario.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class TelefonoDTO {

    private Long id;

    @NotBlank(message = "El numero es obligatorio")
    private String numero;

    @NotNull(message = "El ID del usuario es obligatorio")
    private Long usuarioId;

    public TelefonoDTO() {}
    public TelefonoDTO(Long id, String numero, Long usuarioId) {
        this.id        = id;
        this.numero    = numero;
        this.usuarioId = usuarioId;
    }

    public Long getId()                  { return id; }
    public void setId(Long id)           { this.id = id; }
    public String getNumero()            { return numero; }
    public void setNumero(String numero) { this.numero = numero; }
    public Long getUsuarioId()           { return usuarioId; }
    public void setUsuarioId(Long uid)   { this.usuarioId = uid; }
}
