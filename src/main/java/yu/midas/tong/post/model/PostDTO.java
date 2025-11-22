package yu.midas.tong.post.model;


import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

// 글 목록 조회시 사용
@Getter
@Setter
public class PostDTO {

    private Long postId; // 글 아이디

    private String content; // 글 내용

    private PostType type; // 글 종류 : "GUESTBOOK" 또는 "QUESTION"

    private Instant createdAt; // 생성일자

    private Instant updatedAt; // 수정일자

    public PostDTO(Post post) {
        this.postId = post.getId();
        this.content = post.getContent();
        this.type = post.getType();
        this.createdAt = post.getCreatedAt();
        this.updatedAt = post.getUpdatedAt();
    }
}
