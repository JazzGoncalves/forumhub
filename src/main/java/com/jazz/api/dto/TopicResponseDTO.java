package com.jazz.api.dto;

import com.jazz.domain.topic.Topic;
import com.jazz.domain.topic.TopicStatus;
import java.time.LocalDateTime;

public record TopicResponseDTO(
        Long id,
        String titulo,
        String mensagem,
        LocalDateTime dataCriacao,
        TopicStatus status,
        String autor,
        String curso
) {
    public static TopicResponseDTO from(Topic t) {
        return new TopicResponseDTO(
                t.getId(), t.getTitulo(), t.getMensagem(),
                t.getDataCriacao(), t.getStatus(),
                t.getAutor(), t.getCurso()
        );
    }
}
