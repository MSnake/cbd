package com.msnake.cbd.model.request;

import com.msnake.cbd.dao.model.type.ChangeDirectionType;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;

@Getter
@Setter
@NoArgsConstructor
public class CbMeetingRequestDto implements RequestEntity {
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
}
