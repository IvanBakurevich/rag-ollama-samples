package com.github.ivanbakurevich.ragsamples.integration.ollama.dto.internal;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotNull;

public record OllamaGenerateRequest(
        @NotNull(message = "Prompt is required")
        @JsonProperty("prompt") String prompt,
        @JsonProperty("model") String model,
        @JsonProperty("stream") Boolean stream//todo default false
) {
}
