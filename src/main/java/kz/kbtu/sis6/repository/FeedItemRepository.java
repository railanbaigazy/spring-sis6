package kz.kbtu.sis6.repository;

import kz.kbtu.sis6.entity.FeedItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface FeedItemRepository extends JpaRepository<FeedItem, UUID> {
    List<FeedItem> findAllByUserIdOrderByCreatedAtDesc(String userId);
}