package eum.community.domain.thread.application.usecase.recruitment;

import eum.community.domain.thread.application.dto.request.RecruitmentRequest;
import eum.community.domain.thread.application.dto.response.RecruitmentResponse;
import eum.community.domain.thread.application.repository.RecruitmentRepository;
import eum.community.domain.thread.entity.Recruitment;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CreateRecruitmentUseCase {
    private final RecruitmentRepository recruitmentRepository;

    @Transactional
    public RecruitmentResponse create(RecruitmentRequest request, String userId) {
        Recruitment recruitment = Recruitment.builder()
                .title(request.title()).content(request.content())
                .classroomId(request.classroomId())
                .maxParticipants(request.maxParticipants())
                .goalParticipants(request.goalParticipants())
                .deadline(request.deadline())
                .createdBy(userId).build();
        return RecruitmentResponse.from(recruitmentRepository.save(recruitment));
    }
}
