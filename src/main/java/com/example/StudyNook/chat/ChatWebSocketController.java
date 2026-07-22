package com.example.StudyNook.chat;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

@Controller
public class ChatWebSocketController {

    @Autowired
    private ChatService chatService;

    @Autowired
    private SimpMessagingTemplate messagingTemplate;

    @MessageMapping("/chat.send")
    public void sendMessage(ChatMessageRequest request){
        Message savedMessage = chatService.sendMessage(
                request.chatRoomId(),
                request.senderId(),
                request.content()
        );

        messagingTemplate.convertAndSend(
                "/topic/chat/" + request.chatRoomId(),
                savedMessage
        );
    }
}
