package com.msnake.cbd.config.database;

import com.zaxxer.hikari.HikariDataSource;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.liquibase.LiquibaseDataSource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.sql.DataSource;

@Configuration
public class LiquibaseConfig {

    @Bean
    @LiquibaseDataSource
    public DataSource liquibaseDataSource(@Value("${app.init-data-source.url}") String url,
                                          @Value("${app.init-data-source.username}") String username,
                                          @Value("${app.init-data-source.password}") String password,
                                          @Value("${app.init-data-source.driver-class-name}") String driverClassName,
                                          @Value("${app.init-data-source.connection-init-sql}") String initSql,
                                          @Value("${app.init-data-source.schema}") String schema) {
        HikariDataSource hikariDataSource = new HikariDataSource();
        hikariDataSource.setJdbcUrl(url);
        hikariDataSource.setUsername(username);
        hikariDataSource.setPassword(password);
        hikariDataSource.setConnectionInitSql(initSql);
        hikariDataSource.setSchema(schema);
        hikariDataSource.setDriverClassName(driverClassName);
        return hikariDataSource;
    }
}
