package com.qs.dbTranslation.db.model.base;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 成功响应类
 *
 * @author qs
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class SuccessResponse extends DataResponse {

    public SuccessResponse() {
        super(Boolean.TRUE, "200", "ok", null);
    }

    public SuccessResponse(Object data) {
        super(Boolean.TRUE, "200", "ok", data);
    }

    public SuccessResponse(String message, Object data) {
        super(Boolean.TRUE, "200", message, data);
    }

}
