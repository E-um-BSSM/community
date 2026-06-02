package eum.community.domain.thread.adapter.controller;

import eum.community.domain.thread.application.dto.request.CommentRequest;
import eum.community.domain.thread.application.dto.response.CommentResponse;
import eum.community.domain.thread.application.usecase.comment.*;
import eum.community.global.dto.ApiResponse;
import eum.community.global.dto.PagedResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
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
    private final AcceptCommentUseCase acceptCommentUseCase;

    @PostMapping("/threads/{threadId}/comments")
    public ResponseEntity<ApiResponse<CommentResponse>> create(@PathVariable Long threadId, @RequestBody @Valid CommentRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.ok(createCommentUseCase.create(threadId, request, userId())));
    }

    @GetMapping("/threads/{threadId}/comments")
    public ResponseEntity<ApiResponse<PagedResponse<CommentResponse>>> getList(
            @PathVariable Long threadId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        return ResponseEntity.ok(ApiResponse.ok(getCommentListUseCase.getList(threadId, page, size)));
    }

    @PatchMapping("/comments/{commentId}")
    public ResponseEntity<ApiResponse<CommentResponse>> update(@PathVariable Long commentId, @RequestBody @Valid CommentRequest request) {
        return ResponseEntity.ok(ApiResponse.ok(updateCommentUseCase.update(commentId, request, userId())));
    }

    @DeleteMapping("/comments/{commentId}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long commentId) {
        deleteCommentUseCase.delete(commentId, userId());
        return ResponseEntity.ok(ApiResponse.ok(null));
    }

    @PatchMapping("/comments/{commentId}/accept")
    public ResponseEntity<ApiResponse<CommentResponse>> accept(@PathVariable Long commentId) {
        return ResponseEntity.ok(ApiResponse.ok(acceptCommentUseCase.accept(commentId, userId())));
    }

    private String userId() {
        return (String) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
    }
}
