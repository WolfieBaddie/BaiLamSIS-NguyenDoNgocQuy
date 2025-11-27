package org.example.sisdemo.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AddScoreRequest {
    @NotNull
    private Long studentId;

    @NotNull
    private Long subjectId;

    private BigDecimal score1;
    private BigDecimal score2;
}
