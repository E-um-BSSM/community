package eum.community.domain.post.adapter.controller;

import eum.community.domain.post.application.dto.request.PostRequest;
import eum.community.domain.post.application.dto.response.PostListResponse;
import eum.community.domain.post.application.dto.response.PostResponse;
import eum.community.domain.post.application.usecase.*;
import eum.community.global.dto.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/posts")
@RequiredArgsConstructor
public class PostController {

    private final CreatePostUseCase createPostUseCase;
    private final GetPostListUseCase getPostListUseCase;
    private final GetPostUseCase getPostUseCase;
    private final UpdatePostUseCase updatePostUseCase;
    private final DeletePostUseCase deletePostUseCase;

    @PostMapping
    public ResponseEntity<ApiResponse<PostResponse>> create(@RequestBody @Valid PostRequest request) {
        String userId = (String) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.ok(createPostUseCase.create(request, userId)));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<PostListResponse>> getList() {
        return ResponseEntity.ok(ApiResponse.ok(getPostListUseCase.getList()));
    }

    @GetMapping("/{postId}")
    public ResponseEntity<ApiResponse<PostResponse>> get(@PathVariable Long postId) {
        return ResponseEntity.ok(ApiResponse.ok(getPostUseCase.get(postId)));
    }

    @PatchMapping("/{postId}")
    public ResponseEntity<ApiResponse<PostResponse>> update(
            @PathVariable Long postId,
            @RequestBody @Valid PostRequest request
    ) {
        String userId = (String) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        return ResponseEntity.ok(ApiResponse.ok(updatePostUseCase.update(postId, request, userId)));
    }

    @DeleteMapping("/{postId}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long postId) {
        String userId = (String) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        deletePostUseCase.delete(postId, userId);
        return ResponseEntity.ok(ApiResponse.ok(null));
    }
}
