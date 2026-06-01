package eum.community.domain.thread.application.usecase.recruitment;

import eum.community.domain.thread.application.dto.response.RecruitmentResponse;
import eum.community.domain.thread.application.exception.ThreadNotFoundException;
import eum.community.domain.thread.application.repository.RecruitmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class GetRecruitmentUseCase {
    private final RecruitmentRepository recruitmentRepository;

    @Transactional(readOnly = true)
    public RecruitmentResponse get(Long id) {
        return RecruitmentResponse.from(recruitmentRepository.findById(id).orElseThrow(ThreadNotFoundException::new));
    }
}
