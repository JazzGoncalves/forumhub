package com.jazz.api.dto;

import jakarta.validation.constraints.NotBlank;

public record TopicCreateDTO(
        @NotBlank String titulo,
        @NotBlank String mensagem,
        @NotBlank String autor,
        @NotBlank String curso
) {}
