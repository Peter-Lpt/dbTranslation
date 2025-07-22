package com.qs.db.translation.util;

import com.alibaba.dashscope.aigc.generation.Generation;
import com.alibaba.dashscope.aigc.generation.GenerationParam;
import com.alibaba.dashscope.aigc.generation.GenerationResult;
import com.alibaba.dashscope.aigc.multimodalconversation.MultiModalConversation;
import com.alibaba.dashscope.aigc.multimodalconversation.MultiModalConversationParam;
import com.alibaba.dashscope.aigc.multimodalconversation.MultiModalConversationResult;
import com.alibaba.dashscope.common.MultiModalMessage;
import com.alibaba.dashscope.common.Role;
import com.alibaba.dashscope.exception.ApiException;
import com.alibaba.dashscope.exception.InputRequiredException;
import com.alibaba.dashscope.exception.NoApiKeyException;
import com.alibaba.dashscope.exception.UploadFileException;
import com.alibaba.dashscope.utils.Constants;
import com.alibaba.dashscope.utils.JsonUtils;

import java.net.URISyntaxException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;

public class DashScopeUtil {

    public static void main(String[] args) throws URISyntaxException {
        Constants.apiKey = System.getenv("DASHSCOPE_API_KEY");
        String file = "file:///Users/.../Snipaste_2024-05-29_14-18-46.jpg";

        MultiModalConversation conv = new MultiModalConversation();
        // 多模态消息
        MultiModalMessage userMessage = MultiModalMessage.builder()
                .role(Role.USER.getValue())
                .content(Arrays.asList(new HashMap<String, Object>() {{
                    put("image", file);
                }}, Collections.singletonMap("text", "提取全部内容返回。注意尽最大可能返回，不要丢弃任何内容，只做中文的输出")))
                .build();
        MultiModalConversationParam param = MultiModalConversationParam.builder()
                .model(MultiModalConversation.Models.QWEN_VL_PLUS)
                .message(userMessage)
                .build();

        try {
            MultiModalConversationResult result = null;
            result = conv.call(param);
            String text = (String) result.getOutput().getChoices().get(0).getMessage().getContent().get(0).get("text");
            System.out.println(text);
        } catch (NoApiKeyException | UploadFileException e) {
            e.printStackTrace();
        }
    }

    public void useGeneration() {
        try {
            GenerationResult result = callWithMessage();
            System.out.println(JsonUtils.toJson(result.getOutput()));
            System.out.println(JsonUtils.toJson(result.getUsage()));
        } catch (ApiException | NoApiKeyException | InputRequiredException e) {
            // 使用日志框架记录异常信息
            System.err.println("An error occurred while calling the generation service: " + e.getMessage());
        }
    }

    public static GenerationResult callWithMessage() throws ApiException, NoApiKeyException, InputRequiredException {
        Generation gen = new Generation();
        String prompt = "用萝卜、土豆、茄子做饭，给我个菜谱。";
        GenerationParam param = GenerationParam.builder()
                .model(Generation.Models.QWEN_PLUS)
                // APIKEY
                .apiKey(System.getenv("DASHSCOPE_API_KEY"))
                .prompt(prompt)
                .build();
        return gen.call(param);
    }
}
