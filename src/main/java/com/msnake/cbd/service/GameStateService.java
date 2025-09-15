package com.msnake.cbd.service;

import com.msnake.cbd.dao.model.entity.GameStateEntity;
import com.msnake.cbd.dao.repository.GameStateR2dbcRepository;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class GameStateService extends BaseService<GameStateEntity, UUID> {

    public GameStateService(GameStateR2dbcRepository repository) {
        super(repository);
    }
}
