package eum.community.domain.thread.application.usecase.question;

import eum.community.domain.thread.application.dto.response.QuestionResponse;
import eum.community.domain.thread.application.exception.ThreadNotFoundException;
import eum.community.domain.thread.application.repository.QuestionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class GetQuestionUseCase {
    private final QuestionRepository questionRepository;

    @Transactional(readOnly = true)
    public QuestionResponse get(Long id) {
        return QuestionResponse.from(questionRepository.findById(id).orElseThrow(ThreadNotFoundException::new));
    }
}
