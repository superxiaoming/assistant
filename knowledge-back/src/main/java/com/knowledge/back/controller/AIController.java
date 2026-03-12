package com.knowledge.back.controller;

import com.knowledge.back.common.Result;
import com.knowledge.back.service.OllamaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/ai")
public class AIController {

    @Autowired
    private OllamaService ollamaService;

    @PostMapping("/chat")
    public Result<String> chat(@RequestBody Map<String, String> request) {
        String prompt = request.get("prompt");
        if (prompt == null || prompt.trim().isEmpty()) {
            return Result.error("prompt不能为空");
        }

        if (!ollamaService.checkConnection()) {
            return Result.error("AI服务未启动，请确保Ollama服务正在运行");
        }

        String response = ollamaService.chat(prompt);
        return Result.success(response);
    }

    @PostMapping("/generate")
    public Result<String> generate(@RequestBody Map<String, String> request) {
        String prompt = request.get("prompt");
        if (prompt == null || prompt.trim().isEmpty()) {
            return Result.error("prompt不能为空");
        }

        if (!ollamaService.checkConnection()) {
            return Result.error("AI服务未启动，请确保Ollama服务正在运行");
        }

        String response = ollamaService.generate(prompt);
        return Result.success(response);
    }

    @GetMapping("/status")
    public Result<Boolean> status() {
        boolean connected = ollamaService.checkConnection();
        return Result.success(connected);
    }
}
