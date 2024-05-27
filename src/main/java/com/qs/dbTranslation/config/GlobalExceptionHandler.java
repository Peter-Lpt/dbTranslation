package com.qs.dbTranslation.config;

import com.qs.dbTranslation.db.model.base.ErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.util.ObjectUtils;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;

public class GlobalExceptionHandler {

    /**
     * 500异常拦截
     */
    @ExceptionHandler(value = Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    @ResponseBody
    public ErrorResponse businessError(Exception e) {

        ErrorResponse errorResponse = new ErrorResponse();

        // 填充异常类信息
        errorResponse.setExceptionClazz(e.getClass().getSimpleName());

        // 填充异常提示信息
        errorResponse.setExceptionTip(e.getMessage());

        // 填充第一行项目包路径的堆栈
        errorResponse.setExceptionPlace(getFirstStackTraceByPackageName(e));

        return errorResponse;
    }


    public static String getFirstStackTraceByPackageName(Throwable throwable) {

        if (ObjectUtils.isEmpty(throwable)) {
            return "";
        }

        // 获取所有堆栈信息
        StackTraceElement[] stackTraceElements = throwable.getStackTrace();

        // 默认返回第一条堆栈信息
        return stackTraceElements[0].toString();
    }
}