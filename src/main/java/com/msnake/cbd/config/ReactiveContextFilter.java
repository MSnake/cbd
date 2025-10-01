package com.msnake.cbd.config;

import com.msnake.cbd.model.RequestHeaders;
import com.msnake.cbd.utils.ContextUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.server.ServerWebExchange;
import org.springframework.web.server.WebFilter;
import org.springframework.web.server.WebFilterChain;
import reactor.core.publisher.Mono;

import java.util.UUID;

@Slf4j
@Component
public class ReactiveContextFilter implements WebFilter {

    @Override
    @NonNull
    public Mono<Void> filter(@NonNull ServerWebExchange exchange, @NonNull WebFilterChain chain) {
        String method = exchange.getRequest().getMethod().toString();
        String path = exchange.getRequest().getPath().toString();

        log.debug("Incoming request: {} {}", method, path);

        long start = System.currentTimeMillis();

        return chain.filter(exchange)
                .contextWrite(ctx -> {
                    String clientId = exchange.getRequest()
                            .getHeaders()
                            .getFirst(RequestHeaders.PLAYER_ID_HEADER_NAME);
                    String requestId = exchange.getRequest()
                            .getHeaders()
                            .getFirst(RequestHeaders.REQUEST_ID_HEADER_NAME);
                    if (!StringUtils.hasText(requestId)) {
                        requestId = UUID.randomUUID().toString();
                    }
                    ctx.put(ContextUtil.REQUEST_ID_PARAM, requestId);
                    if (StringUtils.hasText(clientId)) {
                        ctx.put(ContextUtil.USER_ID_PARAM, clientId);
                    }
                    return ctx;
                })
                .doOnSuccess((done) -> {
                    long duration = System.currentTimeMillis() - start;
                    int status = exchange.getResponse().getStatusCode().value();
                    log.debug("Response: {} {} [{} ms] -> {}", method, path, duration, status);
                })
                .doOnError(error -> log.debug("Error during request: {} {} -> {}", method, path, error.getMessage(), error));
//        return ReactiveSecurityContextHolder.getContext()
//                .map(ctx -> ctx.getAuthentication().getName()) // достаем логин
//                .defaultIfEmpty("anonymous") // если не найден
//                .flatMap(username ->
//                        chain.filter(exchange)
//                                .contextWrite(Context.of(ContextUtil.USER_ID_PARAM, username))
//                );
    }
}
