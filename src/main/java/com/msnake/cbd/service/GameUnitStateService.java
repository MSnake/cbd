package com.msnake.cbd.service;

import com.msnake.cbd.dao.model.entity.GameUnitStateEntity;
import com.msnake.cbd.dao.repository.GameUnitStateR2dbcRepository;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class GameUnitStateService extends BaseService<GameUnitStateEntity, UUID> {

    public GameUnitStateService(GameUnitStateR2dbcRepository repository) {
        super(repository);
    }
}
