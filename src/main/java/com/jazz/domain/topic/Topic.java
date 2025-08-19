package com.jazz.domain.topic;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "topicos",
        uniqueConstraints = @UniqueConstraint(name="uk_titulo_mensagem", columnNames={"titulo","mensagem"}))
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Topic {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false, length=200)
    private String titulo;

    @Column(nullable=false, columnDefinition = "text")
    private String mensagem;

    @Column(name="data_criacao", nullable=false)
    private LocalDateTime dataCriacao;

    @Enumerated(EnumType.STRING)
    @Column(nullable=false)
    private TopicStatus status;

    @Column(nullable=false, length=120)
    private String autor;

    @Column(nullable=false, length=120)
    private String curso;

    @PrePersist
    void prePersist() {
        if (dataCriacao == null) dataCriacao = LocalDateTime.now();
        if (status == null) status = TopicStatus.ABERTO;
    }
}
