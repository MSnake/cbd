package com.msnake.cbd.model.response;

import com.msnake.cbd.dao.model.type.ChangeDirectionType;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@Schema(description = "Информация о заседании Центробанка")
public class CbMeetingResponseDto implements ResponseEntity {
    /**
     * Идентификатор записи
     */
    private UUID id;
    /**
     * Время заседания в UTC
     */
    private Instant meetingTime;
    /**
     * Награда
     */
    private Long reward;
    /**
     * Направление изменения ставки Центробанка
     */
    private ChangeDirectionType changeDirection;
    /**
     * Величина изменения в базисных пунктах
     */
    private Integer changeRate;
    /**
     * Дата/Время создания записи в UTC
     */
    private Instant createTime;
    /**
     * Идентификатор пользователя, который создал запись
     */
    private String createUser;
    /**
     * Дата/Время последнего изменения записи в UTC
     */
    private Instant lastModifyTime;
    /**
     * Идентификатор пользователя, осуществившего последнее изменение записи
     */
    private String lastModifyUser;
}
