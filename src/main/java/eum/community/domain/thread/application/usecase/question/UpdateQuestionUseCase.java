package eum.community.domain.thread.application.usecase.question;

import eum.community.domain.thread.application.dto.request.QuestionRequest;
import eum.community.domain.thread.application.dto.response.QuestionResponse;
import eum.community.domain.thread.application.exception.ThreadNotFoundException;
import eum.community.domain.thread.application.repository.QuestionRepository;
import eum.community.domain.thread.entity.Question;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UpdateQuestionUseCase {
    private final QuestionRepository questionRepository;

    @Transactional
    public QuestionResponse update(Long id, QuestionRequest request, String userId) {
        Question q = questionRepository.findById(id).orElseThrow(ThreadNotFoundException::new);
        if (!q.getCreatedBy().equals(userId)) throw new SecurityException("Cannot modify another user's question");
        q.update(request.title(), request.content());
        return QuestionResponse.from(q);
    }
}
