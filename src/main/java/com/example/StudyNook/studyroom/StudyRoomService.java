package com.example.StudyNook.studyroom;

import com.example.StudyNook.user.User;
import com.example.StudyNook.user.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class StudyRoomService {

    @Autowired
    private StudyRoomRepository studyRoomRepository;

    @Autowired
    private StudyRoomMemberRepository studyRoomMemberRepository;

    @Autowired
    private UserRepository userRepository;

    public StudyRoom createRoom(UUID hostUserId, String name){
        User host = userRepository.findById(hostUserId)
                .orElseThrow(()-> new IllegalArgumentException("Korisnik nije pronađen!"));

        StudyRoom room = new StudyRoom();
        room.setName(name);
        room.setHostUser(host);

        StudyRoom savedRoom = studyRoomRepository.save(room);

        joinRoom(savedRoom.getId(), hostUserId);

        return savedRoom;

    }

    public StudyRoomMember joinRoom(UUID roomId, UUID userId){
        StudyRoom room = studyRoomRepository.findById(roomId)
                .orElseThrow(() -> new IllegalArgumentException("Soba nije pronađena!"));

        studyRoomMemberRepository.findByStudyRoomIdAndUserId(roomId, userId).ifPresent(m -> {
            throw new IllegalStateException("Već si član ove sobe!");
        });

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("Korisnik nije pronađen!"));

        StudyRoomMember member = new StudyRoomMember();
        member.setStudyRoom(room);
        member.setUser(user);

        return studyRoomMemberRepository.save(member);
    }

    public void leaveRoom(UUID roomId, UUID userId){
        studyRoomMemberRepository.findByStudyRoomIdAndUserId(roomId, userId)
                .orElseThrow(() -> new IllegalArgumentException("Nisi član ove sobe!"));

        studyRoomMemberRepository.deleteByStudyRoomIdAndUserId(roomId, userId);
    }

    public List<StudyRoomMember> getRoomMembers(UUID roomId){
        return studyRoomMemberRepository.findByStudyRoomId(roomId);
    }

    public List<StudyRoom> getAllRooms(){
        return studyRoomRepository.findAll();
    }
}
