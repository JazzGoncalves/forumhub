package com.jazz.api;

import com.jazz.api.dto.*;
import com.jazz.domain.topic.TopicService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/topicos")
public class TopicController {

    private final TopicService service;

    public TopicController(TopicService service) {
        this.service = service;
    }

    @PostMapping
    public TopicResponseDTO criar(@RequestBody @Valid TopicCreateDTO dto) {
        return service.criar(dto);
    }

    @GetMapping
    public Page<TopicResponseDTO> listar(
            @PageableDefault(size = 10, sort = "dataCriacao") org.springframework.data.domain.Pageable pageable,
            @RequestParam(required = false) String curso) {
        return service.listar(pageable, curso);
    }

    @GetMapping("/{id}")
    public TopicResponseDTO detalhar(@PathVariable Long id) {
        return service.detalhar(id);
    }

    @PutMapping("/{id}")
    public TopicResponseDTO atualizar(@PathVariable Long id, @RequestBody @Valid TopicUpdateDTO dto) {
        return service.atualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    public void excluir(@PathVariable Long id) {
        service.excluir(id);
    }
}
