package com.msnake.cbd.model.response.json;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class MapDataResponseDto {
    private List<MapFloorInfoResponseDto> floors;
}
