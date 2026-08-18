package com.example.bai1;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.Environment;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/incident")
public class SystemConfigController {

    private final Environment environment;

    // Đọc model name linh hoạt từ một trong hai key cấu hình tương ứng với profile active
    @Value("${spring.ai.ollama.chat.options.model:${spring.ai.openai.chat.options.model:N/A}}")
    private String activeModelName;

    public SystemConfigController(Environment environment) {
        this.environment = environment;
    }

    /**
     * Endpoint đối soát cấu hình profile và LLM model hiện tại đang hoạt động
     */
    @GetMapping("/config")
    public ResponseEntity<Map<String, Object>> getSystemConfig() {
        Map<String, Object> configInfo = new HashMap<>();

        String[] activeProfiles = environment.getActiveProfiles();
        String currentProfile = activeProfiles.length > 0 ? activeProfiles[0] : "default";

        configInfo.put("applicationName", environment.getProperty("spring.application.name"));
        configInfo.put("activeProfile", currentProfile);
        configInfo.put("activeLlmModel", activeModelName);
        configInfo.put("status", "UP");

        return ResponseEntity.ok(configInfo);
    }
}