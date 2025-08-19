package com.jazz.domain.topic;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TopicRepository extends JpaRepository<Topic, Long> {
    boolean existsByTituloAndMensagem(String titulo, String mensagem);
    Page<Topic> findByCursoIgnoreCase(String curso, Pageable pageable);
}
