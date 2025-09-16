package com.msnake.cbd.utils;

import com.msnake.cbd.model.RequestHeaders;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import org.springframework.util.MultiValueMap;

/**
 * Утилиты по работе с заголовками запроса
 */
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class RequestHeaderUtils {

    /**
     * Парсит HTTP-заголовки
     *
     * @param httpHeaders регистронезависимая Map заголовков HTTP
     * @return экземпляр HeaderParams
     */
    public static RequestHeaders createPlatformHeader(MultiValueMap<String, String> httpHeaders) {
        return new RequestHeaders(httpHeaders);
    }
}
