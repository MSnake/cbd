package com.msnake.cbd.model.request;

import com.msnake.cbd.dao.model.type.ChangeDirectionType;
import com.msnake.cbd.dao.model.type.NotificationResultStatusType;
import com.msnake.cbd.dao.model.type.PredictionResultStatusType;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@Schema(description = "Информация о результате опроса игрока по изменению процентной ставки Центробанком")
public class CbSurveyResultRequestDto implements RequestEntity {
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
}
