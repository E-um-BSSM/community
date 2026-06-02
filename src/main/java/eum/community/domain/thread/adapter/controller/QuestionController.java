package eum.community.domain.thread.adapter.controller;

import eum.community.domain.thread.application.dto.request.QuestionRequest;
import eum.community.domain.thread.application.dto.response.QuestionResponse;
import eum.community.domain.thread.application.usecase.question.*;
import eum.community.global.dto.ApiResponse;
import eum.community.global.dto.PagedResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/questions")
@RequiredArgsConstructor
public class QuestionController {

    private final CreateQuestionUseCase createQuestionUseCase;
    private final GetQuestionListUseCase getQuestionListUseCase;
    private final GetQuestionUseCase getQuestionUseCase;
    private final UpdateQuestionUseCase updateQuestionUseCase;
    private final DeleteQuestionUseCase deleteQuestionUseCase;

    @PostMapping
    public ResponseEntity<ApiResponse<QuestionResponse>> create(@RequestBody @Valid QuestionRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.ok(createQuestionUseCase.create(request, userId())));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<PagedResponse<QuestionResponse>>> getList(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        return ResponseEntity.ok(ApiResponse.ok(getQuestionListUseCase.getList(page, size)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<QuestionResponse>> get(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.ok(getQuestionUseCase.get(id)));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ApiResponse<QuestionResponse>> update(@PathVariable Long id, @RequestBody @Valid QuestionRequest request) {
        return ResponseEntity.ok(ApiResponse.ok(updateQuestionUseCase.update(id, request, userId())));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        deleteQuestionUseCase.delete(id, userId());
        return ResponseEntity.ok(ApiResponse.ok(null));
    }

    private String userId() {
        return (String) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
    }
}
