package com.example.StudyNook.social;


import com.example.StudyNook.user.User;
import com.example.StudyNook.user.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class FriendshipService {

    @Autowired
    FriendshipRepository friendshipRepository;

    @Autowired
    UserRepository userRepository;

    public Friendship sendRequest(UUID requesterId, UUID receiverId){
        if(requesterId.equals(receiverId)){
            throw new IllegalArgumentException("Ne možeš sam sebi poslati zahtev za prijateljstvo!");
        }

        friendshipRepository.findBetweenUsers(requesterId, receiverId).ifPresent(f -> {
            throw new IllegalStateException("Veza između ovih korisnika već postoji!");
        });

        User requester = userRepository.findById(requesterId)
                .orElseThrow(() -> new IllegalArgumentException("Korisnik nije pronađen!"));
        User reciever = userRepository.findById(receiverId)
                .orElseThrow(() -> new IllegalArgumentException("Korisnik nije pronađen!"));

        Friendship friendship = new Friendship();
        friendship.setRequester(requester);
        friendship.setReciever(reciever);
        friendship.setStatus(FriendshipStatus.PENDING);

        return friendshipRepository.save(friendship);
    }

    public Friendship acceptRequest(UUID friendshipId, UUID currentUserId){
        Friendship friendship = getFriendshipOrThrow(friendshipId);

        if(!friendship.getReciever().getId().equals(currentUserId)){
            throw new IllegalStateException("Samo primalac zahteva može da ga prihvati!");
        }

        friendship.setStatus(FriendshipStatus.ACCEPTED);
        return friendshipRepository.save(friendship);
    }

    public void rejectRequest(UUID friendshipId, UUID currentUserId){
        Friendship friendship = getFriendshipOrThrow(friendshipId);
        if(!friendship.getReciever().getId().equals(currentUserId)){
            throw new IllegalStateException("Samo primalac zahteva može da ga prihvati!");
        }

        friendshipRepository.delete(friendship);
    }

    public List<Friendship> getPendingRequests(UUID userId){
        return friendshipRepository.findByRecieverIdAndStatus(userId, FriendshipStatus.PENDING);
    }

    public List<Friendship> getFriends(UUID userId){
        return friendshipRepository.findAcceptedFriendships(userId);
    }

    private Friendship getFriendshipOrThrow(UUID friendshipId){
        return friendshipRepository.findById(friendshipId)
                .orElseThrow(() -> new IllegalArgumentException("Zahtev nije pronađen!"));
    }
}
