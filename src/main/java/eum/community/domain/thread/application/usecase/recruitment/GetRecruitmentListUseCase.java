package eum.community.domain.thread.application.usecase.recruitment;

import eum.community.domain.thread.application.dto.response.RecruitmentResponse;
import eum.community.domain.thread.application.repository.RecruitmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GetRecruitmentListUseCase {
    private final RecruitmentRepository recruitmentRepository;

    @Transactional(readOnly = true)
    public List<RecruitmentResponse> getList() {
        return recruitmentRepository.findAllByOrderByCreatedAtDesc().stream()
                .map(RecruitmentResponse::from).toList();
    }
}
