package com.knowledge.back.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class OllamaService {

    private static final Logger logger = LoggerFactory.getLogger(OllamaService.class);
    private static final String OLLAMA_BASE_URL = "http://localhost:11434";
    private static final String MODEL_NAME = "qwen3:4b";

    private final ObjectMapper objectMapper;

    public OllamaService() {
        this.objectMapper = new ObjectMapper();
    }

    public String chat(String prompt) {
        try {
            Map<String, Object> userMessage = new HashMap<>();
            userMessage.put("role", "user");
            userMessage.put("content", prompt);

            List<Object> messages = new ArrayList<>();
            messages.add(userMessage);

            Map<String, Object> requestBody = new HashMap<>();
            requestBody.put("model", MODEL_NAME);
            requestBody.put("messages", messages);
            requestBody.put("stream", false);

            String jsonBody = objectMapper.writeValueAsString(requestBody);
            return sendPostRequest("/api/chat", jsonBody);
        } catch (Exception e) {
            logger.error("Ollama调用异常", e);
            return "调用AI服务异常: " + e.getMessage();
        }
    }

    public String generate(String prompt) {
        try {
            Map<String, Object> requestBody = new HashMap<>();
            requestBody.put("model", MODEL_NAME);
            requestBody.put("prompt", prompt);
            requestBody.put("stream", false);

            String jsonBody = objectMapper.writeValueAsString(requestBody);
            return sendPostRequest("/api/generate", jsonBody);
        } catch (Exception e) {
            logger.error("Ollama调用异常", e);
            return "调用AI服务异常: " + e.getMessage();
        }
    }

    private String sendPostRequest(String endpoint, String jsonBody) throws Exception {
        URL url = new URL(OLLAMA_BASE_URL + endpoint);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("POST");
        conn.setRequestProperty("Content-Type", "application/json");
        conn.setDoOutput(true);
        conn.setConnectTimeout(30000);
        conn.setReadTimeout(300000);

        try (OutputStream os = conn.getOutputStream()) {
            byte[] input = jsonBody.getBytes(StandardCharsets.UTF_8);
            os.write(input, 0, input.length);
        }

        int responseCode = conn.getResponseCode();
        if (responseCode == HttpURLConnection.HTTP_OK) {
            StringBuilder response = new StringBuilder();
            try (BufferedReader br = new BufferedReader(
                    new InputStreamReader(conn.getInputStream(), StandardCharsets.UTF_8))) {
                String line;
                while ((line = br.readLine()) != null) {
                    response.append(line);
                }
            }

            Map<String, Object> responseMap = objectMapper.readValue(response.toString(), Map.class);

            if (endpoint.contains("/chat")) {
                Map<String, Object> message = (Map<String, Object>) responseMap.get("message");
                return (String) message.get("content");
            } else {
                return (String) responseMap.get("response");
            }
        } else {
            logger.error("Ollama调用失败: {} - {}", responseCode, conn.getResponseMessage());
            return "调用AI服务失败: " + responseCode;
        }
    }

    public boolean checkConnection() {
        try {
            URL url = new URL(OLLAMA_BASE_URL);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
            conn.setConnectTimeout(5000);
            conn.setReadTimeout(5000);
            int responseCode = conn.getResponseCode();
            return responseCode == HttpURLConnection.HTTP_OK || responseCode == HttpURLConnection.HTTP_BAD_REQUEST;
        } catch (Exception e) {
            logger.warn("Ollama服务连接检查失败: {}", e.getMessage());
            return false;
        }
    }

    public List<Map<String, Object>> getModels() {
        try {
            URL url = new URL(OLLAMA_BASE_URL + "/api/tags");
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
            conn.setConnectTimeout(10000);
            conn.setReadTimeout(30000);

            int responseCode = conn.getResponseCode();
            if (responseCode == HttpURLConnection.HTTP_OK) {
                StringBuilder response = new StringBuilder();
                try (BufferedReader br = new BufferedReader(
                        new InputStreamReader(conn.getInputStream(), StandardCharsets.UTF_8))) {
                    String line;
                    while ((line = br.readLine()) != null) {
                        response.append(line);
                    }
                }

                Map<String, Object> responseMap = objectMapper.readValue(response.toString(), Map.class);
                List<Map<String, Object>> models = (List<Map<String, Object>>) responseMap.get("models");
                return models != null ? models : new ArrayList<>();
            }
            return new ArrayList<>();
        } catch (Exception e) {
            logger.error("获取模型列表失败", e);
            return new ArrayList<>();
        }
    }
}
