package com.azizov.test_task.dto;

import com.azizov.test_task.entity.ExamType;
import com.azizov.test_task.entity.ReservationStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
public class ReservationResponseDto {

    private Long id;
    private Long studentId;
    private ExamType examType;
    private LocalDateTime examDateTime;
    private ReservationStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public ReservationResponseDto(Long id, Long studentId, ExamType examType, LocalDateTime examDateTime, ReservationStatus status, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.studentId = studentId;
        this.examType = examType;
        this.examDateTime = examDateTime;
        this.status = status;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }
}
