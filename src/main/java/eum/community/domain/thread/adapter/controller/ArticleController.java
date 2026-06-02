package eum.community.domain.thread.adapter.controller;

import eum.community.domain.thread.application.dto.request.ArticleRequest;
import eum.community.domain.thread.application.dto.response.ArticleResponse;
import eum.community.domain.thread.application.usecase.article.*;
import eum.community.global.dto.ApiResponse;
import eum.community.global.dto.PagedResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/articles")
@RequiredArgsConstructor
public class ArticleController {

    private final CreateArticleUseCase createArticleUseCase;
    private final GetArticleListUseCase getArticleListUseCase;
    private final GetArticleUseCase getArticleUseCase;
    private final UpdateArticleUseCase updateArticleUseCase;
    private final DeleteArticleUseCase deleteArticleUseCase;

    @PostMapping
    public ResponseEntity<ApiResponse<ArticleResponse>> create(@RequestBody @Valid ArticleRequest request) {
        String userId = userId();
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.ok(createArticleUseCase.create(request, userId)));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<PagedResponse<ArticleResponse>>> getList(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        return ResponseEntity.ok(ApiResponse.ok(getArticleListUseCase.getList(page, size)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ArticleResponse>> get(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.ok(getArticleUseCase.get(id)));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ApiResponse<ArticleResponse>> update(@PathVariable Long id, @RequestBody @Valid ArticleRequest request) {
        return ResponseEntity.ok(ApiResponse.ok(updateArticleUseCase.update(id, request, userId())));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        deleteArticleUseCase.delete(id, userId());
        return ResponseEntity.ok(ApiResponse.ok(null));
    }

    private String userId() {
        return (String) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
    }
}
