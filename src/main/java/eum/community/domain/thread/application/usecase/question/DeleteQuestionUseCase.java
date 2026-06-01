package eum.community.domain.thread.application.usecase.question;

import eum.community.domain.thread.application.exception.ThreadNotFoundException;
import eum.community.domain.thread.application.repository.QuestionRepository;
import eum.community.domain.thread.entity.Question;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class DeleteQuestionUseCase {
    private final QuestionRepository questionRepository;

    @Transactional
    public void delete(Long id, String userId) {
        Question q = questionRepository.findById(id).orElseThrow(ThreadNotFoundException::new);
        if (!q.getCreatedBy().equals(userId)) throw new SecurityException("Cannot delete another user's question");
        questionRepository.delete(q);
    }
}
