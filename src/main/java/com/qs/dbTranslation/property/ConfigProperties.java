package com.qs.dbTranslation.property;

import lombok.Getter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Getter
@Component
public class ConfigProperties {

    @Value("${gen.dir.output}")
    private String genOutputDir;

}