package com.msnake.cbd.dao.model.json.map;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class MapData {
    private List<MapFloorInfo> floors;
}
