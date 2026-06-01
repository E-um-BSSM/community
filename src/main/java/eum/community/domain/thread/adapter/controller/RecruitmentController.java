package eum.community.domain.thread.adapter.controller;

import eum.community.domain.thread.application.dto.request.RecruitmentRequest;
import eum.community.domain.thread.application.dto.response.RecruitmentResponse;
import eum.community.domain.thread.application.usecase.recruitment.*;
import eum.community.global.dto.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/recruitments")
@RequiredArgsConstructor
public class RecruitmentController {

    private final CreateRecruitmentUseCase createRecruitmentUseCase;
    private final GetRecruitmentListUseCase getRecruitmentListUseCase;
    private final GetRecruitmentUseCase getRecruitmentUseCase;
    private final UpdateRecruitmentUseCase updateRecruitmentUseCase;
    private final DeleteRecruitmentUseCase deleteRecruitmentUseCase;

    @PostMapping
    public ResponseEntity<ApiResponse<RecruitmentResponse>> create(@RequestBody @Valid RecruitmentRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.ok(createRecruitmentUseCase.create(request, userId())));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<RecruitmentResponse>>> getList() {
        return ResponseEntity.ok(ApiResponse.ok(getRecruitmentListUseCase.getList()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<RecruitmentResponse>> get(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.ok(getRecruitmentUseCase.get(id)));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ApiResponse<RecruitmentResponse>> update(@PathVariable Long id, @RequestBody @Valid RecruitmentRequest request) {
        return ResponseEntity.ok(ApiResponse.ok(updateRecruitmentUseCase.update(id, request, userId())));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        deleteRecruitmentUseCase.delete(id, userId());
        return ResponseEntity.ok(ApiResponse.ok(null));
    }

    private String userId() {
        return (String) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
    }
}
