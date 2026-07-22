package com.example.StudyNook.chat;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface MessageDeliveryRepository extends JpaRepository<MessageDelivery, UUID> {
    Optional<MessageDelivery> findByMessageId(UUID messageId);
    List<MessageDelivery> findByRecipientIdAndStatus(UUID recipientId, DeliveryStatus status);
    List<MessageDelivery> findByStatus(DeliveryStatus status);
}
