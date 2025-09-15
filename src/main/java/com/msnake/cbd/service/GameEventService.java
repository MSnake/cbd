package com.msnake.cbd.service;

import com.msnake.cbd.dao.model.entity.GameEventEntity;
import com.msnake.cbd.dao.repository.GameEventR2dbcRepository;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class GameEventService extends BaseService<GameEventEntity, UUID> {

    public GameEventService(GameEventR2dbcRepository repository) {
        super(repository);
    }
}
