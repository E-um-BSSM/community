package eum.community.domain.thread.application.usecase.question;

import eum.community.domain.thread.application.dto.request.QuestionRequest;
import eum.community.domain.thread.application.dto.response.QuestionResponse;
import eum.community.domain.thread.application.repository.QuestionRepository;
import eum.community.domain.thread.entity.Question;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CreateQuestionUseCase {
    private final QuestionRepository questionRepository;

    @Transactional
    public QuestionResponse create(QuestionRequest request, String userId) {
        Question q = Question.builder()
                .title(request.title()).content(request.content()).createdBy(userId).build();
        return QuestionResponse.from(questionRepository.save(q));
    }
}
