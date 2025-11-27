package org.example.sisdemo.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateStudentRequest {
    @NotBlank
    @Size(max = 20)
    private String studentCode;

    @NotBlank
    @Size(max = 100)
    private String fullName;

    @Size(max = 255)
    private String address;
}
