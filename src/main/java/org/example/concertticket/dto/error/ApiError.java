package org.example.concertticket.dto.error;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.HashMap;
import java.util.Map;

@Data
@Builder
@AllArgsConstructor
public class ApiError {

    //@Schema(example = SwaggerExamples.DATE_TIME_UTC)
    private final Instant dateTime;

    private final ErrorType errorType;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    private final String errorMessage;

    @Builder.Default
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private final Map<String, Object> additionalInfo = new HashMap<>();
}
