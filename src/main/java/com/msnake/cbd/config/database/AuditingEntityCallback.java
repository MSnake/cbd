package com.msnake.cbd.config.database;

import com.msnake.cbd.config.properties.AppDefaultProperties;
import com.msnake.cbd.dao.model.entity.BaseEntity;
import lombok.RequiredArgsConstructor;
import org.reactivestreams.Publisher;
import org.springframework.data.r2dbc.mapping.event.BeforeConvertCallback;
import org.springframework.data.relational.core.sql.SqlIdentifier;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import reactor.core.publisher.Mono;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class AuditingEntityCallback implements BeforeConvertCallback<BaseEntity> {

    private final AppDefaultProperties appDefaultProperties;

    @Override
    @NonNull
    public Publisher<BaseEntity> onBeforeConvert(@NonNull BaseEntity entity, @NonNull SqlIdentifier table) {
        Instant now = Instant.now();

        if (Objects.isNull(entity.getId())) {
            entity.setId(UUID.randomUUID());
            entity.setCreateTime(now);
            if (!StringUtils.hasText(entity.getCreateUser())) {
                entity.setCreateUser(appDefaultProperties.getUser());
            }
        }

        entity.setLastModifyTime(now);

        if (!StringUtils.hasText(entity.getLastModifyUser())) {
            entity.setLastModifyUser(appDefaultProperties.getUser());
        }

        return Mono.just(entity);
    }
}


