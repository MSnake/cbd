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
    /**
     * Идентификатор игрока/клиента
     */
    private String playerId;
    /**
     * Имя
     */
    private String firstName;
    /**
     * Фамилия
     */
    private String lastName;
    /**
     * Отчество
     */
    private String middleName;
    /**
     * Полное имя
     */
    private String fullName;
    /**
     * Никнейм
     */
    private String nickname;
    /**
     * Электронная почта
     */
    private String email;
}
