package com.unibe.websocket.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;

@Configuration
@EnableWebSocketMessageBroker
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {

    @Override
    public void configureMessageBroker(MessageBrokerRegistry config) {
        // SOLUCIÓN: Agregamos "/user" para que Spring rastree y permita brokers privados
        config.enableSimpleBroker("/tema", "/user");

        // Prefijo para los métodos @MessageMapping del controlador
        config.setApplicationDestinationPrefixes("/app");

        // Prefijo necesario para que Spring gestione el direccionamiento de usuario único
        config.setUserDestinationPrefix("/user");
    }

    @Override
    public void registerStompEndpoints(StompEndpointRegistry registry) {
        registry.addEndpoint("/ws-conexion")
                .setAllowedOriginPatterns("*")
                .withSockJS();
    }
}