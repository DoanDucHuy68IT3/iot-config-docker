package com.example.demo.artificial_intelligent.config_chat;

import org.springframework.stereotype.Component;
import org.springframework.web.socket.*;
import org.springframework.web.socket.handler.TextWebSocketHandler;

@Component
public class ChatWebSocketHandler extends TextWebSocketHandler {
    private final ChatService chatService;
    public ChatWebSocketHandler(ChatService chatService) {
        this.chatService = chatService;
    }
    @Override
    protected void handleTextMessage(WebSocketSession session,
                                     TextMessage message) throws Exception {
        String userMessage = message.getPayload();
        String aiResponse = chatService.chat(userMessage);
        session.sendMessage(new TextMessage(aiResponse));
    }
}