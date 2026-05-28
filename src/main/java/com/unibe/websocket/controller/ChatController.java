package com.unibe.websocket.controller;

import com.unibe.websocket.model.MensajePrivado;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Controller
public class ChatController {

    @Autowired
    private SimpMessagingTemplate messagingTemplate;

    private static final Map<String, String> usuariosConectados = new ConcurrentHashMap<>();

    @MessageMapping("/registrar")
    public void registrarUsuario(String nombreUsuario, @Header("simpSessionId") String sessionId) {
        usuariosConectados.put(nombreUsuario, sessionId);
        System.out.println("Usuario registrado: " + nombreUsuario + " -> ID: " + sessionId);
    }

    @MessageMapping("/enviar-privado")
    public void enviarMensajePrivado(MensajePrivado payload) {
        String destino = payload.getDestino();
        String mensaje = payload.getMensaje();

        String destinoSessionId = usuariosConectados.get(destino);

        if (destinoSessionId != null) {

            String rutaDestino = "/user/" + destinoSessionId;
            messagingTemplate.convertAndSend(rutaDestino, mensaje);
            System.out.println("Mensaje enviado directamente a la ruta: " + rutaDestino);
        } else {
            System.out.println("Error: No se encontró sesión para: " + destino);
        }
    }
}