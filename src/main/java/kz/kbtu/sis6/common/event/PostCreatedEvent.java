package kz.kbtu.sis6.common.event;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Schema(description = "Kafka event published when a post is created")
public record PostCreatedEvent(
        @Schema(example = "550e8400-e29b-41d4-a716-446655440000")
        UUID postId,

        @Schema(example = "u1")
        String userId,

        @Schema(example = "Hello Kafka world!")
        String content,

        @Schema(example = "[\"kafka\",\"spring\"]")
        List<String> hashtags,

        @Schema(example = "2024-01-15T10:30:00")
        LocalDateTime timestamp
) {
}
