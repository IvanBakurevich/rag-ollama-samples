package com.github.ivanbakurevich.ragsamples.integration.ollama.client;

import com.github.ivanbakurevich.ragsamples.integration.ollama.dto.internal.OllamaGenerateRequest;
import com.github.ivanbakurevich.ragsamples.integration.ollama.dto.internal.OllamaGenerateResponse;
import com.github.ivanbakurevich.ragsamples.integration.ollama.dto.internal.OllamaModelsResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import static com.github.ivanbakurevich.ragsamples.integration.ollama.dto.Constants.GENERATE_PROMPT_RESPONSE;
import static com.github.ivanbakurevich.ragsamples.integration.ollama.dto.Constants.GET_AVAILABLE_MODELS_PATH;

/**
 * <a href="https://docs.ollama.com/api/introduction">ollama api</a>
 */
@FeignClient("ollama-api")
public interface OllamaClient {

    @GetMapping(GET_AVAILABLE_MODELS_PATH)
    ResponseEntity<OllamaModelsResponse> getAvailableModels();

    @PostMapping(GENERATE_PROMPT_RESPONSE)
    ResponseEntity<OllamaGenerateResponse> generatePromptResponse(@RequestBody OllamaGenerateRequest generateRequest);
}
