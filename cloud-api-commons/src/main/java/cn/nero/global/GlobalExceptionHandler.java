package cn.nero.global;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * @author Nero Claudius
 * @version 1.0.0
 * @since 2026/4/7
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public GlobalResponse<Void> handleException (Exception t, HttpServletRequest request, HttpServletResponse response) {
        t.printStackTrace();
        response.setStatus(500);
        response.setContentType("application/json");
        return GlobalResponse.failure(500, t);
    }

}
