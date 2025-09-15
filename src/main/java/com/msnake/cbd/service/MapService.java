package com.msnake.cbd.service;

import com.msnake.cbd.dao.model.entity.MapEntity;
import com.msnake.cbd.dao.repository.MapsR2dbcRepository;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class MapService extends BaseService<MapEntity, UUID> {

    public MapService(MapsR2dbcRepository repository) {
        super(repository);
    }
}
