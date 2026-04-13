package cn.nero.global;

import com.alibaba.fastjson2.JSON;
import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.Nullable;
import org.springframework.core.MethodParameter;
import org.springframework.http.MediaType;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.server.ServerHttpRequest;
import org.springframework.http.server.ServerHttpResponse;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseBodyAdvice;

import java.net.http.HttpResponse;
import java.util.List;

/**
 * @author Nero Claudius
 * @version 1.0.0
 * @since 2026/4/7
 */
@Slf4j
@RestControllerAdvice
public class GlobalResponseAdvice implements ResponseBodyAdvice<Object> {

    private static final String NOT_SUPPORT_PACKAGE = "org.springframework";

    @Override
    public boolean supports(MethodParameter returnType, Class<? extends HttpMessageConverter<?>> converterType) {
        if (returnType.getDeclaringClass().getPackageName().startsWith(NOT_SUPPORT_PACKAGE)) {
            return false;
        }
        String targetClassName = returnType.getDeclaringClass()
                                .getName();
        String targetMethodName = returnType.getMethod()
                                .getName();
        log.debug("===> invoking {}.{}", targetClassName, targetMethodName);
        return true;
    }

    private boolean mediaTypeSupport (MediaType mediaType) {
        return List.of(MediaType.APPLICATION_JSON, MediaType.TEXT_PLAIN).contains(mediaType);
    }

    @Override
    public @Nullable Object beforeBodyWrite(@Nullable Object body,
                                            MethodParameter returnType,
                                            MediaType selectedContentType,
                                            Class<? extends HttpMessageConverter<?>> selectedConverterType,
                                            ServerHttpRequest request,
                                            ServerHttpResponse response) {

        if (!mediaTypeSupport(selectedContentType)) {
            return body;
        }

        if (body instanceof String) {
            response.getHeaders().setContentType(MediaType.APPLICATION_JSON);
            return JSON.toJSONString(GlobalResponse.success(body));
        }

        if (body instanceof GlobalResponse<?>) {
            log.debug("===> return response: {}", JSON.toJSONString(body));
            return body;
        }

        return GlobalResponse.success(body);
    }

}
