package yu.midas.tong.common.exception;

import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    /**
     * [400] @Valid 유효성 검사 실패
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleMethodArgumentNotValidException(
            MethodArgumentNotValidException ex,
            HttpServletRequest request
    ) {
        String errorMessage = ex.getBindingResult().getAllErrors().get(0).getDefaultMessage();
        ErrorCode errorCode = ErrorCode.INVALID_INPUT_VALUE;

        return createErrorResponseEntity(errorCode, errorMessage, request);
    }

    /**
     * [400] 잘못된 타입 변환 (예: Long id에 "abc" 문자열 입력)
     */
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ErrorResponse> handleMethodArgumentTypeMismatchException(
            MethodArgumentTypeMismatchException ex,
            HttpServletRequest request
    ) {
        // 로그는 warn 정도로 남깁니다. (클라이언트 실수이므로 error까지는 아님)
        log.warn("MethodArgumentTypeMismatchException occurred: {}", ex.getMessage());

        ErrorCode errorCode = ErrorCode.INVALID_INPUT_VALUE;
        String message = String.format("파라미터의 타입이 잘못되었습니다. (%s)", ex.getName());

        return createErrorResponseEntity(errorCode, message, request);
    }

    /**
     * [400] 필수 파라미터 누락 (예: ?spotId= 없이 요청)
     */
    @ExceptionHandler(MissingServletRequestParameterException.class)
    public ResponseEntity<ErrorResponse> handleMissingServletRequestParameterException(
            MissingServletRequestParameterException ex,
            HttpServletRequest request
    ) {
        log.warn("MissingServletRequestParameterException occurred: {}", ex.getMessage());

        ErrorCode errorCode = ErrorCode.INVALID_INPUT_VALUE;
        String message = String.format("필수 파라미터가 누락되었습니다. (%s)", ex.getParameterName());

        return createErrorResponseEntity(errorCode, message, request);
    }

    /**
     * [400] HTTP 메시지 파싱 실패 (예: JSON 형식이 틀림, Body가 비어있음)
     */
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorResponse> handleHttpMessageNotReadableException(
            HttpMessageNotReadableException ex,
            HttpServletRequest request
    ) {
        log.warn("HttpMessageNotReadableException occurred: {}", ex.getMessage());

        ErrorCode errorCode = ErrorCode.INVALID_INPUT_VALUE;
        String message = "요청 바디(JSON)의 형식이 올바르지 않습니다.";

        return createErrorResponseEntity(errorCode, message, request);
    }

    /**
     * [405] 지원하지 않는 HTTP 메서드 요청 (예: GET인데 POST로 요청)
     */
    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public ResponseEntity<ErrorResponse> handleHttpRequestMethodNotSupportedException(
            HttpRequestMethodNotSupportedException ex,
            HttpServletRequest request
    ) {
        log.warn("HttpRequestMethodNotSupportedException occurred: {}", ex.getMessage());

        ErrorCode errorCode = ErrorCode.METHOD_NOT_ALLOWED;
        String message = "지원하지 않는 HTTP 메서드입니다.";

        return createErrorResponseEntity(errorCode, message, request);
    }

    /**
     * [Custom] 비즈니스 로직 예외
     */
    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<ErrorResponse> handleBusinessException(
            BusinessException ex,
            HttpServletRequest request
    ) {
        // 비즈니스 예외는 의도된 것이므로 로그 레벨을 낮추거나 안 찍을 수도 있음
        log.warn("BusinessException occurred: {}", ex.getMessage());
        return createErrorResponseEntity(ex.getErrorCode(), ex.getErrorCode().getMessage(), request);
    }

    /**
     * [500] 그 외 모든 알 수 없는 예외
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleException(
            Exception ex,
            HttpServletRequest request
    ) {
        // 이건 진짜 심각한 서버 에러이므로 ERROR 로그를 남김
        log.error("Unhandled exception occurred", ex);

        ErrorCode errorCode = ErrorCode.INTERNAL_SERVER_ERROR;
        return createErrorResponseEntity(errorCode, "서버 내부 오류가 발생했습니다.", request);
    }

    // --- 응답 생성 헬퍼 메서드 (중복 코드 제거) ---
    private ResponseEntity<ErrorResponse> createErrorResponseEntity(ErrorCode errorCode, String message, HttpServletRequest request) {
        ErrorResponse response = ErrorResponse.builder()
                .status(errorCode.getStatus().value())
                .error(errorCode.getStatus().getReasonPhrase())
                .message(message)
                .path(request.getRequestURI())
                .build();

        return new ResponseEntity<>(response, errorCode.getStatus());
    }
}