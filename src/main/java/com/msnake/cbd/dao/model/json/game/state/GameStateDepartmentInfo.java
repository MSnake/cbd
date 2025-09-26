package com.msnake.cbd.dao.model.json.game.state;

import com.msnake.cbd.dao.model.json.game.ActivityStatus;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
public class GameStateDepartmentInfo {
    private Integer positionId;
    private UUID unitId;
    private String unitCode;
    private ActivityStatus status;
}
