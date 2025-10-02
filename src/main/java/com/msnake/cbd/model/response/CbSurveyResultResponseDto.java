package com.msnake.cbd.model.response;

import com.msnake.cbd.dao.model.type.ChangeDirectionType;
import com.msnake.cbd.dao.model.type.NotificationResultStatusType;
import com.msnake.cbd.dao.model.type.PredictionResultStatusType;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@Schema(description = "Информация о результате опроса игрока по изменению процентной ставки Центробанком")
public class CbSurveyResultResponseDto implements ResponseEntity {
    /**
     * Идентификатор записи
     */
    private UUID id;
    /**
     * Идентификатор игрока/клиента
     */
    private String playerId;
    /**
     * Идентификатор сезона
     */
    private UUID seasonId;
    /**
     * Идентификатор заседания Центробанка
     */
    private UUID cbMeetingId;
    /**
     * Направление изменения ставки Центробанка
     */
    private ChangeDirectionType changeDirection;
    /**
     * Величина изменения в базисных пунктах"
     */
    private Integer changeRate;
    /**
     * Статус результата голосования игрока
     */
    private PredictionResultStatusType predictionResultStatus;
    /**
     * Статус оповещения игрока о результатах его голосования
     */
    private NotificationResultStatusType notificationResultStatus;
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
