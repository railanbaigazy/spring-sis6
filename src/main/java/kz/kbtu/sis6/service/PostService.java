package kz.kbtu.sis6.service;

import kz.kbtu.sis6.common.event.PostCreatedEvent;
import kz.kbtu.sis6.common.exception.ResourceNotFoundException;
import kz.kbtu.sis6.common.util.HashtagUtil;
import kz.kbtu.sis6.dto.request.CreatePostRequest;
import kz.kbtu.sis6.dto.response.PostResponse;
import kz.kbtu.sis6.entity.Post;
import kz.kbtu.sis6.repository.PostRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@Slf4j
public class PostService {
    @Autowired
    private PostRepository postRepository;

    @Autowired
    private KafkaTemplate<String, PostCreatedEvent> kafkaTemplate;

    @Transactional
    public PostResponse createPost(CreatePostRequest request) {
        UUID postId = UUID.randomUUID();
        LocalDateTime now = LocalDateTime.now();

        Post post = Post.builder()
                .id(postId)
                .userId(request.userId())
                .content(request.content())
                .hashtags(HashtagUtil.toDbValue(request.hashtags()))
                .status("PUBLISHED")
                .createdAt(now)
                .build();

        postRepository.save(post);

        PostCreatedEvent event = new PostCreatedEvent(
                postId,
                request.userId(),
                request.content(),
                request.hashtags(),
                now
        );

        kafkaTemplate.send("posts", postId.toString(), event);

        log.info("Post published successfully with id={}", postId);

        return new PostResponse(
                post.getId(),
                post.getUserId(),
                post.getContent(),
                HashtagUtil.fromDbValue(post.getHashtags()),
                post.getStatus(),
                post.getCreatedAt()
        );
    }

    @Transactional(readOnly = true)
    public PostResponse getPostById(UUID postId) {
        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new ResourceNotFoundException("Post not found with id=" + postId));

        return new PostResponse(
                post.getId(),
                post.getUserId(),
                post.getContent(),
                HashtagUtil.fromDbValue(post.getHashtags()),
                post.getStatus(),
                post.getCreatedAt()
        );
    }
}
