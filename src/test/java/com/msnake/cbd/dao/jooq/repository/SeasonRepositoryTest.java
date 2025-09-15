package com.msnake.cbd.dao.jooq.repository;

import com.msnake.cbd.dao.jooq.model.SeasonsDaoDto;
import com.msnake.cbd.dao.jooq.generated.tables.records.SeasonsRecord;
import org.jooq.DSLContext;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.r2dbc.core.DatabaseClient;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.context.junit.jupiter.SpringJUnitConfig;

import java.time.Instant;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("Класс SeasonRepository")
@SpringJUnitConfig(classes = {SeasonRepository.class})
public class SeasonRepositoryTest {

    @Autowired
    private SeasonRepository repository;

    @MockitoBean
    private DSLContext dsl;

    @MockitoBean
    private DatabaseClient client;

    private io.r2dbc.spi.Row row;

    @BeforeEach
    public void setup() {
        row = Mockito.mock(io.r2dbc.spi.Row.class);
        Mockito.when(row.get("id", UUID.class)).thenReturn(UUID.randomUUID());
        Mockito.when(row.get("create_time", Long.class)).thenReturn(11111111111L);
        Mockito.when(row.get("last_modify_time", Long.class)).thenReturn(11111111111111L);
        Mockito.when(row.get("create_user", String.class)).thenReturn("testUser");
        Mockito.when(row.get("last_modify_user", String.class)).thenReturn("testUser");
    }

    @Test
    void testMapRowToDto() {
        Mockito.when(row.get("name", String.class)).thenReturn("test");
        Mockito.when(row.get("description", String.class)).thenReturn("testDescription");
        Mockito.when(row.get("start_time", Long.class)).thenReturn(111111L);
        Mockito.when(row.get("end_time", Long.class)).thenReturn(22222222L);
        Mockito.when(row.get("active", Boolean.class)).thenReturn(true);
        Mockito.when(row.get("metadata", String.class)).thenReturn("{\"role\":\"admin\"}");

        SeasonsDaoDto dto = repository.mapRowToDto(row);

        assertThat(dto).isNotNull();
        assertThat(dto.getId()).isNotNull();
    }

    @Test
    void testToRecord() {
        SeasonsDaoDto dto = SeasonsDaoDto.builder()
                .id(UUID.randomUUID())
                .name("testName")
                .description("desc")
                .startTime(Instant.ofEpochMilli(1000))
                .endTime(Instant.ofEpochMilli(2000))
                .active(true)
                .createTime(Instant.ofEpochMilli(1111))
                .lastModifyTime(Instant.ofEpochMilli(2222))
                .createUser("creator")
                .lastModifyUser("modifier")
                .build();

        SeasonsRecord record = repository.toRecord(dto);

        assertThat(record).isNotNull();
        assertThat(record.getName()).isEqualTo(dto.getName());
        assertThat(record.getDescription()).isEqualTo(dto.getDescription());
        assertThat(record.getStartTime()).isEqualTo(dto.getStartTime().toEpochMilli());
        assertThat(record.getEndTime()).isEqualTo(dto.getEndTime().toEpochMilli());
        assertThat(record.getActive()).isEqualTo(dto.getActive());
    }
}
