package com.example.controller;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import okhttp3.*;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

@RestController
@RequestMapping("/ai")
public class AIController {

    // 阿里云API KEY
    private static final String API_KEY =
            "sk-ef09de76fcd64d48b6bbdeb90d52195c";

    // 全局 OkHttpClient
    private static final OkHttpClient client =
            new OkHttpClient.Builder()
                    .connectTimeout(60, TimeUnit.SECONDS)
                    .readTimeout(60, TimeUnit.SECONDS)
                    .writeTimeout(60, TimeUnit.SECONDS)
                    .build();

    /**
     * AI生成商品描述
     */
    @GetMapping("/generate")
    public String generate(@RequestParam String title) {

        try {

            MediaType mediaType =
                    MediaType.parse("application/json; charset=utf-8");

            String safeTitle = escapeJson(title);

            String prompt =
                    "帮我生成一个真实自然的二手商品描述，商品是：" +
                            safeTitle;

            String json = "{\n" +
                    "  \"model\": \"qwen-plus\",\n" +
                    "  \"messages\": [\n" +
                    "    {\n" +
                    "      \"role\": \"user\",\n" +
                    "      \"content\": \"" + prompt + "\"\n" +
                    "    }\n" +
                    "  ]\n" +
                    "}";

            RequestBody body =
                    RequestBody.create(json, mediaType);

            Request request =
                    new Request.Builder()
                            .url("https://dashscope.aliyuncs.com/compatible-mode/v1/chat/completions")
                            .post(body)
                            .addHeader("Authorization", "Bearer " + API_KEY)
                            .addHeader("Content-Type", "application/json")
                            .build();

            Response response =
                    client.newCall(request).execute();

            String result =
                    response.body().string();

            JSONObject obj =
                    JSON.parseObject(result);

            JSONArray choices =
                    obj.getJSONArray("choices");

            if (choices == null || choices.isEmpty()) {

                return "AI生成失败";
            }

            JSONObject first =
                    choices.getJSONObject(0);

            JSONObject message =
                    first.getJSONObject("message");

            return message.getString("content");

        } catch (Exception e) {

            e.printStackTrace();

            return "AI异常：" + e.getMessage();
        }
    }

    /**
     * AI生成标题
     */
    @GetMapping("/title")
    public String title(@RequestParam String content) {

        try {

            MediaType mediaType =
                    MediaType.parse("application/json; charset=utf-8");

            String safeContent =
                    escapeJson(content);

            String prompt =
                    "请根据以下商品描述，生成一个吸引人的二手商品标题：" +
                            safeContent;

            String json = "{\n" +
                    "  \"model\": \"qwen-plus\",\n" +
                    "  \"messages\": [\n" +
                    "    {\n" +
                    "      \"role\": \"user\",\n" +
                    "      \"content\": \"" + prompt + "\"\n" +
                    "    }\n" +
                    "  ]\n" +
                    "}";

            RequestBody body =
                    RequestBody.create(json, mediaType);

            Request request =
                    new Request.Builder()
                            .url("https://dashscope.aliyuncs.com/compatible-mode/v1/chat/completions")
                            .post(body)
                            .addHeader("Authorization", "Bearer " + API_KEY)
                            .addHeader("Content-Type", "application/json")
                            .build();

            Response response =
                    client.newCall(request).execute();

            String result =
                    response.body().string();

            JSONObject obj =
                    JSON.parseObject(result);

            JSONArray choices =
                    obj.getJSONArray("choices");

            if (choices == null || choices.isEmpty()) {

                return "AI生成失败";
            }

            JSONObject first =
                    choices.getJSONObject(0);

            JSONObject message =
                    first.getJSONObject("message");

            return message.getString("content");

        } catch (Exception e) {

            e.printStackTrace();

            return "AI异常：" + e.getMessage();
        }
    }

    /**
     * AI识图生成标题（真正视觉模型）
     */
    /**
     * AI识图生成标题
     */
    /**
     * AI识图生成标题
     */
    @GetMapping("/imageTitle")
    public String imageTitle(String imageUrl) {

        try {

            MediaType mediaType =
                    MediaType.parse("application/json; charset=utf-8");

            String prompt =
                    "请识别图片中的商品，并生成一个真实自然的二手商品标题。" +
                            "要求：" +
                            "1. 简短；" +
                            "2. 像闲鱼商品标题；" +
                            "3. 不要说这是图片；" +
                            "4. 尽量识别品牌和型号";

            JSONObject root = new JSONObject();

            root.put("model", "qwen-vl-plus");

            JSONArray messages = new JSONArray();

            JSONObject msg = new JSONObject();

            msg.put("role", "user");

            JSONArray content = new JSONArray();

            // 图片
            JSONObject imageObj = new JSONObject();

            imageObj.put("type", "image_url");

            JSONObject imageUrlObj = new JSONObject();

            imageUrlObj.put("url", imageUrl);

            imageObj.put("image_url", imageUrlObj);

            // 文本
            JSONObject textObj = new JSONObject();

            textObj.put("type", "text");

            textObj.put("text", prompt);

            content.add(imageObj);

            content.add(textObj);

            msg.put("content", content);

            messages.add(msg);

            root.put("messages", messages);

            String json = root.toJSONString();

            RequestBody body =
                    RequestBody.create(json, mediaType);

            Request request =
                    new Request.Builder()
                            .url("https://dashscope.aliyuncs.com/compatible-mode/v1/chat/completions")
                            .post(body)
                            .addHeader("Authorization", "Bearer " + API_KEY)
                            .addHeader("Content-Type", "application/json")
                            .build();

            Response response =
                    client.newCall(request).execute();

            String result =
                    response.body().string();

            System.out.println(result);

            JSONObject obj =
                    JSON.parseObject(result);

            JSONArray choices =
                    obj.getJSONArray("choices");

            if (choices == null || choices.isEmpty()) {

                return "AI识图失败：" + result;
            }

            JSONObject first =
                    choices.getJSONObject(0);

            JSONObject message =
                    first.getJSONObject("message");

            return message.getString("content");

        } catch (Exception e) {

            e.printStackTrace();

            return "AI识图失败：" + e.getMessage();
        }
    }

    /**
     * JSON安全转义
     */
    private String escapeJson(String text) {

        if (text == null) {

            return "";
        }

        return text
                .replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", "\\n")
                .replace("\r", "\\r");
    }
}