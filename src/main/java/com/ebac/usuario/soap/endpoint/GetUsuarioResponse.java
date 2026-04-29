package com.ebac.usuario.soap.endpoint;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "getUsuarioResponse", namespace = "http://ebac.com/usuario")
@XmlAccessorType(XmlAccessType.FIELD)
public class GetUsuarioResponse {

    @XmlElement(namespace = "http://ebac.com/usuario")
    private Long   id;
    @XmlElement(namespace = "http://ebac.com/usuario")
    private String nombre;
    @XmlElement(namespace = "http://ebac.com/usuario")
    private String email;
    @XmlElement(namespace = "http://ebac.com/usuario")
    private String mensaje;

    public Long getId()                  { return id; }
    public void setId(Long id)           { this.id = id; }
    public String getNombre()            { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getEmail()             { return email; }
    public void setEmail(String email)   { this.email = email; }
    public String getMensaje()           { return mensaje; }
    public void setMensaje(String msg)   { this.mensaje = msg; }
}