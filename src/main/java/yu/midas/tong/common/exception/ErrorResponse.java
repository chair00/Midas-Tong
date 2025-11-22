package yu.midas.tong.common.exception;

import lombok.Builder;
import lombok.Getter;

import java.time.Instant;

@Getter
public class ErrorResponse {

    private final Instant timestamp = Instant.now(); // 오류 발생 시각
    private final int status; // HTTP 상태코드
    private final String error; // 에러 이름(HTTP 상태 이름)
    private final String message; // 오류 메시지
    private final String path; // 오류 발생한 api 주소

    @Builder
    public ErrorResponse(int status, String error, String message, String path) {
        this.status = status;
        this.error = error;
        this.message = message;
        this.path = path;
    }
}
