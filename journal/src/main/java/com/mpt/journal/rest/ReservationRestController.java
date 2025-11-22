package com.mpt.journal.rest;

import com.mpt.journal.dto.ReservationRequestDto;
import com.mpt.journal.dto.ReservationResponseDto;
import com.mpt.journal.entity.ReservationEntity;
import com.mpt.journal.service.ReservationService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.scheduling.annotation.Async;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/reservations")
public class ReservationRestController {

    private final ReservationService service;

    public ReservationRestController(ReservationService service) {
        this.service = service;
    }

    @Async
    @GetMapping
    public Page<ReservationResponseDto> getAll(@RequestParam(defaultValue = "0") int page,
                                               @RequestParam(defaultValue = "10") int size,
                                               @RequestParam(defaultValue = "") String search) {
        return service.search(search, PageRequest.of(page, size))
                .map(this::toResponse);
    }

    @Async
    @GetMapping("/{id}")
    public ReservationResponseDto getById(@PathVariable Integer id) {
        return toResponse(service.getById(id));
    }

    @Async
    @PostMapping
    public ReservationResponseDto create(@Valid @RequestBody ReservationRequestDto dto) {
        return toResponse(service.saveFromDto(dto));
    }

    @Async
    @PutMapping("/{id}")
    public ReservationResponseDto update(@PathVariable Integer id,
                                         @Valid @RequestBody ReservationRequestDto dto) {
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

    private ReservationResponseDto toResponse(ReservationEntity e) {
        return new ReservationResponseDto(
                e.getId(),
                e.getClient() != null ? e.getClient().getId() : null,
                e.getTable() != null ? e.getTable().getId() : null,
                e.getStartTime(),
                e.getEndTime(),
                e.getGuestsCount(),
                e.getStatus(),
                e.isDeleted()
        );
    }
}