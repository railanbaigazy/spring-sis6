package kz.kbtu.sis6.service;

import kz.kbtu.sis6.common.util.HashtagUtil;
import kz.kbtu.sis6.dto.response.FeedItemResponse;
import kz.kbtu.sis6.repository.FeedItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FeedService {
    @Autowired
    private FeedItemRepository feedItemRepository;

    public List<FeedItemResponse> getFeed(String userId) {
        return feedItemRepository.findAllByUserIdOrderByCreatedAtDesc(userId)
                .stream()
                .map(item -> new FeedItemResponse(
                        item.getPostId(),
                        item.getUserId(),
                        item.getContent(),
                        HashtagUtil.fromDbValue(item.getHashtags()),
                        item.getCreatedAt()
                ))
                .toList();
    }
}
