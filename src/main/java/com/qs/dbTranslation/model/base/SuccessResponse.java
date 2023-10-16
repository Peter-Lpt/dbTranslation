package com.qs.dbTranslation.model.base;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class SuccessResponse extends DataResponse {

    public SuccessResponse() {
        super(Boolean.TRUE, "200", "ok", null);
    }

    public SuccessResponse(Object data) {
        super(Boolean.TRUE, "200","ok", data);
    }

    public SuccessResponse(String message, Object data) {
        super(Boolean.TRUE, "200", message, data);
    }

}
