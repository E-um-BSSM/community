package eum.community.domain.thread.application.usecase.recruitment;

import eum.community.domain.thread.application.exception.ThreadNotFoundException;
import eum.community.domain.thread.application.repository.RecruitmentRepository;
import eum.community.domain.thread.entity.Recruitment;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class DeleteRecruitmentUseCase {
    private final RecruitmentRepository recruitmentRepository;

    @Transactional
    public void delete(Long id, String userId) {
        Recruitment r = recruitmentRepository.findById(id).orElseThrow(ThreadNotFoundException::new);
        if (!r.getCreatedBy().equals(userId)) throw new SecurityException("Cannot delete another user's recruitment");
        recruitmentRepository.delete(r);
    }
}
