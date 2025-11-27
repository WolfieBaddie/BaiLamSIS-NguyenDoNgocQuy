package org.example.sisdemo.dto;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StundetSubjectScoreResponse {
    private String studentCode;
    private String studentName;
    private String subjectCode;
    private String subjectName;
    private Integer credit;

    private BigDecimal score1;
    private BigDecimal score2;
    private Double gradeValue;
    private String gradeLetter;
}
