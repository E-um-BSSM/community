package eum.community.domain.post.application.usecase;

import eum.community.domain.post.application.dto.request.PostRequest;
import eum.community.domain.post.application.dto.response.PostResponse;
import eum.community.domain.post.application.repository.PostRepository;
import eum.community.domain.post.entity.Post;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CreatePostUseCase {

    private final PostRepository postRepository;

    @Transactional
    public PostResponse create(PostRequest request, String authorId) {
        Post post = Post.builder()
                .authorId(authorId)
                .title(request.title())
                .body(request.body())
                .tags(request.tags())
                .draft(request.draft())
                .build();
        return PostResponse.from(postRepository.save(post));
    }
}
