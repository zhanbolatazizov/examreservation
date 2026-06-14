package com.azizov.test_task.dto;

import com.azizov.test_task.entity.ExamType;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ReservationRequestDto {

    @NotNull(message = "ID студента обязателен")
    private Long studentId;

    @NotNull(message = "Тип экзамена обязателен")
    private ExamType examType;

    @NotNull(message = "Дата и время обязательны")
    @Future(message = "Нельзя создать бронирование на дату и время в прошлом")
    private LocalDateTime examDateTime;


}
