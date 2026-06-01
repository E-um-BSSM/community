package eum.community.domain.thread.application.usecase.inquiry;

import eum.community.domain.thread.application.dto.response.InquiryResponse;
import eum.community.domain.thread.application.exception.ThreadNotFoundException;
import eum.community.domain.thread.application.repository.InquiryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class GetInquiryUseCase {
    private final InquiryRepository inquiryRepository;

    @Transactional(readOnly = true)
    public InquiryResponse get(Long id) {
        return InquiryResponse.from(inquiryRepository.findById(id).orElseThrow(ThreadNotFoundException::new));
    }
}
