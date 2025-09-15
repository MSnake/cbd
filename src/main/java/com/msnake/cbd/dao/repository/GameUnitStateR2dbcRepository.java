package com.msnake.cbd.dao.repository;

import com.msnake.cbd.dao.model.entity.GameUnitStateEntity;
import org.springframework.data.r2dbc.repository.R2dbcRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface GameUnitStateR2dbcRepository extends R2dbcRepository<GameUnitStateEntity, UUID> {

}
