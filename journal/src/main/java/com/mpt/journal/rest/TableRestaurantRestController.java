package com.mpt.journal.rest;

import com.mpt.journal.dto.TableRequestDto;
import com.mpt.journal.dto.TableResponseDto;
import com.mpt.journal.entity.TableRestaurantEntity;
import com.mpt.journal.service.TableRestaurantService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.scheduling.annotation.Async;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tables")
public class TableRestaurantRestController {

    private final TableRestaurantService service;

    public TableRestaurantRestController(TableRestaurantService service) {
        this.service = service;
    }

    @Async
    @GetMapping
    public Page<TableResponseDto> getAll(@RequestParam(defaultValue = "0") int page,
                                         @RequestParam(defaultValue = "10") int size,
                                         @RequestParam(defaultValue = "") String search) {
        return service.search(search, PageRequest.of(page, size))
                .map(this::toResponse);
    }

    @Async
    @GetMapping("/{id}")
    public TableResponseDto getById(@PathVariable Integer id) {
        return toResponse(service.getById(id));
    }

    @Async
    @PostMapping
    public TableResponseDto create(@Valid @RequestBody TableRequestDto dto) {
        return toResponse(service.saveFromDto(dto));
    }

    @Async
    @PutMapping("/{id}")
    public TableResponseDto update(@PathVariable Integer id,
                                   @Valid @RequestBody TableRequestDto dto) {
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

    private TableResponseDto toResponse(TableRestaurantEntity e) {
        return new TableResponseDto(
                e.getId(),
                e.getTableNumber(),
                e.getSeats(),
                e.getHall() != null ? e.getHall().getId() : null,
                e.getWaiter() != null ? e.getWaiter().getId() : null,
                e.isDeleted()
        );
    }
}
