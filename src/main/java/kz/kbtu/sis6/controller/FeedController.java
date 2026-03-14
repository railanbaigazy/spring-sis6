package kz.kbtu.sis6.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import kz.kbtu.sis6.dto.response.FeedItemResponse;
import kz.kbtu.sis6.service.FeedService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/feed")
public class FeedController {
    @Autowired
    private FeedService feedService;

    @Operation(summary = "Get user feed")
    @ApiResponse(responseCode = "200", description = "Feed retrieved successfully")
    @GetMapping
    public List<FeedItemResponse> getFeed(
            @Parameter(description = "User ID")
            @RequestParam String userId
    ) {
        return feedService.getFeed(userId);
    }
}
