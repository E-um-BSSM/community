package eum.community.domain.thread.application.usecase.question;

import eum.community.domain.thread.application.dto.response.QuestionResponse;
import eum.community.domain.thread.application.exception.ThreadNotFoundException;
import eum.community.domain.thread.application.repository.QuestionRepository;
import eum.community.domain.thread.entity.Question;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class GetQuestionUseCase {
    private final QuestionRepository questionRepository;

    @Transactional
    public QuestionResponse get(Long id) {
        Question question = questionRepository.findById(id).orElseThrow(ThreadNotFoundException::new);
        question.incrementViewCount();
        return QuestionResponse.from(question);
    }
}
