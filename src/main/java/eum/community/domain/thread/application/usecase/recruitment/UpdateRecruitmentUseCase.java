package eum.community.domain.thread.application.usecase.recruitment;

import eum.community.domain.thread.application.dto.request.RecruitmentRequest;
import eum.community.domain.thread.application.dto.response.RecruitmentResponse;
import eum.community.domain.thread.application.exception.ThreadNotFoundException;
import eum.community.domain.thread.application.repository.RecruitmentRepository;
import eum.community.domain.thread.entity.Recruitment;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UpdateRecruitmentUseCase {
    private final RecruitmentRepository recruitmentRepository;

    @Transactional
    public RecruitmentResponse update(Long id, RecruitmentRequest request, String userId) {
        Recruitment r = recruitmentRepository.findById(id).orElseThrow(ThreadNotFoundException::new);
        if (!r.getCreatedBy().equals(userId)) throw new SecurityException("Cannot modify another user's recruitment");
        r.update(request.title(), request.content(), request.maxParticipants(), request.goalParticipants(), request.deadline());
        return RecruitmentResponse.from(r);
    }
}
