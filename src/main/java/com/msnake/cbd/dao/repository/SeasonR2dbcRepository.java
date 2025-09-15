package com.msnake.cbd.dao.repository;

import com.msnake.cbd.dao.model.entity.SeasonsEntity;
import org.springframework.data.r2dbc.repository.R2dbcRepository;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface SeasonR2dbcRepository extends R2dbcRepository<SeasonsEntity, UUID> {

//    Mono<SeasonsDaoDto> findByEmail(String email);
//
//    @Query("update users set email = :email where id = :id")
//    Mono<Void> updateEmail(Long id, String email);
}
