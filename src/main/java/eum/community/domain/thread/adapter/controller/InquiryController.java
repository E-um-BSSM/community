package eum.community.domain.thread.adapter.controller;

import eum.community.domain.thread.application.dto.request.InquiryRequest;
import eum.community.domain.thread.application.dto.request.InquiryRespondRequest;
import eum.community.domain.thread.application.dto.response.InquiryResponse;
import eum.community.domain.thread.application.usecase.inquiry.*;
import eum.community.global.dto.ApiResponse;
import eum.community.global.dto.PagedResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/inquiries")
@RequiredArgsConstructor
public class InquiryController {

    private final CreateInquiryUseCase createInquiryUseCase;
    private final GetInquiryListUseCase getInquiryListUseCase;
    private final GetInquiryUseCase getInquiryUseCase;
    private final UpdateInquiryUseCase updateInquiryUseCase;
    private final DeleteInquiryUseCase deleteInquiryUseCase;
    private final RespondInquiryUseCase respondInquiryUseCase;

    @PostMapping
    public ResponseEntity<ApiResponse<InquiryResponse>> create(@RequestBody @Valid InquiryRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.ok(createInquiryUseCase.create(request, userId())));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<PagedResponse<InquiryResponse>>> getList(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        return ResponseEntity.ok(ApiResponse.ok(getInquiryListUseCase.getList(page, size)));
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

    @PostMapping("/{id}/respond")
    public ResponseEntity<ApiResponse<InquiryResponse>> respond(
            @PathVariable Long id,
            @RequestBody @Valid InquiryRespondRequest request
    ) {
        return ResponseEntity.ok(ApiResponse.ok(respondInquiryUseCase.respond(id, request.response(), userId())));
    }

    private String userId() {
        return (String) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
    }
}
