package org.example.sisdemo.dto;

import java.math.BigDecimal;
import lombok.*;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StudentSubjectScoreResponse {
    private String studentCode;
    private String studentName;
    private String subjectCode;
    private String subjectName;
    private Integer credit;

    private BigDecimal score1;
    private BigDecimal score2;
    private Double gradeValue; // 0.3 * s1 + 0.7 * s2
    private String gradeLetter; // A/B/D/F
}
