package com.qs.dbTranslation.db.model.base;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 错误响应类
 *
 * @author qs
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AllArgsConstructor
public class ErrorResponse extends DataResponse {

    /**
     * 异常的具体类名称
     */
    private String exceptionClazz;

    /**
     * 异常的提示信息
     */
    private String exceptionTip;

    /**
     * 跟项目有关的具体异常位置
     */
    private String exceptionPlace;

    public ErrorResponse() {
        super(Boolean.FALSE, "500", "error", null);
    }
}