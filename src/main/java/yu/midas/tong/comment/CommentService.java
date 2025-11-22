package yu.midas.tong.comment;

import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import yu.midas.tong.common.exception.BusinessException;
import yu.midas.tong.common.exception.ErrorCode;
import yu.midas.tong.post.model.Post;
import yu.midas.tong.post.repository.PostRepository;

@Service
@RequiredArgsConstructor
public class CommentService {

    private final CommentRepository commentRepository;
    private final PostRepository postRepository;

    // 답글 저장
    @Transactional
    public CommentDTO saveComment(CommentReqDTO request) {

        // 글 찾기
        Post foundPost = postRepository.findById(request.getPostId())
                .orElseThrow(() -> new BusinessException(ErrorCode.POST_NOT_FOUND));

        // 답글 생성
        Comment comment = Comment.create(
                foundPost,
                request.getContent()
        );

        // 답글 저장
        Comment savedComment = commentRepository.save(comment);

        return new CommentDTO(savedComment);
    }
}
