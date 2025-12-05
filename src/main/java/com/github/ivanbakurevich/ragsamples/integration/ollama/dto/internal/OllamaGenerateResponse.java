package com.github.ivanbakurevich.ragsamples.integration.ollama.dto.internal;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.OffsetDateTime;

public record OllamaGenerateResponse(
        @JsonProperty("model") String model,

        @JsonProperty("created_at")
        OffsetDateTime createdAt,

        @JsonProperty("response") String response,
        @JsonProperty("done") boolean done,

        @JsonProperty("done_reason")
        String doneReason,

        @JsonProperty("total_duration")
        long totalDuration,

        @JsonProperty("load_duration")
        long loadDuration,

        @JsonProperty("prompt_eval_count")
        int promptEvalCount,

        @JsonProperty("prompt_eval_duration")
        long promptEvalDuration,

        @JsonProperty("eval_count")
        int evalCount,

        @JsonProperty("eval_duration")
        long evalDuration
) {
}
