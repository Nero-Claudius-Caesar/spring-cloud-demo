package cn.nero.global;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author Nero Claudius
 * @version 1.0.0
 * @since 2026/4/7
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GlobalResponse<T> {

    private int code;

    private String msg;

    private T data;

    private long timestamp;

    public static <T> GlobalResponse<T> of (T data, int code, String msg) {
        return new GlobalResponseBuilder<T>().code(code)
                                             .msg(msg)
                                             .data(data)
                                             .timestamp(System.currentTimeMillis())
                                             .build();
    }

    public static GlobalResponse<Void> of (int code, String msg) {
        return new GlobalResponseBuilder<Void>().code(code)
                                             .msg(msg)
                                             .data(null)
                                             .timestamp(System.currentTimeMillis())
                                             .build();
    }

    public static <T> GlobalResponse<T> success(T data) {
        return new GlobalResponseBuilder<T>().code(200)
                                             .msg("success")
                                             .data(data)
                                             .timestamp(System.currentTimeMillis())
                                             .build();
    }

    public static GlobalResponse<Void> failure(int code, String msg) {
        return new GlobalResponseBuilder<Void>().code(code)
                                                .msg(msg)
                                                .data(null)
                                                .timestamp(System.currentTimeMillis())
                                                .build();
    }

    public static GlobalResponse<Void> failure(int code, Throwable t) {
        return new GlobalResponseBuilder<Void>().code(code)
                                                .msg(t.getMessage())
                                                .data(null)
                                                .timestamp(System.currentTimeMillis())
                                                .build();
    }

}
