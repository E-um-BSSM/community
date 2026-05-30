package eum.community.domain.comment.adapter.controller;

import eum.community.domain.comment.application.dto.request.CommentAdoptRequest;
import eum.community.domain.comment.application.dto.request.CommentRequest;
import eum.community.domain.comment.application.dto.response.CommentListResponse;
import eum.community.domain.comment.application.dto.response.CommentResponse;
import eum.community.domain.comment.application.usecase.*;
import eum.community.global.dto.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
public class CommentController {

    private final CreateCommentUseCase createCommentUseCase;
    private final GetCommentListUseCase getCommentListUseCase;
    private final UpdateCommentUseCase updateCommentUseCase;
    private final DeleteCommentUseCase deleteCommentUseCase;
    private final AdoptCommentUseCase adoptCommentUseCase;

    @PostMapping("/posts/{postId}/comments")
    public ResponseEntity<ApiResponse<CommentResponse>> create(
            @PathVariable Long postId,
            @RequestBody @Valid CommentRequest request
    ) {
        String userId = (String) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        return ResponseEntity.ok(ApiResponse.ok(createCommentUseCase.create(postId, request, userId)));
    }

    @GetMapping("/posts/{postId}/comments")
    public ResponseEntity<ApiResponse<CommentListResponse>> getList(@PathVariable Long postId) {
        return ResponseEntity.ok(ApiResponse.ok(getCommentListUseCase.getList(postId)));
    }

    @PatchMapping("/posts/comments/{commentId}")
    public ResponseEntity<ApiResponse<CommentResponse>> update(
            @PathVariable Long commentId,
            @RequestBody @Valid CommentRequest request
    ) {
        String userId = (String) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        return ResponseEntity.ok(ApiResponse.ok(updateCommentUseCase.update(commentId, request, userId)));
    }

    @DeleteMapping("/posts/comments/{commentId}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long commentId) {
        String userId = (String) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        deleteCommentUseCase.delete(commentId, userId);
        return ResponseEntity.ok(ApiResponse.ok(null));
    }

    @PatchMapping("/posts/comments/{commentId}/adopt")
    public ResponseEntity<ApiResponse<CommentResponse>> adopt(
            @PathVariable Long commentId,
            @RequestBody @Valid CommentAdoptRequest request
    ) {
        String userId = (String) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        return ResponseEntity.ok(ApiResponse.ok(adoptCommentUseCase.adopt(commentId, request, userId)));
    }
}
