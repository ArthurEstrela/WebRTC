package com.ifgoiano.webrtc_ava;

import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class SignalingHandler extends TextWebSocketHandler {

    // Lista para guardar quem está conectado na sala
    // Usamos CopyOnWriteArrayList para evitar erros se alguém sair enquanto enviamos msg
    private static final List<WebSocketSession> sessions = new CopyOnWriteArrayList<>();

    @Override
    public void afterConnectionEstablished(WebSocketSession session) throws Exception {
        sessions.add(session);
        System.out.println("Novo usuário conectado à sala: " + session.getId());
    }

    @Override
    protected void handleTextMessage(WebSocketSession session, TextMessage message) throws Exception {
        // Lógica: Receber mensagem de um e espalhar para os outros (Broadcast)
        for (WebSocketSession neighbor : sessions) {
            // Não enviar a mensagem de volta para quem enviou
            if (neighbor.isOpen() && !neighbor.getId().equals(session.getId())) {
                try {
                    neighbor.sendMessage(message);
                } catch (IOException e) {
                    System.out.println("Erro ao enviar mensagem: " + e.getMessage());
                }
            }
        }
    }
    
    // Remover da lista quando desconectar
    @Override
    public void afterConnectionClosed(WebSocketSession session, org.springframework.web.socket.CloseStatus status) throws Exception {
        sessions.remove(session);
        System.out.println("Usuário desconectou: " + session.getId());
    }
}