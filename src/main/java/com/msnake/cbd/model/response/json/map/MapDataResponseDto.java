package com.msnake.cbd.model.response.json.map;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@Schema(description = "Информация о карте")
public class MapDataResponseDto {
    private List<MapSpaceInfoResponseDto> spaces;
}
