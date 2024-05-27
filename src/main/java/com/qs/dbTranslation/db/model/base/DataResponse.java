package com.qs.dbTranslation.db.model.base;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 数据响应类
 *
 * @author qs
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class DataResponse {

    /**
     * 请求是否成功
     */
    private Boolean success;

    /**
     * 响应编码
     */
    private String code;

    /**
     * 响应信息
     */
    private String message;

    /**
     * 响应对象
     */
    private Object data;

}
