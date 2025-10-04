package com.msnake.cbd.model.response.json.game.state;

import com.msnake.cbd.dao.model.type.ActivationStatusType;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@Schema(description = "Информация об отделе/игровой единице")
public class GameStateDepartmentInfoResponseDto {
    @Schema(
            description = "Числовой идентификатор позиции размещения отдела/игровой единицы",
            example = "3",
            minimum = "1",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private Integer positionId;
    @Schema(
            description = "Уникальный идентификатор игровой единицы (UUID)",
            example = "f1e7ae1b-c2ab-47b0-b323-2abd5cd7df40",
            format = "uuid",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private UUID unitId;
    @Schema(
            description = "Код игровой единицы",
            example = "depositDepartment",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private String unitCode;
    @Schema(
            description = """
                    Статус отдела/игровой единицы:\s
                    - ACTIVE — Активно/доступно
                    - DISABLE — Не активно/не доступно
                    - BLOCKED — Заблокировано
                    """,
            example = "ACTIVE",
            allowableValues = {"ACTIVE", "DISABLE", "BLOCKED"},
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private ActivationStatusType status;
}
