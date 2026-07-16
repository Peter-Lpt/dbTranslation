package com.qs.db.translation.util;

import com.alibaba.dashscope.aigc.generation.Generation;
import com.alibaba.dashscope.aigc.generation.GenerationParam;
import com.alibaba.dashscope.aigc.generation.GenerationResult;
import com.alibaba.dashscope.exception.ApiException;
import com.alibaba.dashscope.exception.InputRequiredException;
import com.alibaba.dashscope.exception.NoApiKeyException;
import com.alibaba.dashscope.utils.JsonUtils;

/**
 * 阿里云 DashScope（通义千问）工具类
 *
 * @author qs
 */
public class DashScopeUtil {

    private DashScopeUtil() {
        // 工具类，禁止实例化
    }

    /**
     * 调用通义千问生成
     */
    public void useGeneration() {
        try {
            GenerationResult result = callWithMessage();
            System.out.println(JsonUtils.toJson(result.getOutput()));
            System.out.println(JsonUtils.toJson(result.getUsage()));
        } catch (ApiException | NoApiKeyException | InputRequiredException e) {
            System.err.println("An error occurred while calling the generation service: " + e.getMessage());
        }
    }

    /**
     * 调用通义千问生成（带消息）
     */
    public static GenerationResult callWithMessage() throws ApiException, NoApiKeyException, InputRequiredException {
        Generation gen = new Generation();
        String prompt = "用萝卜、土豆、茄子做饭，给我个菜谱。";
        GenerationParam param = GenerationParam.builder()
                .model(Generation.Models.QWEN_PLUS)
                .apiKey(System.getenv("DASHSCOPE_API_KEY"))
                .prompt(prompt)
                .build();
        return gen.call(param);
    }
}