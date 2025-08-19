package com.jazz.domain.topic;

import com.jazz.api.dto.*;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TopicService {

    private final TopicRepository repo;

    public TopicService(TopicRepository repo) {
        this.repo = repo;
    }

    @Transactional
    public TopicResponseDTO criar(TopicCreateDTO dto) {
        if (repo.existsByTituloAndMensagem(dto.titulo(), dto.mensagem()))
            throw new IllegalArgumentException("Tópico duplicado (mesmo título e mensagem).");

        Topic t = Topic.builder()
                .titulo(dto.titulo())
                .mensagem(dto.mensagem())
                .autor(dto.autor())
                .curso(dto.curso())
                .build();

        return TopicResponseDTO.from(repo.save(t));
    }

    @Transactional(readOnly = true)
    public Page<TopicResponseDTO> listar(Pageable pageable, String curso) {
        Sort sort = Sort.by(Sort.Direction.ASC, "dataCriacao");
        Pageable p = PageRequest.of(pageable.getPageNumber(), pageable.getPageSize(), sort);
        Page<Topic> page = (curso == null || curso.isBlank())
                ? repo.findAll(p)
                : repo.findByCursoIgnoreCase(curso, p);
        return page.map(TopicResponseDTO::from);
    }

    @Transactional(readOnly = true)
    public TopicResponseDTO detalhar(Long id) {
        Topic t = repo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Tópico não encontrado"));
        return TopicResponseDTO.from(t);
    }

    @Transactional
    public TopicResponseDTO atualizar(Long id, TopicUpdateDTO dto) {
        Topic t = repo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Tópico não encontrado"));

        if (!t.getTitulo().equals(dto.titulo()) || !t.getMensagem().equals(dto.mensagem())) {
            if (repo.existsByTituloAndMensagem(dto.titulo(), dto.mensagem()))
                throw new IllegalArgumentException("Tópico duplicado (mesmo título e mensagem).");
        }

        t.setTitulo(dto.titulo());
        t.setMensagem(dto.mensagem());
        t.setAutor(dto.autor());
        t.setCurso(dto.curso());
        t.setStatus(dto.status());

        return TopicResponseDTO.from(t);
    }

    @Transactional
    public void excluir(Long id) {
        if (!repo.existsById(id))
            throw new EntityNotFoundException("Tópico não encontrado");
        repo.deleteById(id);
    }
}
