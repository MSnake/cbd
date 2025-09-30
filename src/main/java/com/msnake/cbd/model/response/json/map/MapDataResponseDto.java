package com.msnake.cbd.model.response.json.map;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class MapDataResponseDto {
    private List<MapSpaceInfoResponseDto> spaces;
}
