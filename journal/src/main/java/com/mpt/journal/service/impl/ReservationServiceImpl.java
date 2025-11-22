package com.mpt.journal.service.impl;

import com.mpt.journal.dto.ReservationRequestDto;
import com.mpt.journal.entity.ClientEntity;
import com.mpt.journal.repository.ClientRepository;
import com.mpt.journal.repository.TableRestaurantRepository;
import com.mpt.journal.entity.ReservationEntity;
import com.mpt.journal.entity.TableRestaurantEntity;
import com.mpt.journal.repository.ReservationRepository;
import com.mpt.journal.service.ReservationService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class ReservationServiceImpl implements ReservationService {

    private final ReservationRepository repo;
    private final ClientRepository clientRepo;
    private final TableRestaurantRepository tableRepo;

    public ReservationServiceImpl(
            ReservationRepository repo,
            ClientRepository clientRepo,
            TableRestaurantRepository tableRepo
    ) {
        this.repo = repo;
        this.clientRepo = clientRepo;
        this.tableRepo = tableRepo;
    }

    @Override
    public Page<ReservationEntity> getAll(Pageable pageable) {
        return repo.findAll(pageable);
    }

    @Override
    public Page<ReservationEntity> search(String keyword, Pageable pageable) {
        // Для резерваций нечего искать по строке
        return repo.findAll(pageable);
    }

    @Override
    public ReservationEntity getById(Integer id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public void save(ReservationEntity entity) {
        repo.save(entity);
    }

    @Override
    public void deleteLogical(Integer id) {
        repo.findById(id).ifPresent(r -> {
            r.setDeleted(true);
            repo.save(r);
        });
    }

    @Override
    public void deletePhysical(Integer id) {
        repo.deleteById(id);
    }

    @Override
    public ReservationEntity saveFromDto(ReservationRequestDto dto) {

        ClientEntity client = clientRepo.findById(dto.clientId())
                .orElseThrow(() -> new RuntimeException("Client not found"));

        TableRestaurantEntity table = tableRepo.findById(dto.tableId())
                .orElseThrow(() -> new RuntimeException("Table not found"));

        ReservationEntity r = new ReservationEntity();
        r.setClient(client);
        r.setTable(table);
        r.setStartTime(dto.startTime());
        r.setEndTime(dto.endTime());
        r.setGuestsCount(dto.guestsCount());
        r.setStatus("BOOKED"); // фикс


        return repo.save(r);
    }

    @Override
    public ReservationEntity updateFromDto(Integer id, ReservationRequestDto dto) {

        ReservationEntity r = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Reservation not found"));

        ClientEntity client = clientRepo.findById(dto.clientId())
                .orElseThrow(() -> new RuntimeException("Client not found"));

        TableRestaurantEntity table = tableRepo.findById(dto.tableId())
                .orElseThrow(() -> new RuntimeException("Table not found"));

        r.setClient(client);
        r.setTable(table);
        r.setStartTime(dto.startTime());
        r.setEndTime(dto.endTime());
        r.setGuestsCount(dto.guestsCount());
        r.setStatus(r.getStatus());

        return repo.save(r);
    }
}