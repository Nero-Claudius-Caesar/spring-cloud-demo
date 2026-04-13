package cn.nero.exceptions;

import lombok.Getter;

/**
 * @author Nero Claudius
 * @version 1.0.0
 * @since 2026/4/8
 */
public class BizException extends RuntimeException {

    @Getter
    private int code;

    public BizException () {
        super("biz exception");
    }

    public BizException(String message) {
        super(message);
    }

    public BizException (int code, String message) {
        super(message);
        this.code = code;
    }
}
