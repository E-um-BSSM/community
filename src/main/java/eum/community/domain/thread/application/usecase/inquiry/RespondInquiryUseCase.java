package eum.community.domain.thread.application.usecase.inquiry;

import eum.community.domain.thread.application.dto.response.InquiryResponse;
import eum.community.domain.thread.application.exception.ThreadNotFoundException;
import eum.community.domain.thread.application.repository.InquiryRepository;
import eum.community.domain.thread.entity.Inquiry;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class RespondInquiryUseCase {
    private final InquiryRepository inquiryRepository;

    @Transactional
    public InquiryResponse respond(Long id, String adminResponse, String adminId) {
        Inquiry inquiry = inquiryRepository.findById(id).orElseThrow(ThreadNotFoundException::new);
        inquiry.respond(adminResponse, adminId);
        return InquiryResponse.from(inquiry);
    }
}
