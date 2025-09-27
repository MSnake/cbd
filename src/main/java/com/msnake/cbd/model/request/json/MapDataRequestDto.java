package com.msnake.cbd.model.request.json;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class MapDataRequestDto {
    private List<MapFloorInfoRequestDto> floors;
}
