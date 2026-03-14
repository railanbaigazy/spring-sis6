package kz.kbtu.sis6.listener;

import kz.kbtu.sis6.common.event.PostCreatedEvent;
import kz.kbtu.sis6.common.util.HashtagUtil;
import kz.kbtu.sis6.entity.FeedItem;
import kz.kbtu.sis6.repository.FeedItemRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class FeedPostCreatedListener {
    @Autowired
    private FeedItemRepository feedItemRepository;

    @KafkaListener(
            topics = "posts",
            groupId = "feed-group",
            containerFactory = "kafkaListenerContainerFactory"
    )
    public void handle(PostCreatedEvent event) {
        if (event.content() == null || event.content().isBlank()) {
            log.warn("Skipping event {}: content is empty", event.postId());
            return;
        }

        FeedItem feedItem = FeedItem.builder()
                .id(event.postId())
                .postId(event.postId())
                .userId(event.userId())
                .content(event.content())
                .hashtags(HashtagUtil.toDbValue(event.hashtags()))
                .createdAt(event.timestamp())
                .build();

        feedItemRepository.save(feedItem);
        log.info(
                "📰 Adding post {} by user {} to follower feeds — '{}'",
                event.postId(),
                event.userId(),
                event.content()
        );
    }
}
