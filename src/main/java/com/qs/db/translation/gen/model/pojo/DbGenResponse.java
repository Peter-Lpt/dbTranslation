package com.qs.db.translation.gen.model.pojo;

import com.alibaba.fastjson.JSONObject;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.lang.NonNull;

import java.io.Serializable;
import java.util.Collections;
import java.util.Set;

@Data
@ToString
@EqualsAndHashCode
public class DbGenResponse implements Serializable {
    private static final long serialVersionUID = 1L;

    @NonNull
    private String dbName;

    @NonNull
    private String tableNames;

    @NonNull
    private String templateKey;

    private String removeSuffix = "";

    private String filterFileNames;

    private String packagePath = "";

    private JSONObject paramsInfo = new JSONObject();

    private Set<String> dbTypes = Collections.emptySet();
}
