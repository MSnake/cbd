package com.msnake.cbd.config.database;

import com.msnake.cbd.config.properties.AppDefaultProperties;
import com.msnake.cbd.dao.model.entity.BaseEntity;
import com.msnake.cbd.utils.ContextUtil;
import lombok.RequiredArgsConstructor;
import org.reactivestreams.Publisher;
import org.springframework.data.r2dbc.mapping.OutboundRow;
import org.springframework.data.r2dbc.mapping.event.BeforeConvertCallback;
import org.springframework.data.r2dbc.mapping.event.BeforeSaveCallback;
import org.springframework.data.relational.core.sql.SqlIdentifier;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import reactor.core.publisher.Mono;
import reactor.util.context.ContextView;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class AuditingEntityCallback implements BeforeConvertCallback<BaseEntity>, BeforeSaveCallback<BaseEntity> {

    private final AppDefaultProperties appDefaultProperties;

    @Override
    @NonNull
    public Publisher<BaseEntity> onBeforeSave(@NonNull BaseEntity entity, @NonNull OutboundRow row, @NonNull SqlIdentifier table) {
        return Mono.just(entity);
    }

    @Override
    @NonNull
    public Publisher<BaseEntity> onBeforeConvert(@NonNull BaseEntity entity, @NonNull SqlIdentifier table) {
        // Используем deferContextual, чтобы достать reactive context
        return Mono.deferContextual(ctx -> {
            applyAudit(entity, ctx);
            return Mono.just(entity);
        });
    }

    private void applyAudit(BaseEntity entity, ContextView ctx) {
        Instant now = Instant.now();

        if (Objects.isNull(entity.getId())) {
            entity.setId(UUID.randomUUID());
            entity.setCreateTime(now);
            if (!StringUtils.hasText(entity.getCreateUser())) {

                entity.setCreateUser(getCurrentUser(ctx));
            }
        }

        entity.setLastModifyTime(now);

        if (!StringUtils.hasText(entity.getLastModifyUser())) {
            entity.setLastModifyUser(getCurrentUser(ctx));
        }
    }

    private String getCurrentUser(ContextView ctx) {
        return ctx.getOrDefault(ContextUtil.USER_ID_PARAM, appDefaultProperties.getUser());
    }
}


