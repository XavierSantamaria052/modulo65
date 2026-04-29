package com.ebac.usuario.soap.endpoint;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "getUsuarioRequest", namespace = "http://ebac.com/usuario")
@XmlAccessorType(XmlAccessType.FIELD)
public class GetUsuarioRequest {

    @XmlElement(namespace = "http://ebac.com/usuario", required = true)
    private Long idUsuario;

    public Long getIdUsuario()               { return idUsuario; }
    public void setIdUsuario(Long idUsuario) { this.idUsuario = idUsuario; }
}