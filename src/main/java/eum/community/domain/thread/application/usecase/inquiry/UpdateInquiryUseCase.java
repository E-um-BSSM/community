package eum.community.domain.thread.application.usecase.inquiry;

import eum.community.domain.thread.application.dto.request.InquiryRequest;
import eum.community.domain.thread.application.dto.response.InquiryResponse;
import eum.community.domain.thread.application.exception.ThreadNotFoundException;
import eum.community.domain.thread.application.repository.InquiryRepository;
import eum.community.domain.thread.entity.Inquiry;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UpdateInquiryUseCase {
    private final InquiryRepository inquiryRepository;

    @Transactional
    public InquiryResponse update(Long id, InquiryRequest request, String userId) {
        Inquiry i = inquiryRepository.findById(id).orElseThrow(ThreadNotFoundException::new);
        if (!i.getCreatedBy().equals(userId)) throw new SecurityException("Cannot modify another user's inquiry");
        i.update(request.title(), request.content(), request.inquiryType());
        return InquiryResponse.from(i);
    }
}
