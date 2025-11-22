package yu.midas.tong.comment;

import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@Getter
@Setter
public class CommentDTO {

    private Long commentId; // 답글 아이디
    private String content; // 답글 내용
    private Instant createdAt; // 생성일자

    public CommentDTO(Comment comment) {
        this.commentId = comment.getId();
        this.content = comment.getContent();
        this.createdAt = comment.getCreatedAt();
    }
}
