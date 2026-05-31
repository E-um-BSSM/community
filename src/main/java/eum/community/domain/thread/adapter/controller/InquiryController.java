package eum.community.domain.thread.adapter.controller;

import eum.community.domain.thread.application.dto.request.InquiryRequest;
import eum.community.domain.thread.application.dto.response.InquiryResponse;
import eum.community.domain.thread.application.usecase.inquiry.*;
import eum.community.global.dto.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/inquiries")
@RequiredArgsConstructor
public class InquiryController {

    private final CreateInquiryUseCase createInquiryUseCase;
    private final GetInquiryListUseCase getInquiryListUseCase;
    private final GetInquiryUseCase getInquiryUseCase;
    private final UpdateInquiryUseCase updateInquiryUseCase;
    private final DeleteInquiryUseCase deleteInquiryUseCase;

    @PostMapping
    public ResponseEntity<ApiResponse<InquiryResponse>> create(@RequestBody @Valid InquiryRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.ok(createInquiryUseCase.create(request, userId())));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<InquiryResponse>>> getList() {
        return ResponseEntity.ok(ApiResponse.ok(getInquiryListUseCase.getList()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<InquiryResponse>> get(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.ok(getInquiryUseCase.get(id)));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ApiResponse<InquiryResponse>> update(@PathVariable Long id, @RequestBody @Valid InquiryRequest request) {
        return ResponseEntity.ok(ApiResponse.ok(updateInquiryUseCase.update(id, request, userId())));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        deleteInquiryUseCase.delete(id, userId());
        return ResponseEntity.ok(ApiResponse.ok(null));
    }

    private String userId() {
        return (String) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
    }
}
