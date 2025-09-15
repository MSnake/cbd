package com.msnake.cbd.service;

import com.msnake.cbd.dao.model.entity.GameUnitEntity;
import com.msnake.cbd.dao.repository.GameUnitR2dbcRepository;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class GameUnitService extends BaseService<GameUnitEntity, UUID> {

    public GameUnitService(GameUnitR2dbcRepository repository) {
        super(repository);
    }
}
