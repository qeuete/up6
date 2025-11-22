package com.mpt.journal.rest;

import com.mpt.journal.dto.ClientRequestDto;
import com.mpt.journal.dto.ClientResponseDto;
import com.mpt.journal.entity.ClientEntity;
import com.mpt.journal.service.ClientService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.scheduling.annotation.Async;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/clients")
public class ClientRestController {

    private final ClientService service;

    public ClientRestController(ClientService service) {
        this.service = service;
    }

    @Async
    @GetMapping
    public Page<ClientResponseDto> getAll(@RequestParam(defaultValue = "0") int page,
                                          @RequestParam(defaultValue = "10") int size,
                                          @RequestParam(defaultValue = "") String search) {
        return service.search(search, PageRequest.of(page, size))
                .map(this::toResponse);
    }

    @Async
    @GetMapping("/{id}")
    public ClientResponseDto getById(@PathVariable Integer id) {
        return toResponse(service.getById(id));
    }

    @Async
    @PostMapping
    public ClientResponseDto create(@Valid @RequestBody ClientRequestDto dto) {
        return toResponse(service.saveFromDto(dto));
    }

    @Async
    @PutMapping("/{id}")
    public ClientResponseDto update(@PathVariable Integer id,
                                    @Valid @RequestBody ClientRequestDto dto) {
        return toResponse(service.updateFromDto(id, dto));
    }

    @Async
    @DeleteMapping("/{id}")
    public void deleteLogical(@PathVariable Integer id) {
        service.deleteLogical(id);
    }

    @Async
    @DeleteMapping("/{id}/hard")
    public void deletePhysical(@PathVariable Integer id) {
        service.deletePhysical(id);
    }

    private ClientResponseDto toResponse(ClientEntity e) {
        return new ClientResponseDto(
                e.getId(),
                e.getLastName(),
                e.getFirstName(),
                e.getMiddleName(),
                e.getPhone(),
                e.isDeleted()
        );
    }
}
