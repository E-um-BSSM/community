package eum.community.domain.thread.application.usecase.inquiry;

import eum.community.domain.thread.application.exception.ThreadNotFoundException;
import eum.community.domain.thread.application.repository.InquiryRepository;
import eum.community.domain.thread.entity.Inquiry;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class DeleteInquiryUseCase {
    private final InquiryRepository inquiryRepository;

    @Transactional
    public void delete(Long id, String userId) {
        Inquiry i = inquiryRepository.findById(id).orElseThrow(ThreadNotFoundException::new);
        if (!i.getCreatedBy().equals(userId)) throw new SecurityException("Cannot delete another user's inquiry");
        inquiryRepository.delete(i);
    }
}
