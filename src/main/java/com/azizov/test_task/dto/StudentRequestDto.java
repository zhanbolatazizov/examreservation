package com.azizov.test_task.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class StudentRequestDto {

    @NotBlank(message = "ИИН обязательно для заполнения")

    @Pattern(regexp = "^\\d{12}$", message = "ИИН должен состоять из 12 цифр")
    private String iin;

    @NotBlank(message = "Имя обязательно для заполнения")
    private String firstName;

    @NotBlank(message = "Фамиля обязательна для заполнения")
    private String lastName;

    @NotBlank(message = "Номер обязателен для заполнения")
    private String phone;


}
