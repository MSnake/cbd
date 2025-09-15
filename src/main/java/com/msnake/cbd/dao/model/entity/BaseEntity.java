package com.msnake.cbd.dao.model.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import lombok.experimental.SuperBuilder;
import org.springframework.data.annotation.Id;
import org.springframework.data.domain.Persistable;
import org.springframework.data.relational.core.mapping.Column;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@ToString
public abstract class BaseEntity implements Persistable<UUID> {

    /**
     * Поле БД - id
     */
    @Column("id")
    @Id
    private UUID id;
    /**
     * Поле БД - create_time
     */
    @Column("create_time")
    private Instant createTime;
    /**
     * Поле БД - create_user
     */
    @Column("create_user")
    private String createUser;
    /**
     * Поле БД - last_modify_time
     */
    @Column("last_modify_time")
    private Instant lastModifyTime;
    /**
     * Поле БД - last_modify_user
     */
    @Column("last_modify_user")
    private String lastModifyUser;

    @Override
    public boolean isNew() {
        return Objects.isNull(createTime);
    }
}
