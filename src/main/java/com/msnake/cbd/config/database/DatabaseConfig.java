package com.msnake.cbd.config.database;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.msnake.cbd.config.properties.AppDefaultProperties;
import com.msnake.cbd.dao.converter.ActivationStatusTypeToStringConverter;
import com.msnake.cbd.dao.converter.ChangeDirectionTypeToStringConverter;
import com.msnake.cbd.dao.converter.GameEventTypeToStringConverter;
import com.msnake.cbd.dao.converter.GameStateDataToJsonConverter;
import com.msnake.cbd.dao.converter.InstantToLongConverter;
import com.msnake.cbd.dao.converter.JsonObjectDataToJsonConverter;
import com.msnake.cbd.dao.converter.JsonToGameStateDataConverter;
import com.msnake.cbd.dao.converter.JsonToJsonObjectDataConverter;
import com.msnake.cbd.dao.converter.JsonToMapDataConverter;
import com.msnake.cbd.dao.converter.LongToInstantConverter;
import com.msnake.cbd.dao.converter.MapDataToJsonConverter;
import com.msnake.cbd.dao.converter.NotificationResultStatusTypeToStringConverter;
import com.msnake.cbd.dao.converter.PredictionResultStatusTypeToStringConverter;
import com.msnake.cbd.dao.converter.StringToActivationStatusTypeConverter;
import com.msnake.cbd.dao.converter.StringToChangeDirectionTypeConverter;
import com.msnake.cbd.dao.converter.StringToGameEventTypeConverter;
import com.msnake.cbd.dao.converter.StringToNotificationResultStatusTypeConverter;
import com.msnake.cbd.dao.converter.StringToPredictionResultStatusTypeConverter;
import com.msnake.cbd.dao.model.entity.BaseEntity;
import io.r2dbc.spi.ConnectionFactory;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.r2dbc.convert.R2dbcCustomConversions;
import org.springframework.data.r2dbc.dialect.PostgresDialect;
import org.springframework.data.r2dbc.mapping.event.BeforeConvertCallback;
import org.springframework.r2dbc.connection.R2dbcTransactionManager;
import org.springframework.transaction.ReactiveTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;
import org.springframework.transaction.reactive.TransactionalOperator;
import org.springframework.util.StringUtils;
import reactor.core.publisher.Mono;

import java.time.Instant;
import java.util.Arrays;
import java.util.Objects;
import java.util.UUID;

@Configuration
@EnableTransactionManagement
@RequiredArgsConstructor
public class DatabaseConfig {

    @Bean
    public ReactiveTransactionManager transactionManager(ConnectionFactory connectionFactory) {
        return new R2dbcTransactionManager(connectionFactory);
    }

    @Bean
    public TransactionalOperator transactionalOperator(ReactiveTransactionManager transactionManager) {
        return TransactionalOperator.create(transactionManager);
    }

    @Bean
    public R2dbcCustomConversions r2dbcCustomConversions(ObjectMapper objectMapper) {
        return R2dbcCustomConversions.of(PostgresDialect.INSTANCE,
                Arrays.asList(
                        new InstantToLongConverter(),
                        new LongToInstantConverter(),
                        new ActivationStatusTypeToStringConverter(),
                        new StringToActivationStatusTypeConverter(),
                        new ChangeDirectionTypeToStringConverter(),
                        new StringToChangeDirectionTypeConverter(),
                        new GameEventTypeToStringConverter(),
                        new StringToGameEventTypeConverter(),
                        new NotificationResultStatusTypeToStringConverter(),
                        new StringToNotificationResultStatusTypeConverter(),
                        new PredictionResultStatusTypeToStringConverter(),
                        new StringToPredictionResultStatusTypeConverter(),
                        new MapDataToJsonConverter(objectMapper),
                        new JsonToMapDataConverter(objectMapper),
                        new GameStateDataToJsonConverter(objectMapper),
                        new JsonToGameStateDataConverter(objectMapper),
                        new JsonObjectDataToJsonConverter(objectMapper),
                        new JsonToJsonObjectDataConverter(objectMapper)
                )
        );
    }

    @Bean
    public BeforeConvertCallback<BaseEntity> beforeConvertCallback(AppDefaultProperties appDefaultProperties) {
        return (entity, table) -> {
            if (Objects.isNull(entity.getId())) {
                entity.setId(UUID.randomUUID());
            }
            Instant now = Instant.now();
            if (Objects.isNull(entity.getCreateTime())) {
                entity.setCreateTime(now);
            }
            if (!StringUtils.hasText(entity.getCreateUser())) {
                entity.setCreateUser(appDefaultProperties.getUser());
            }
            if (!StringUtils.hasText(entity.getLastModifyUser())) {
                entity.setLastModifyUser(appDefaultProperties.getUser());
            }

            entity.setLastModifyTime(now);
            return Mono.just(entity);
        };
    }
}
