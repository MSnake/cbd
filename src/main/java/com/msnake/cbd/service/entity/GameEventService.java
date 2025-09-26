package com.msnake.cbd.service.entity;

import com.msnake.cbd.dao.model.entity.GameEventEntity;
import com.msnake.cbd.dao.repository.GameEventR2dbcRepository;
import com.msnake.cbd.mapper.entity.GameEventEntityMapper;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class GameEventService extends BaseEntityService<GameEventEntity, UUID> {

    public GameEventService(GameEventR2dbcRepository repository, GameEventEntityMapper entityMapper) {
        super(repository, entityMapper);
    }
}
