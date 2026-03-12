package com.knowledge.back.controller;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.knowledge.back.common.Result;
import com.knowledge.back.entity.Model;
import com.knowledge.back.repository.ModelRepository;
import com.knowledge.back.service.OllamaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/models")
public class ModelController {

    @Autowired
    private ModelRepository modelRepository;

    @Autowired
    private OllamaService ollamaService;

    @GetMapping
    public Result<PageInfo<Model>> getModels(
            @RequestParam(defaultValue = "1") int pageNum,
            @RequestParam(defaultValue = "10") int pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<Model> models = modelRepository.findAll();
        PageInfo<Model> pageInfo = new PageInfo<>(models);
        return Result.success(pageInfo);
    }

    @GetMapping("/ollama")
    public Result<List<Map<String, Object>>> getOllamaModels() {
        if (!ollamaService.checkConnection()) {
            return Result.error("Ollama服务未启动");
        }
        List<Map<String, Object>> models = ollamaService.getModels();
        return Result.success(models);
    }

    @PostMapping("/sync")
    public Result<String> syncModels() {
        if (!ollamaService.checkConnection()) {
            return Result.error("Ollama服务未启动");
        }

        List<Map<String, Object>> ollamaModels = ollamaService.getModels();
        for (Map<String, Object> modelData : ollamaModels) {
            String name = (String) modelData.get("name");
            Model model = modelRepository.findById(name).orElse(new Model());
            model.setName(name);
            model.setSize(((Number) modelData.get("size")).longValue());

            Object modifiedAt = modelData.get("modified_at");
            if (modifiedAt != null) {
                try {
                    model.setModifiedAt(LocalDateTime.parse(((String) modifiedAt).replace("Z", "")));
                } catch (Exception e) {
                    model.setModifiedAt(LocalDateTime.now());
                }
            }

            Object digest = modelData.get("digest");
            if (digest != null) {
                model.setDigest((String) digest);
            }

            modelRepository.save(model);
        }

        return Result.success("同步成功");
    }

    @DeleteMapping("/{name}")
    public Result<String> deleteModel(@PathVariable String name) {
        if (!modelRepository.existsById(name)) {
            return Result.error(404, "模型不存在");
        }
        modelRepository.deleteById(name);
        return Result.success("删除成功");
    }
}
