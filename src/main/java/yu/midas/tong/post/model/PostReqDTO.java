package yu.midas.tong.post.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PostReqDTO {

    @NotNull(message = "장소 아이디(spotId)는 필수입니다.")
    private Long spotId; // 장소 아이디

    @NotBlank(message = "글 내용(content)은 필수입니다.")
    private String content; // 글 내용

    @NotBlank(message = "비밀번호(password)는 필수입니다.") // 비밀번호는 11자리 입니다.
    @Pattern(regexp = "^\\d{4}$", message = "비밀번호는 4자리 숫자여야 합니다.")
    private String password; // 비밀번호 (4자리 숫자)

    private PostType type = PostType.GUESTBOOK; // default 값은 방명록
}
