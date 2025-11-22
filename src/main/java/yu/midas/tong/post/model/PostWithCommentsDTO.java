package yu.midas.tong.post.model;

import lombok.Getter;
import lombok.Setter;
import yu.midas.tong.comment.Comment;
import yu.midas.tong.comment.CommentDTO;

import java.time.Instant;
import java.util.List;

// 글 상세 조회시 사용(질문인 경우 한정 - 답글과 함께 조회됨)
@Getter
@Setter
public class PostWithCommentsDTO {

    private Long postId; // 글 아이디

    private String content; // 글 내용

    private PostType type; // 글 종류 : "GUESTBOOK" 또는 "QUESTION"

    private Instant createdAt; // 생성일자

    private Instant updatedAt; // 수정일자

    private List<CommentDTO> comments; // 답글 목록

    public PostWithCommentsDTO(Post post,  List<Comment> comments) {
        this.postId = post.getId();
        this.content = post.getContent();
        this.type = post.getType();
        this.createdAt = post.getCreatedAt();
        this.updatedAt = post.getUpdatedAt();
        this.comments = comments.stream().map(CommentDTO::new).toList();
    }
}
