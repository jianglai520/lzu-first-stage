package com.xingyun.training.user.application.config;

import com.xingyun.training.user.common.domain.response.ApiResponse;
import com.xingyun.training.user.common.exception.UserServiceErrorCode;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpInputMessage;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;

import java.io.InputStream;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * 异常到统一响应信封的映射测试。
 */
class GlobalExceptionHandlerTest {

    private final GlobalExceptionHandler handler = new GlobalExceptionHandler();

    @Test
    void unreadableRequestBodyShouldBecomeBadRequestInsteadOfInternalServerError() {
        HttpInputMessage inputMessage = new HttpInputMessage() {
            @Override
            public HttpHeaders getHeaders() {
                return HttpHeaders.EMPTY;
            }

            @Override
            public InputStream getBody() {
                return InputStream.nullInputStream();
            }
        };
        HttpMessageNotReadableException exception = new HttpMessageNotReadableException(
                "Required request body is missing", inputMessage);

        ResponseEntity<ApiResponse<Void>> response = handler.handleUnreadableBody(exception);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        ApiResponse<Void> body = response.getBody();
        assertEquals(UserServiceErrorCode.PARAM_ERROR.getCode(), body.getCode());
        assertEquals("请求体格式错误", body.getMessage());
    }
}
