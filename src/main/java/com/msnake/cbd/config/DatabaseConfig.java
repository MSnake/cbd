package com.msnake.cbd.config;

import com.msnake.cbd.dao.converter.InstantToLongConverter;
import com.msnake.cbd.dao.converter.LongToInstantConverter;
import com.msnake.cbd.dao.model.entity.BaseEntity;
import io.r2dbc.spi.ConnectionFactory;
import lombok.RequiredArgsConstructor;
import org.jooq.ConnectionProvider;
import org.jooq.DSLContext;
import org.jooq.SQLDialect;
import org.jooq.exception.DataAccessException;
import org.jooq.impl.DSL;
import org.jooq.impl.DefaultConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Profile;
import org.springframework.data.r2dbc.convert.R2dbcCustomConversions;
import org.springframework.data.r2dbc.dialect.PostgresDialect;
import org.springframework.data.r2dbc.mapping.event.BeforeConvertCallback;
import org.springframework.r2dbc.connection.R2dbcTransactionManager;
import org.springframework.transaction.ReactiveTransactionManager;
import org.springframework.transaction.TransactionDefinition;
import org.springframework.transaction.annotation.EnableTransactionManagement;
import org.springframework.transaction.interceptor.DefaultTransactionAttribute;
import org.springframework.transaction.reactive.TransactionalOperator;
import reactor.core.publisher.Mono;

import java.sql.Connection;
import java.time.Instant;
import java.util.Arrays;

@Configuration
@EnableTransactionManagement
@RequiredArgsConstructor
public class DatabaseConfig {

    @Bean
    public ReactiveTransactionManager transactionManager(ConnectionFactory connectionFactory) {
        System.out.println("TransactionManager - ConnectionFactory hash: " + connectionFactory.hashCode());
        return new R2dbcTransactionManager(connectionFactory);
    }

    @Bean
    public TransactionalOperator transactionalOperator(ReactiveTransactionManager transactionManager) {
        return TransactionalOperator.create(transactionManager);
    }

    @Bean
    public R2dbcCustomConversions r2dbcCustomConversions() {
        return R2dbcCustomConversions.of(PostgresDialect.INSTANCE,
                Arrays.asList(
                        new InstantToLongConverter(),
                        new LongToInstantConverter()
                )
        );
    }

    @Bean
    public BeforeConvertCallback<BaseEntity> beforeConvertCallback() {
        return (entity, table) -> {
            Instant now = Instant.now();
            if (entity.getCreateTime() == null) {
                entity.setCreateTime(now);
            }
            entity.setLastModifyTime(now);
            return Mono.just(entity);
        };
    }
}
