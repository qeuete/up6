package com.mpt.journal.service.impl;

import com.mpt.journal.dto.ClientRequestDto;
import com.mpt.journal.entity.ClientEntity;
import com.mpt.journal.repository.HallRepository;
import com.mpt.journal.repository.ClientRepository;
import com.mpt.journal.service.ClientService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class ClientServiceImpl implements ClientService {

    private final ClientRepository repo;

    public ClientServiceImpl(ClientRepository repo) {
        this.repo = repo;
    }

    @Override
    public Page<ClientEntity> getAll(Pageable pageable) {
        return repo.findAll(pageable);
    }

    @Override
    public Page<ClientEntity> search(String search, Pageable pageable) {
        if (search == null || search.isBlank()) {
            return repo.findAll(pageable);
        }
        return repo.searchByName(search, pageable);
    }


    @Override
    public ClientEntity getById(Integer id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public void save(ClientEntity entity) {
        repo.save(entity);
    }

    @Override
    public void deleteLogical(Integer id) {
        repo.findById(id).ifPresent(c -> {
            c.setDeleted(true);
            repo.save(c);
        });
    }

    @Override
    public void restore(Integer id) {
        repo.findById(id).ifPresent(c -> {
            c.setDeleted(false);
            repo.save(c);
        });
    }

    @Override
    public void deletePhysical(Integer id) {
        repo.deleteById(id);
    }

    @Override
    public ClientEntity saveFromDto(ClientRequestDto dto) {
        ClientEntity c = new ClientEntity();
        c.setLastName(dto.lastName());
        c.setFirstName(dto.firstName());
        c.setMiddleName(dto.middleName());
        c.setPhone(dto.phone());
        return repo.save(c);
    }

    @Override
    public ClientEntity updateFromDto(Integer id, ClientRequestDto dto) {
        ClientEntity c = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Client not found"));

        c.setLastName(dto.lastName());
        c.setFirstName(dto.firstName());
        c.setMiddleName(dto.middleName());
        c.setPhone(dto.phone());

        return repo.save(c);
    }
}