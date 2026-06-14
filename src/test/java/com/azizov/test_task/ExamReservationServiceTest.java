package com.azizov.test_task;

import com.azizov.test_task.dto.ReservationRequestDto;
import com.azizov.test_task.entity.ExamReservation;
import com.azizov.test_task.entity.ExamType;
import com.azizov.test_task.entity.ReservationStatus;
import com.azizov.test_task.entity.Student;
import com.azizov.test_task.exception.BusinessRuleException;
import com.azizov.test_task.repository.ExamReservationRepository;
import com.azizov.test_task.repository.StudentRepository;
import com.azizov.test_task.service.ExamReservationService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ExamReservationServiceTest {

    @Mock
    private ExamReservationRepository reservationRepository;

    @Mock
    private StudentRepository studentRepository;

    @InjectMocks
    private ExamReservationService reservationService;

    @Test
    void createReservation_Success(){

        Long studentId = 1L;
        LocalDateTime examTime = LocalDateTime.now().plusDays(2);
        ReservationRequestDto requestDto = new ReservationRequestDto(studentId, ExamType.PRACTICE, examTime);

        Student student = new Student();
        student.setId(studentId);

        when(studentRepository.findById(studentId)).thenReturn(Optional.of(student));
        when(reservationRepository.existsByStudentIdAndStatus(studentId, ReservationStatus.ACTIVE)).thenReturn(Boolean.TRUE);

        assertThatThrownBy(() -> reservationService.createReservation(requestDto))
                .isInstanceOf(BusinessRuleException.class)
                .hasMessage("У студента уже есть активное бронирование");

        verify(reservationRepository, never()).save(any(ExamReservation.class));
    }

}
