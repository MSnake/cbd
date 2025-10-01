package com.msnake.cbd.config.openapi;

import com.msnake.cbd.model.exception.ExceptionJSONInfo;
import io.swagger.v3.core.converter.ModelConverters;
import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.media.Content;
import io.swagger.v3.oas.models.media.MediaType;
import io.swagger.v3.oas.models.media.Schema;
import io.swagger.v3.oas.models.responses.ApiResponse;
import io.swagger.v3.oas.models.responses.ApiResponses;
import org.springdoc.core.customizers.GlobalOpenApiCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpStatus;

/**
 * Конфигурация документации API
 */
@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI apiInfo() {
        return new OpenAPI()
                .info(new Info()
                        .title("CBD API")
                        .description("Reactive game backend API")
                        .version("v1.0.0")
                        .license(new License().name("CBD").url("http://cbd.ru")))
                .components(new Components());
    }

    /**
     * Глобальное описание ошибок для всех контроллеров
     */
    @Bean
    public GlobalOpenApiCustomizer globalResponsesCustomizer() {
        return openApi -> {
            // Принудительно зарегистрируем ExceptionJSONInfo в компонентах
            openApi.getComponents().addSchemas("ExceptionJSONInfo", ModelConverters.getInstance().readAllAsResolvedSchema(ExceptionJSONInfo.class).schema);

            ApiResponse badRequest = new ApiResponse()
                    .description(HttpStatus.BAD_REQUEST.getReasonPhrase())
                    .content(new Content().addMediaType(org.springframework.http.MediaType.APPLICATION_JSON_VALUE,
                            new MediaType().schema(new Schema<>().$ref("#/components/schemas/ExceptionJSONInfo"))));

            ApiResponse notFound = new ApiResponse()
                    .description(HttpStatus.NOT_FOUND.getReasonPhrase())
                    .content(new Content().addMediaType(org.springframework.http.MediaType.APPLICATION_JSON_VALUE,
                            new MediaType().schema(new Schema<>().$ref("#/components/schemas/ExceptionJSONInfo"))));

            ApiResponse internalError = new ApiResponse()
                    .description(HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase())
                    .content(new Content().addMediaType(org.springframework.http.MediaType.APPLICATION_JSON_VALUE,
                            new MediaType().schema(new Schema<>().$ref("#/components/schemas/ExceptionJSONInfo"))));

            openApi.getPaths().values().forEach(pathItem ->
                    pathItem.readOperations().forEach(operation -> {
                        ApiResponses responses = operation.getResponses();
                        responses.addApiResponse(String.valueOf(HttpStatus.BAD_REQUEST.value()), badRequest);
                        responses.addApiResponse(String.valueOf(HttpStatus.NOT_FOUND.value()), notFound);
                        responses.addApiResponse(String.valueOf(HttpStatus.INTERNAL_SERVER_ERROR.value()), internalError);
                    })
            );
        };
    }
}