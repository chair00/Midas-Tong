package yu.midas.tong.comment;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CommentReqDTO {

    @NotNull(message = "글 아이디(postId)는 필수입니다.")
    private Long postId; // 글 아이디

    @NotBlank(message = "답글 내용(content)은 필수입니다.")
    private String content; // 답글 내용
}
