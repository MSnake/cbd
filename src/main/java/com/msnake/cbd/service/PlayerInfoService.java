package com.msnake.cbd.service;

import com.msnake.cbd.dao.model.entity.PlayerInfoEntity;
import com.msnake.cbd.dao.repository.PlayerInfoR2dbcRepository;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class PlayerInfoService extends BaseService<PlayerInfoEntity, UUID> {

    public PlayerInfoService(PlayerInfoR2dbcRepository repository) {
        super(repository);
    }
}
