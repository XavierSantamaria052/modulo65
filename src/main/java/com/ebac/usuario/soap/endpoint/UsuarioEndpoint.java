package com.ebac.usuario.soap.endpoint;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

import com.ebac.usuario.model.Usuario;
import com.ebac.usuario.service.UsuarioService;

@Endpoint
public class UsuarioEndpoint {

    private static final Logger log = LoggerFactory.getLogger(UsuarioEndpoint.class);
    private static final String NAMESPACE_URI = "http://ebac.com/usuario";
    private final UsuarioService usuarioService;

    public UsuarioEndpoint(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "getUsuarioRequest")
    @ResponsePayload
    public GetUsuarioResponse getUsuario(@RequestPayload GetUsuarioRequest request) {
        log.info("[SOAP] idUsuario={}", request.getIdUsuario());
        GetUsuarioResponse response = new GetUsuarioResponse();
        Usuario usuario = usuarioService.obtenerEntidadPorId(request.getIdUsuario());
        if (usuario != null) {
            response.setId(usuario.getId());
            response.setNombre(usuario.getNombre());
            response.setEmail(usuario.getEmail());
            response.setMensaje("OK");
        } else {
            response.setId(request.getIdUsuario());
            response.setNombre("N/A");
            response.setEmail("N/A");
            response.setMensaje("Usuario no encontrado con ID: " + request.getIdUsuario());
        }
        return response;
    }
}
