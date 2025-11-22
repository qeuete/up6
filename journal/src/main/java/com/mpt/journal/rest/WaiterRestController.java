package com.mpt.journal.rest;

import com.mpt.journal.dto.WaiterRequestDto;
import com.mpt.journal.dto.WaiterResponseDto;
import com.mpt.journal.entity.WaiterEntity;
import com.mpt.journal.service.WaiterService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.scheduling.annotation.Async;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/waiters")
public class WaiterRestController {

    private final WaiterService service;

    public WaiterRestController(WaiterService service) {
        this.service = service;
    }

    @Async
    @GetMapping
    public Page<WaiterResponseDto> getAll(@RequestParam(defaultValue = "0") int page,
                                          @RequestParam(defaultValue = "10") int size,
                                          @RequestParam(defaultValue = "") String search) {

        return service.search(search, PageRequest.of(page, size))
                .map(this::toResponse);
    }

    @Async
    @GetMapping("/{id}")
    public WaiterResponseDto getById(@PathVariable Integer id) {
        return toResponse(service.getById(id));
    }

    @Async
    @PostMapping
    public WaiterResponseDto create(@Valid @RequestBody WaiterRequestDto dto) {
        return toResponse(service.saveFromDto(dto));
    }

    @Async
    @PutMapping("/{id}")
    public WaiterResponseDto update(@PathVariable Integer id,
                                    @Valid @RequestBody WaiterRequestDto dto) {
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

    private WaiterResponseDto toResponse(WaiterEntity e) {
        return new WaiterResponseDto(
                e.getId(),
                e.getFullName(),
                e.isDeleted()
        );
    }
}
