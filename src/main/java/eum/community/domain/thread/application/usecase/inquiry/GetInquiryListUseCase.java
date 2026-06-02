package eum.community.domain.thread.application.usecase.inquiry;

import eum.community.domain.thread.application.dto.response.InquiryResponse;
import eum.community.domain.thread.application.repository.InquiryRepository;
import eum.community.global.dto.PagedResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class GetInquiryListUseCase {
    private final InquiryRepository inquiryRepository;

    @Transactional(readOnly = true)
    public PagedResponse<InquiryResponse> getList(int page, int size) {
        return PagedResponse.from(
                inquiryRepository.findAllByOrderByCreatedAtDesc(PageRequest.of(page, size))
                        .map(InquiryResponse::from)
        );
    }
}
