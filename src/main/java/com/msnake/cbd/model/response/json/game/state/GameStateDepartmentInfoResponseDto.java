package com.msnake.cbd.model.response.json.game.state;

import com.msnake.cbd.dao.model.json.game.ActivityStatus;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@Schema(description = "Информация об отделе")
public class GameStateDepartmentInfoResponseDto {
    private Integer positionId;
    private UUID unitId;
    private String unitCode;
    private ActivityStatus status;
}
