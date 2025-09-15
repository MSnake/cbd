package com.msnake.cbd.config;

import io.r2dbc.spi.ConnectionFactory;
import org.jooq.DSLContext;
import org.jooq.SQLDialect;
import org.jooq.impl.DSL;
import org.jooq.impl.DefaultConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
public class JooqConfig {

    /**
     * Переопределяем бин dslContext
     * т.к. по-умолчанию spring создает свой с работой на блокирующем драйвере
     *
     * @param connectionFactory connectionFactory
     * @return DSLContext с реактивным ConnectionProvider
     */
    @Bean
    @Primary
    public DSLContext dslContext(ConnectionFactory connectionFactory) {
        System.out.println("=== Создание DSLContext ===");
        System.out.println("ConnectionFactory hash: " + connectionFactory.hashCode());

        // Создаем конфигурацию напрямую с ConnectionFactory
        org.jooq.Configuration configuration = new DefaultConfiguration();
        configuration.set(SQLDialect.POSTGRES);
        configuration.set(connectionFactory); // ВАЖНО: передаем ConnectionFactory напрямую

        DSLContext dsl = DSL.using(configuration);

        // ЭТА СТРОКА ОБЯЗАТЕЛЬНА:
        System.out.println("DSLContext CREATED with hash: " + dsl.hashCode());
        System.out.println("ConnectionProvider: " + dsl.configuration().connectionProvider().getClass());
        return dsl;
    }

}
