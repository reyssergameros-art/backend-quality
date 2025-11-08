package com.quality.controller;

import com.quality.dto.PriorityDTO;
import com.quality.model.Priority;
import com.quality.service.implement.PriorityServiceImplement;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.stream.Collectors;

import static org.springframework.http.HttpStatus.NO_CONTENT;
import static org.springframework.http.HttpStatus.OK;

@RestController
@RequestMapping("/priorities")
@RequiredArgsConstructor
public class PriorityController {
    private final PriorityServiceImplement service;
    @Qualifier("defaultMapper")
    private final ModelMapper mapper;

    @GetMapping
    public ResponseEntity<List<PriorityDTO>> findAll() {
        List<PriorityDTO> list = service.findAll().stream().map(this::convertToDto).collect(Collectors.toList());
        return new ResponseEntity<>(list, OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PriorityDTO> findById(@PathVariable("id") Integer id) {
        Priority obj = service.findById(id);
        return new ResponseEntity<>(this.convertToDto(obj), OK);
    }

    @PostMapping
    public ResponseEntity<Void> save(@Valid @RequestBody PriorityDTO dto) {
        Priority obj = service.save(convertToEntity(dto));
        URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(obj.getIdPriority()).toUri();
        return ResponseEntity.created(location).build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<PriorityDTO> update(@PathVariable("id") Integer id, @Valid @RequestBody PriorityDTO dto) {
        dto.setIdPriority(id);
        Priority obj = service.update(convertToEntity(dto), id);
        return new ResponseEntity<>(convertToDto(obj), OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Integer id) {
        service.delete(id);
        return new ResponseEntity<>(NO_CONTENT);
    }

    private PriorityDTO convertToDto(Priority obj) {
        return mapper.map(obj, PriorityDTO.class);
    }

    private Priority convertToEntity(PriorityDTO dto) {
        return mapper.map(dto, Priority.class);
    }
}
