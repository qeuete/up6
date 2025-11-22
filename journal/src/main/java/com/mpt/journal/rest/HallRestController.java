package com.mpt.journal.rest;

import com.mpt.journal.dto.HallRequestDto;
import com.mpt.journal.dto.HallResponseDto;
import com.mpt.journal.entity.HallEntity;
import com.mpt.journal.service.HallService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.scheduling.annotation.Async;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/halls")
public class HallRestController {

    private final HallService service;

    public HallRestController(HallService service) {
        this.service = service;
    }

    @Async
    @GetMapping
    public Page<HallResponseDto> getAll(@RequestParam(defaultValue = "0") int page,
                                        @RequestParam(defaultValue = "10") int size,
                                        @RequestParam(defaultValue = "") String search) {

        return service.search(search, PageRequest.of(page, size))
                .map(this::toResponse);
    }

    @Async
    @GetMapping("/{id}")
    public HallResponseDto getById(@PathVariable Integer id) {
        return toResponse(service.getById(id));
    }

    @Async
    @PostMapping
    public HallResponseDto create(@Valid @RequestBody HallRequestDto dto) {
        return toResponse(service.saveFromDto(dto));
    }

    @Async
    @PutMapping("/{id}")
    public HallResponseDto update(@PathVariable Integer id,
                                  @Valid @RequestBody HallRequestDto dto) {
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

    private HallResponseDto toResponse(HallEntity e) {
        return new HallResponseDto(
                e.getId(),
                e.getName(),
                e.getTables() != null ? e.getTables().size() : 0,
                e.isDeleted()
        );
    }

}
