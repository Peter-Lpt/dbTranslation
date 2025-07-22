package com.qs.db.translation.exception;

/**
 * DrTr异常类
 *
 * @author qs
 */
public class DtException extends RuntimeException {

    public DtException() {
    }

    public DtException(String message) {
        super(message);
    }

    public DtException(String message, Throwable cause) {
        super(message, cause);
    }

    public DtException(Throwable cause) {
        super(cause);
    }
}
