package com.msnake.cbd.dao.jooq.repository.dsl;

import com.msnake.cbd.dao.jooq.generated.tables.records.SeasonsRecord;
import com.msnake.cbd.dao.jooq.mapper.SeasonJooqEntityMapper;
import com.msnake.cbd.dao.jooq.model.SeasonsDaoDto;
import org.jooq.Condition;
import org.jooq.DSLContext;
import org.jooq.Field;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;

import java.util.UUID;

import static com.msnake.cbd.dao.jooq.generated.tables.Seasons.SEASONS;


@Repository
public class SeasonDSLRepository extends BaseDSLRepository<SeasonsRecord, SeasonsDaoDto, UUID> {

    public SeasonDSLRepository(DSLContext dsl, SeasonJooqEntityMapper mapper) {
        //super(context.getBean(DSLContext.class), SEASONS, SeasonsDaoDto.class, mapper);
        super(dsl, SEASONS, SeasonsDaoDto.class, mapper);
        System.out.println("=== Репозиторий создан ===");
        System.out.println("DSLContext class: " + dsl.getClass());
        System.out.println("DSLContext hash: " + dsl.hashCode());
        System.out.println("ConnectionProvider: " + dsl.configuration().connectionProvider());
        System.out.println("ConnectionProvider class: " + dsl.configuration().connectionProvider().getClass());
    }

    @Override
    protected Condition getIdCondition(SeasonsDaoDto entity) {
        return SEASONS.ID.eq(entity.getId());
    }

    @Override
    protected Field<UUID> getIdField() {
        return SEASONS.ID;
    }

    @Override
    protected SeasonsRecord createNewRecord() {
        return new SeasonsRecord();
    }

    // Дополнительные методы поиска

    public Flux<SeasonsDaoDto> findByName(String name) {
        return findByCondition(SEASONS.NAME.eq(name));
    }

    public Flux<SeasonsDaoDto> findByActive(Boolean active) {
        return findByCondition(SEASONS.ACTIVE.eq(active));
    }

    public Flux<SeasonsDaoDto> findByNameContaining(String name) {
        return findByCondition(SEASONS.NAME.containsIgnoreCase(name));
    }
}
