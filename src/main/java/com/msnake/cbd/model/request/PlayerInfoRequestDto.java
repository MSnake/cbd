package com.msnake.cbd.model.request;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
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
