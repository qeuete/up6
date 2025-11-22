package com.mpt.journal.service.impl;

import com.mpt.journal.dto.TableRequestDto;
import com.mpt.journal.entity.HallEntity;
import com.mpt.journal.entity.TableRestaurantEntity;
import com.mpt.journal.entity.WaiterEntity;
import com.mpt.journal.repository.HallRepository;
import com.mpt.journal.repository.TableRestaurantRepository;
import com.mpt.journal.repository.WaiterRepository;
import com.mpt.journal.service.TableRestaurantService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class TableRestaurantServiceImpl implements TableRestaurantService {

    private final TableRestaurantRepository repo;
    private final HallRepository hallRepo;
    private final WaiterRepository waiterRepo;

    public TableRestaurantServiceImpl(TableRestaurantRepository repo, HallRepository hallRepo, WaiterRepository waiterRepo) {
        this.repo = repo;
        this.hallRepo = hallRepo;
        this.waiterRepo = waiterRepo;
    }

    @Override
    public Page<TableRestaurantEntity> getAll(Pageable pageable) {
        return repo.findAllByDeletedFalse(pageable);
    }

    @Override
    public Page<TableRestaurantEntity> search(String keyword, Pageable pageable) {
        return search(keyword, pageable, false);
    }

    // Новый метод: поиск с учётом showDeleted
    @Override
    public Page<TableRestaurantEntity> search(String keyword, Pageable pageable, boolean showDeleted) {
        if (keyword == null) keyword = "";

        if (showDeleted) {
            return repo.searchIncludingDeleted(keyword, pageable);
        } else {
            return repo.searchActive(keyword, pageable);
        }
    }

    @Override
    public TableRestaurantEntity getById(Integer id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public void save(TableRestaurantEntity entity) {
        repo.save(entity);
    }
// ==========================
    //      УДАЛЕНИЕ/ВОССТАНОВЛЕНИЕ
    // ==========================

    @Override
    public void deleteLogical(Integer id) {
        repo.findById(id).ifPresent(t -> {
            t.setDeleted(true);
            repo.save(t);
        });
    }

    @Override
    public void restore(Integer id) {
        repo.findById(id).ifPresent(t -> {
            t.setDeleted(false);
            repo.save(t);
        });
    }

    @Override
    public void deletePhysical(Integer id) {
        repo.deleteById(id);
    }

    // ==========================
    //         DTO: CREATE
    // ==========================

    @Override
    public TableRestaurantEntity saveFromDto(TableRequestDto dto) {

        HallEntity hall = hallRepo.findById(dto.hallId())
                .orElseThrow(() -> new RuntimeException("Hall not found"));

        WaiterEntity waiter = waiterRepo.findById(dto.waiterId())
                .orElseThrow(() -> new RuntimeException("Waiter not found"));

        TableRestaurantEntity t = new TableRestaurantEntity();
        t.setTableNumber(dto.tableNumber());
        t.setSeats(dto.seats());
        t.setHall(hall);
        t.setWaiter(waiter);

        return repo.save(t);
    }

    // ==========================
    //         DTO: UPDATE
    // ==========================

    @Override
    public TableRestaurantEntity updateFromDto(Integer id, TableRequestDto dto) {

        TableRestaurantEntity t = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Table not found"));

        HallEntity hall = hallRepo.findById(dto.hallId())
                .orElseThrow(() -> new RuntimeException("Hall not found"));

        WaiterEntity waiter = waiterRepo.findById(dto.waiterId())
                .orElseThrow(() -> new RuntimeException("Waiter not found"));

        t.setTableNumber(dto.tableNumber());
        t.setSeats(dto.seats());
        t.setHall(hall);
        t.setWaiter(waiter);

        return repo.save(t);
    }

}
