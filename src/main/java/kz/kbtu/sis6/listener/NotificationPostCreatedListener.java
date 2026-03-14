package kz.kbtu.sis6.listener;

import kz.kbtu.sis6.common.event.PostCreatedEvent;
import kz.kbtu.sis6.entity.Notification;
import kz.kbtu.sis6.repository.NotificationRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class NotificationPostCreatedListener {
    @Autowired
    private NotificationRepository notificationRepository;

    @KafkaListener(
            topics = "posts",
            groupId = "notification-group",
            containerFactory = "kafkaListenerContainerFactory"
    )
    public void handle(PostCreatedEvent event) {
        notificationRepository.save(
                Notification.builder()
                        .id(event.postId())
                        .postId(event.postId())
                        .userId(event.userId())
                        .message("New post from user " + event.userId() + ": " + event.postId())
                        .createdAt(event.timestamp())
                        .build()
        );
        log.info(
                "🔔 Sending push notification to followers of user {} — new post {}",
                event.userId(),
                event.postId()
        );
    }
}
