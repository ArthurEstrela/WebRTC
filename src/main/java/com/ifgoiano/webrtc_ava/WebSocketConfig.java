package com.ifgoiano.webrtc_ava;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.socket.config.annotation.EnableWebSocket;
import org.springframework.web.socket.config.annotation.WebSocketConfigurer;
import org.springframework.web.socket.config.annotation.WebSocketHandlerRegistry;

@Configuration
@EnableWebSocket
public class WebSocketConfig implements WebSocketConfigurer {

    @Override
    public void registerWebSocketHandlers(WebSocketHandlerRegistry registry) {
        // Define que o endereço "ws://localhost:8080/sinalizacao" vai ser atendido pelo nosso Handler
        // setAllowedOrigins("*") permite conexão de qualquer lugar (evita erro de CORS no teste)
        registry.addHandler(new SignalingHandler(), "/sinalizacao").setAllowedOrigins("*");
    }
}