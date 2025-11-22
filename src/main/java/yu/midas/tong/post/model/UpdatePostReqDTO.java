package yu.midas.tong.post.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdatePostReqDTO {

    @NotBlank(message = "글 내용(content)은 필수입니다.")
    private String content; // 수정할 내용

    @Pattern(regexp = "^\\d{4}$", message = "비밀번호는 4자리 숫자여야 합니다.")
    private String password; // 글 비밀번호
}
