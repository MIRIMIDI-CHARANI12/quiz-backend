package com.quiz.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/api/ai")
@CrossOrigin(origins = "http://localhost:5173")
public class AIController {

    @Value("${gemini.api.key}")
    private String geminiKey;

    @PostMapping("/hint")
    public ResponseEntity<?> getHint(@RequestBody Map<String, String> body) {
        String code = body.get("code");
        String url = "https://generativelanguage.googleapis.com/v1beta/models/gemini-2.0-flash:generateContent?key=" + geminiKey;

        String prompt = "You are a Java tutor. Review this code, point out bugs, give hints only (no full solution), keep it under 180 words:\n\n" + code;

        Map<String, Object> request = Map.of(
            "contents", List.of(Map.of("parts", List.of(Map.of("text", prompt))))
        );

        RestTemplate rt = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        ResponseEntity<Map> response = rt.postForEntity(url, new HttpEntity<>(request, headers), Map.class);

        try {
            var candidates = (List<?>) response.getBody().get("candidates");
            var content = (Map<?, ?>) ((Map<?, ?>) candidates.get(0)).get("content");
            var parts = (List<?>) content.get("parts");
            String hint = (String) ((Map<?, ?>) parts.get(0)).get("text");
            return ResponseEntity.ok(Map.of("hint", hint));
        } catch (Exception e) {
            return ResponseEntity.status(500).body(Map.of("hint", "Could not get hint."));
        }
    }
}