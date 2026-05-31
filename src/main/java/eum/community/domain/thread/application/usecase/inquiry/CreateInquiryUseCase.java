package eum.community.domain.thread.application.usecase.inquiry;

import eum.community.domain.thread.application.dto.request.InquiryRequest;
import eum.community.domain.thread.application.dto.response.InquiryResponse;
import eum.community.domain.thread.application.repository.InquiryRepository;
import eum.community.domain.thread.entity.Inquiry;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CreateInquiryUseCase {
    private final InquiryRepository inquiryRepository;

    @Transactional
    public InquiryResponse create(InquiryRequest request, String userId) {
        Inquiry inquiry = Inquiry.builder()
                .title(request.title()).content(request.content())
                .inquiryType(request.inquiryType()).createdBy(userId).build();
        return InquiryResponse.from(inquiryRepository.save(inquiry));
    }
}
