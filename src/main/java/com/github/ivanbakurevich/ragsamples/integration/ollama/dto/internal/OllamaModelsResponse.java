package com.github.ivanbakurevich.ragsamples.integration.ollama.dto.internal;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
//import com.fasterxml.jackson.datatype.jsr310.deser.OffsetDateTimeDeserializer;

import java.time.OffsetDateTime;
import java.util.List;

public record OllamaModelsResponse(
        @JsonProperty("models") List<Model> models
) {

    public record Model(
            @JsonProperty("name") String name,
            @JsonProperty("model") String model,

            @JsonProperty("modified_at")
//            @JsonDeserialize(using = OffsetDateTimeDeserializer.class)
            OffsetDateTime modifiedAt,

            @JsonProperty("size") Long size,
            @JsonProperty("digest") String digest,
            @JsonProperty("details") Details details
    ) {}

    public record Details(
            @JsonProperty("format") String format,
            @JsonProperty("family") String family,
//            @JsonProperty("parent_model") String parentModel,
            @JsonProperty("families") List<String> families,

            @JsonProperty("parameter_size")
            String parameterSize,

            @JsonProperty("quantization_level")
            String quantizationLevel
    ) {}
}
