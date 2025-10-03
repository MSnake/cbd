package com.msnake.cbd.model.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Schema(description = "Информация об игроке")
public class PlayerInfoRequestDto implements RequestEntity {
    @Schema(
            description = "Идентификатор игрока/клиента",
            example = "TSTPLID",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private String playerId;
    @Schema(
            description = "Имя игрока/клиента",
            example = "Иван",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private String firstName;
    @Schema(
            description = "Фамилия игрока/клиента",
            example = "Иванов",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private String lastName;
    @Schema(
            description = "Отчество игрока/клиента",
            example = "Иванович"
    )
    private String middleName;
    @Schema(
            description = "Полное имя игрока/клиента",
            example = "Иванович"
    )
    private String fullName;
    @Schema(
            description = "Никнейм игрока/клиента",
            example = "Иванович"
    )
    private String nickname;
    @Schema(
            description = "Электронная почта игрока/клиента",
            example = "Иванович"
    )
    private String email;
}
