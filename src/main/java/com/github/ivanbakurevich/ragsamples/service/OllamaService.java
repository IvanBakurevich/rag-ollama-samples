package com.github.ivanbakurevich.ragsamples.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.github.ivanbakurevich.ragsamples.dto.GenerateRequest;
import com.github.ivanbakurevich.ragsamples.integration.ollama.client.OllamaClient;
import com.github.ivanbakurevich.ragsamples.integration.ollama.dto.internal.OllamaGenerateRequest;
import com.github.ivanbakurevich.ragsamples.integration.ollama.dto.internal.OllamaGenerateResponse;
import com.github.ivanbakurevich.ragsamples.integration.ollama.dto.internal.OllamaModelsResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class OllamaService {

    private final ObjectMapper objectMapper;
    private final OllamaClient ollamaClient;

    @Value("${ollama.model}")
    private String defaultModel;

    public OllamaModelsResponse getAvailableModels() {
        var clientResponse = ollamaClient.getAvailableModels();
        return clientResponse.getBody();
    }

    public OllamaGenerateResponse getGenerateResponse(GenerateRequest generateRequest) {
        String model = Optional.ofNullable(generateRequest.getModel()).orElse(defaultModel);
        OllamaGenerateRequest request = new OllamaGenerateRequest(generateRequest.getPrompt(), model, false);//todo сделать красивее
        var clientResponse = ollamaClient.generatePromptResponse(request);
        return clientResponse.getBody();

    }
}
