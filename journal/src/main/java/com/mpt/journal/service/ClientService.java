package com.mpt.journal.service;

import com.mpt.journal.dto.ClientRequestDto;
import com.mpt.journal.entity.ClientEntity;

public interface ClientService extends BaseService<ClientEntity> {

    ClientEntity saveFromDto(ClientRequestDto dto);

    ClientEntity updateFromDto(Integer id, ClientRequestDto dto);

    void restore(Integer id);

}