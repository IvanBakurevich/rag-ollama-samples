package com.github.ivanbakurevich.ragsamples.controller;

import com.github.ivanbakurevich.ragsamples.dto.GenerateRequest;
import com.github.ivanbakurevich.ragsamples.integration.ollama.dto.internal.OllamaGenerateResponse;
import com.github.ivanbakurevich.ragsamples.integration.ollama.dto.internal.OllamaModelsResponse;
import com.github.ivanbakurevich.ragsamples.service.OllamaService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/v1/ollama")
@RequiredArgsConstructor
@Slf4j
public class OllamaController {

    private final OllamaService ollamaService;

    @GetMapping("/models")
    public OllamaModelsResponse getAvailableModels() {
        OllamaModelsResponse result = ollamaService.getAvailableModels();
        log.info(result.toString());
        return result;
    }

    @PostMapping ("/generate")
    OllamaGenerateResponse generatePromptResponse(@RequestBody GenerateRequest request) {
        OllamaGenerateResponse generateResponse = ollamaService.getGenerateResponse(request);
        log.info(generateResponse.toString());
        return generateResponse;
    }

}
