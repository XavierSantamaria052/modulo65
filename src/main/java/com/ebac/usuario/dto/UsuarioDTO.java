package com.ebac.usuario.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class UsuarioDTO {

    private Long id;

    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;

    @NotBlank(message = "El email es obligatorio")
    @Email(message = "El email no tiene formato valido")
    private String email;

    public UsuarioDTO() {}
    public UsuarioDTO(Long id, String nombre, String email) {
        this.id     = id;
        this.nombre = nombre;
        this.email  = email;
    }

    public Long getId()                  { return id; }
    public void setId(Long id)           { this.id = id; }
    public String getNombre()            { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getEmail()             { return email; }
    public void setEmail(String email)   { this.email = email; }
}
