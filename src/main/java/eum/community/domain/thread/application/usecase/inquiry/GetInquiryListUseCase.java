package eum.community.domain.thread.application.usecase.inquiry;

import eum.community.domain.thread.application.dto.response.InquiryResponse;
import eum.community.domain.thread.application.repository.InquiryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GetInquiryListUseCase {
    private final InquiryRepository inquiryRepository;

    @Transactional(readOnly = true)
    public List<InquiryResponse> getList() {
        return inquiryRepository.findAllByOrderByCreatedAtDesc().stream()
                .map(InquiryResponse::from).toList();
    }
}
