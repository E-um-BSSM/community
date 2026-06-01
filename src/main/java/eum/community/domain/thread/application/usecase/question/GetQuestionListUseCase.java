package eum.community.domain.thread.application.usecase.question;

import eum.community.domain.thread.application.dto.response.QuestionResponse;
import eum.community.domain.thread.application.repository.QuestionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GetQuestionListUseCase {
    private final QuestionRepository questionRepository;

    @Transactional(readOnly = true)
    public List<QuestionResponse> getList() {
        return questionRepository.findAllByOrderByCreatedAtDesc().stream()
                .map(QuestionResponse::from).toList();
    }
}
