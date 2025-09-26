package com.msnake.cbd.service.entity;

import com.msnake.cbd.dao.model.entity.PlayerInfoEntity;
import com.msnake.cbd.dao.repository.PlayerInfoR2dbcRepository;
import com.msnake.cbd.mapper.entity.PlayerInfoEntityMapper;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class PlayerInfoService extends BaseEntityService<PlayerInfoEntity, UUID> {

    public PlayerInfoService(PlayerInfoR2dbcRepository repository, PlayerInfoEntityMapper entityMapper) {
        super(repository, entityMapper);
    }
}
