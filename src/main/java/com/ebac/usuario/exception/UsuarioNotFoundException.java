package com.ebac.usuario.exception;

public class UsuarioNotFoundException extends RuntimeException {

    private final Long idUsuario;

    public UsuarioNotFoundException(Long idUsuario) {
        super("Usuario no encontrado con ID: " + idUsuario);
        this.idUsuario = idUsuario;
    }

    public UsuarioNotFoundException(String mensaje) {
        super(mensaje);
        this.idUsuario = null;
    }

    public Long getIdUsuario() { return idUsuario; }
}
