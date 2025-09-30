INSERT INTO cbd.maps (id, name, description, season_id, areas_count, json_data, create_time, create_user,
                      last_modify_time, last_modify_user)
VALUES ('b8eef2db-acc9-46c8-aab1-ecfd84f1de8c', 'ЦБД',
        'Стартовая карта для отладки и тестирования в рамках разработки проекта ЦБД',
        '04c4f7b5-b3bc-493c-9413-a55ae90469d1', 1, '{
    "spaces": [
      {
        "rank": 1,
        "stage": 1,
        "width": 12,
        "height": 12,
        "ordering": false,
        "areaIndex": 1,
        "unitsCount": 6
      }
    ]
  }', 1759012587522, 'CBD', 1759012587522, 'CBD')
ON CONFLICT (id) DO UPDATE SET name             = EXCLUDED.name,
                               description      = EXCLUDED.description,
                               season_id        = EXCLUDED.season_id,
                               areas_count      = EXCLUDED.areas_count,
                               json_data        = EXCLUDED.json_data,
                               last_modify_time = EXCLUDED.last_modify_time,
                               last_modify_user = EXCLUDED.last_modify_user;
