package com.github.ivanbakurevich.ragsamples.dto;

import lombok.Data;

@Data
public class GenerateRequest {
    private String prompt;
    private String model;
    private boolean stream = false;
}
