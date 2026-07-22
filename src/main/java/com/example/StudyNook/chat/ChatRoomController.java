package com.example.StudyNook.chat;

import com.example.StudyNook.user.CreateUserRequest;
import com.example.StudyNook.user.User;
import com.example.StudyNook.user.UserRepository;
import com.example.StudyNook.chat.ChatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/chat/rooms")
public class ChatRoomController {

    @Autowired
    private ChatRoomRepository chatRoomRepository;

    @Autowired
    private ChatMemberRepository chatMemberRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ChatService chatService;

    @PostMapping
    public ResponseEntity<ChatRoom> createRoom(@RequestBody CreateRoomRequest request){
        ChatRoom room = new ChatRoom();
        room.setType(request.memberIds().size() > 2 ? ChatRoomType.GROUP : ChatRoomType.DIRECT);
        room.setName(request.name());
        ChatRoom savedRoom = chatRoomRepository.save(room);

        for(UUID userId : request.memberIds()){
            User user = userRepository.findById(userId).orElseThrow(() -> new IllegalArgumentException("Korisnik nije pronađen: " + userId));
            ChatMember member = new ChatMember();
            member.setChatRoom(savedRoom);
            member.setUser(user);
            chatMemberRepository.save(member);
        }
        return ResponseEntity.ok(savedRoom);
    }

    @GetMapping("/{roomId}/history")
    public ResponseEntity<List<Message>> getHistory(@PathVariable UUID roomId){
        return ResponseEntity.ok(chatService.getChatHistory(roomId));
    }
}
