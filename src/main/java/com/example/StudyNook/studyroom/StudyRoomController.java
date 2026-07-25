package com.example.StudyNook.studyroom;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/studyrooms")
public class StudyRoomController {

    @Autowired
    private StudyRoomService studyRoomService;

    @PostMapping
    public ResponseEntity<StudyRoom> createRoom(
            @RequestBody CreateRoomRequest request,
            Authentication authentication
            ){
        UUID currentUserId = (UUID) authentication.getPrincipal();
        StudyRoom room = studyRoomService.createRoom(currentUserId, request.name());
        return ResponseEntity.ok(room);
    }

    @PostMapping("/{roomId}/join")
    public ResponseEntity<StudyRoomMember> joinRoom(
            @PathVariable UUID roomId,
            Authentication authentication
    ){
        UUID currentUserId = (UUID) authentication.getPrincipal();
        StudyRoomMember member = studyRoomService.joinRoom(roomId, currentUserId);
        return ResponseEntity.ok(member);
    }

    @DeleteMapping("/{roomId}/leave")
    public ResponseEntity<Void> leaveRoom(
            @PathVariable UUID roomId,
            Authentication authentication
    ){
        UUID currentUserId = (UUID) authentication.getPrincipal();
        studyRoomService.leaveRoom(roomId, currentUserId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{roomId}/members")
    public ResponseEntity<List<StudyRoomMember>> getRoomMembers(@PathVariable UUID roomId){
        return ResponseEntity.ok(studyRoomService.getRoomMembers(roomId));
    }

    @GetMapping
    public ResponseEntity<List<StudyRoom>> getAllRooms(){
        return ResponseEntity.ok(studyRoomService.getAllRooms());
    }
}
