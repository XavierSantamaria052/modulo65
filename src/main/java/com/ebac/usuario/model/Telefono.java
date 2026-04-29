package com.ebac.usuario.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "telefonos")
public class Telefono {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El numero es obligatorio")
    @Column(nullable = false)
    private String numero;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;

    public Telefono() {}
    public Telefono(String numero, Usuario usuario) {
        this.numero  = numero;
        this.usuario = usuario;
    }

    public Long getId()                      { return id; }
    public void setId(Long id)               { this.id = id; }
    public String getNumero()                { return numero; }
    public void setNumero(String numero)     { this.numero = numero; }
    public Usuario getUsuario()              { return usuario; }
    public void setUsuario(Usuario usuario)  { this.usuario = usuario; }
}