package yu.midas.tong.comment;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CommentRepository extends JpaRepository<Comment, Long> {

    // 글 아이디로 답글 목록 조회
   List<Comment> findCommentsByPostId(Long postId);
}
