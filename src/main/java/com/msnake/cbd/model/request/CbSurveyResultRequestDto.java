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
    @Schema(
            description = "Идентификатор игрока/клиента",
            example = "TSTPLID",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private String playerId;
    @Schema(
            description = "Уникальный идентификатор записи сезона (UUID)",
            example = "04c4f7b5-b3bc-493c-9413-a55ae90469d1",
            format = "uuid",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private UUID seasonId;
    @Schema(
            description = "Уникальный идентификатор записи заседания Центробанка (UUID)",
            example = "546022f2-377d-492b-8299-7acd26baf29e",
            format = "uuid",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private UUID cbMeetingId;
    @Schema(
            description = """
                    Направление изменения ставки Центробанка:\s
                    - INCREASED — Увеличение
                    - DECREASED — Снижение
                    - UNCHANGED — Без изменений
                    """,
            example = "DECREASED",
            allowableValues = {"INCREASED", "DECREASED", "UNCHANGED"},
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private ChangeDirectionType changeDirection;
    @Schema(
            description = """
                    Величина изменения ставки Центробанка (в базисных пунктах):\s
                    - Значение 0 обозначает изменение на 0%(процентов)
                    - Значение 5 обозначает изменение на 0,5%(процента)
                    - Значение 10 обозначает изменение на 1%(процент)
                    - Значение 26 обозначает изменение на 2,6%(процента)
                    """,
            example = "15",
            minimum = "0"
    )
    private Integer changeRate;
    @Schema(
            description = """
                    Статус результата голосования игрока:\s
                    - FAILED — Ошибка предсказания
                    - RIGHT — Верный прогноз
                    - UNKNOWN — Не известно
                    """,
            example = "FAILED",
            allowableValues = {"FAILED", "RIGHT", "UNKNOWN"},
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private PredictionResultStatusType predictionResultStatus;
    @Schema(
            description = """
                    Статус оповещения игрока о результатах его голосования:\s
                    - NOT_READY — Оповещение не готово
                    - WAITING_FOR — Ожидает оповещения
                    - NOTIFIED — Оповещен
                    """,
            example = "NOT_READY",
            allowableValues = {"NOT_READY", "WAITING_FOR", "NOTIFIED"},
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private NotificationResultStatusType notificationResultStatus;
}
