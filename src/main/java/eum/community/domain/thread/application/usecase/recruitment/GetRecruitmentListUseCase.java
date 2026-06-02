package eum.community.domain.thread.application.usecase.recruitment;

import eum.community.domain.thread.application.dto.response.RecruitmentResponse;
import eum.community.domain.thread.application.repository.RecruitmentRepository;
import eum.community.global.dto.PagedResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class GetRecruitmentListUseCase {
    private final RecruitmentRepository recruitmentRepository;

    @Transactional(readOnly = true)
    public PagedResponse<RecruitmentResponse> getList(int page, int size) {
        return PagedResponse.from(
                recruitmentRepository.findAllByOrderByCreatedAtDesc(PageRequest.of(page, size))
                        .map(RecruitmentResponse::from)
        );
    }
}
