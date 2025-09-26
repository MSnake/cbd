package com.msnake.cbd.service.entity;

import com.msnake.cbd.dao.model.entity.MapEntity;
import com.msnake.cbd.dao.repository.MapsR2dbcRepository;
import com.msnake.cbd.mapper.entity.MapEntityMapper;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class MapService extends BaseEntityService<MapEntity, UUID> {

    public MapService(MapsR2dbcRepository repository, MapEntityMapper entityMapper) {
        super(repository, entityMapper);
    }
}
