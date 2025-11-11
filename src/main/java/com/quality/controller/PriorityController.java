package com.quality.controller;

import com.quality.config.ExampleConstants;
import com.quality.config.documentation.*;
import com.quality.dto.PriorityDTO;
import com.quality.model.Priority;
import com.quality.service.implement.PriorityServiceImplement;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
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
@Tag(name = "Prioridades", description = "Endpoints para la gestión de prioridades con manejo integral de errores")
public class PriorityController {
    private final PriorityServiceImplement service;
    @Qualifier("defaultMapper")
    private final ModelMapper mapper;

    @GetMapping
    @GetAllOperation(
            resource = "Priority",
            resourcePath = ExampleConstants.PRIORITIES_PATH,
            summary = "Obtener todas las prioridades",
            description = "Obtiene la lista completa de todas las prioridades registradas."
    )
    @ApiResponse(
            responseCode = "200",
            description = "Lista de prioridades obtenida exitosamente",
            content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = PriorityDTO.class),
                    examples = @ExampleObject(
                            name = "priorityList",
                            summary = "Lista de prioridades",
                            description = "Ejemplo de respuesta mostrando múltiples objetos de prioridad",
                            value = ExampleConstants.PRIORITY_LIST_EXAMPLE
                    )
            )
    )
    public ResponseEntity<List<PriorityDTO>> findAll() {
        List<PriorityDTO> list = service.findAll().stream().map(this::convertToDto).collect(Collectors.toList());
        return new ResponseEntity<>(list, OK);
    }

    @GetMapping("/{id}")
    @GetByIdOperation(
            resource = "Priority",
            resourcePath = ExampleConstants.PRIORITIES_PATH,
            summary = "Obtener prioridad por ID",
            description = "Obtiene una prioridad específica mediante su identificador único."
    )
    @ApiResponse(
            responseCode = "200",
            description = "Prioridad obtenida exitosamente",
            content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = PriorityDTO.class),
                    examples = @ExampleObject(
                            name = "prioritySingle",
                            summary = "Objeto de prioridad único",
                            description = "Ejemplo de respuesta para la operación GET por ID",
                            value = ExampleConstants.PRIORITY_GET_EXAMPLE
                    )
            )
    )
    public ResponseEntity<PriorityDTO> findById(
            @Parameter(
                    description = "Identificador único de la prioridad a obtener",
                    required = true,
                    example = "1"
            ) @PathVariable("id") Integer id) {
        Priority obj = service.findById(id);
        return new ResponseEntity<>(this.convertToDto(obj), OK);
    }

    @PostMapping
    @PostOperation(
            resource = "Priority",
            resourcePath = ExampleConstants.PRIORITIES_PATH,
            summary = "Crear una nueva prioridad",
            description = "Crea una nueva prioridad. El nombre debe ser único. Retorna 201 Created con el header Location apuntando al nuevo recurso."
    )
    @ApiResponse(
            responseCode = "201",
            description = "Prioridad creada exitosamente. El header Location contiene la URI del nuevo recurso."
    )
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "Datos de la prioridad a crear. El campo ID se genera automáticamente y no debe proporcionarse.",
            required = true,
            content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = PriorityDTO.class),
                    examples = @ExampleObject(
                            name = "createPriority",
                            summary = "Solicitud de creación de prioridad",
                            description = "Ejemplo de cuerpo de solicitud para la operación POST (sin ID)",
                            value = ExampleConstants.PRIORITY_POST_EXAMPLE
                    )
            )
    )
    public ResponseEntity<Void> save(@Valid @RequestBody PriorityDTO dto) {
        Priority obj = service.save(convertToEntity(dto));
        URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}")
                .buildAndExpand(obj.getIdPriority()).toUri();
        return ResponseEntity.created(location).build();
    }

    @PutMapping("/{id}")
    @PutOperation(
            resource = "Priority",
            resourcePath = ExampleConstants.PRIORITIES_PATH,
            summary = "Actualizar una prioridad existente",
            description = "Actualiza una prioridad por ID. El nombre debe permanecer único. Retorna el objeto de prioridad actualizado."
    )
    @ApiResponse(
            responseCode = "200",
            description = "Prioridad actualizada exitosamente",
            content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = PriorityDTO.class),
                    examples = @ExampleObject(
                            name = "updatedPriority",
                            summary = "Objeto de prioridad actualizado",
                            description = "Ejemplo de respuesta después de una operación PUT exitosa",
                            value = ExampleConstants.PRIORITY_GET_EXAMPLE
                    )
            )
    )
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "Datos de la prioridad a actualizar. El ID en el cuerpo será ignorado; se usa el ID de la ruta.",
            required = true,
            content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = PriorityDTO.class),
                    examples = @ExampleObject(
                            name = "updatePriority",
                            summary = "Solicitud de actualización de prioridad",
                            description = "Ejemplo de cuerpo de solicitud para la operación PUT (el ID se tomará de la ruta)",
                            value = ExampleConstants.PRIORITY_POST_EXAMPLE
                    )
            )
    )
    public ResponseEntity<PriorityDTO> update(
            @Parameter(
                    description = "Identificador único de la prioridad a actualizar",
                    required = true,
                    example = "1"
            ) @PathVariable("id") Integer id,
            @Valid @RequestBody PriorityDTO dto) {
        dto.setIdPriority(id);
        Priority obj = service.update(convertToEntity(dto), id);
        return new ResponseEntity<>(convertToDto(obj), OK);
    }

    @DeleteMapping("/{id}")
    @DeleteOperation(
            resource = "Priority",
            resourcePath = ExampleConstants.PRIORITIES_PATH,
            summary = "Eliminar una prioridad",
            description = "Elimina una prioridad por ID. Retorna 204 No Content tras una eliminación exitosa."
    )
    public ResponseEntity<Void> delete(
            @Parameter(
                    description = "Identificador único de la prioridad a eliminar",
                    required = true,
                    example = "1"
            ) @PathVariable("id") Integer id) {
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
