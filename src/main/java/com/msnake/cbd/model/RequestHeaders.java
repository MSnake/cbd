package com.msnake.cbd.model;

import lombok.RequiredArgsConstructor;
import org.springframework.util.MultiValueMap;

import java.util.Collections;
import java.util.Map;

/**
 * <p>
 * Общие HTTP-заголовки, которые принимаются в контроллерах
 * </p>
 */
@RequiredArgsConstructor
public class RequestHeaders {
    /**
     * Название заголовка с информацией об идентификаторе игрока/клиента
     */
    public static final String PLAYER_ID_HEADER_NAME = "clientId";
    /**
     * Идентификатор запроса
     */
    public static final String REQUEST_ID_HEADER_NAME = "requestId ";
    /**
     * Список всех заголовков в запросе
     */
    private final MultiValueMap<String, String> allHttpHeaders;

    /**
     * Получение gpbRequestId
     *
     * @return значение заголовка GPB-requestId
     */
    public String getPlayerId() {
        return allHttpHeaders.getFirst(PLAYER_ID_HEADER_NAME);
    }

    /**
     * Получение всех заголовков
     *
     * @return заголовки
     */
    public Map<String, String> getAllHeaders() {
        return Collections.unmodifiableMap(allHttpHeaders.toSingleValueMap());
    }

}
