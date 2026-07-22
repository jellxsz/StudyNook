package com.example.StudyNook.chat;

import com.example.StudyNook.common.event.StudySessionCompletedEvent;
import com.example.StudyNook.timer.StudySessionService;
import com.example.StudyNook.user.User;
import com.example.StudyNook.user.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class ChatService {

    @Autowired
    private MessageRepository messageRepository;

    @Autowired
    private MessageDeliveryRepository messageDeliveryRepository;

    @Autowired
    private ChatMemberRepository chatMemberRepository;

    @Autowired
    private ChatRoomRepository chatRoomRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private StudySessionService studySessionService;

    public Message sendMessage(UUID chatRoomId, UUID senderId, String content){
        if(studySessionService.isTimerActive(senderId)){
            throw new IllegalStateException("Moraš završiti sa učenjem pre nego što pošalješ poruku! :)");
        }

        ChatRoom chatRoom = chatRoomRepository.findById(chatRoomId).orElseThrow(() -> new IllegalArgumentException("Soba nije pronađena!"));

        User sender = userRepository.findById(senderId).orElseThrow(() -> new IllegalArgumentException("Pošiljalac nije pronađen!"));

        Message message = new Message();
        message.setChatRoom(chatRoom);
        message.setContent(content);
        message.setSender(sender);
        message.setSentAt(LocalDateTime.now());
        Message savedMessage = messageRepository.save(message);

        List<ChatMember> members = chatMemberRepository.findByChatRoomId(chatRoomId);

        for(ChatMember member : members){
            User recipient = member.getUser();
            if(recipient.getId().equals(senderId)){
                continue;
            }
            MessageDelivery delivery = new MessageDelivery();
            delivery.setMessage(savedMessage);
            delivery.setRecipient(recipient);

            if(studySessionService.isTimerActive(recipient.getId())){
                delivery.setStatus(DeliveryStatus.PENDING);
            }else{
                delivery.setStatus(DeliveryStatus.DELIVERED);
                delivery.setDeliveredAt(LocalDateTime.now());
            }
            messageDeliveryRepository.save(delivery);
        }
        return savedMessage;
    }

    public List<Message> getChatHistory(UUID chatRoomId){
        return messageRepository.findByChatRoomIdOrderBySentAtAsc(chatRoomId);
    }

    public void deliverPendingMessages(UUID userId){
        List<MessageDelivery> pending = messageDeliveryRepository.findByRecipientIdAndStatus(userId, DeliveryStatus.PENDING);

        for(MessageDelivery delivery : pending){
            delivery.setStatus(DeliveryStatus.DELIVERED);
            delivery.setDeliveredAt(LocalDateTime.now());
            messageDeliveryRepository.save(delivery);
        }
    }

    @org.springframework.context.event.EventListener
    public void onStudySessionCompleted(StudySessionCompletedEvent event) {
        deliverPendingMessages(event.getUserId());
    }

}
