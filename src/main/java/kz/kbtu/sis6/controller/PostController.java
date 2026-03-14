package kz.kbtu.sis6.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;
import kz.kbtu.sis6.dto.request.CreatePostRequest;
import kz.kbtu.sis6.dto.response.ErrorResponse;
import kz.kbtu.sis6.dto.response.PostResponse;
import kz.kbtu.sis6.service.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/posts")
public class PostController {
    @Autowired
    private PostService postService;

    @Operation(summary = "Publish a new post")
    @ApiResponse(responseCode = "201", description = "Post published successfully")
    @ApiResponse(responseCode = "400", description = "Bad Request", content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PostResponse createPost(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(description = "Post creation request", required = true)
            @Valid @RequestBody CreatePostRequest request
    ) {
        return postService.createPost(request);
    }

    @Operation(summary = "Get a post by ID")
    @ApiResponse(responseCode = "200", description = "Post retrieved successfully")
    @ApiResponse(responseCode = "404", description = "Post not found", content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @GetMapping("/{postId}")
    public PostResponse getPostById(
            @Parameter(description = "Post ID", example = "123e4567-e89b-12d3-a456-426614174000")
            @PathVariable UUID postId
    ) {
        return postService.getPostById(postId);
    }
}
