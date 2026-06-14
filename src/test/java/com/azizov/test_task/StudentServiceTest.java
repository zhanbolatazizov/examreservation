package com.azizov.test_task;

import com.azizov.test_task.dto.StudentRequestDto;
import com.azizov.test_task.dto.StudentResponseDto;
import com.azizov.test_task.entity.Student;
import com.azizov.test_task.exception.BusinessRuleException;
import com.azizov.test_task.exception.ResourceNotFoundException;
import com.azizov.test_task.repository.StudentRepository;
import com.azizov.test_task.service.StudentService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class StudentServiceTest {

    @Mock
    private StudentRepository studentRepository;

    @InjectMocks
    private StudentService studentService;

    @Test
    void createStudent_Success() {

        StudentRequestDto requestDto = new StudentRequestDto("990412443954", "Абай", "Кунанбаев", "87771234567");

        Student mockSavedStudent = new Student();
        mockSavedStudent.setId(1L);
        mockSavedStudent.setIin(requestDto.getIin());
        mockSavedStudent.setFirstName(requestDto.getFirstName());
        mockSavedStudent.setLastName(requestDto.getLastName());
        mockSavedStudent.setPhone(requestDto.getPhone());

        when(studentRepository.existsByIin(requestDto.getIin())).thenReturn(false);
        when(studentRepository.save(any(Student.class))).thenReturn(mockSavedStudent);

        StudentResponseDto result = studentService.createStudent(requestDto);

        assertThat(result).isNotNull();
        assertThat(result.getId()).isEqualTo(1L);
        assertThat(result.getIin()).isEqualTo("990412443954");
        assertThat(result.getFirstName()).isEqualTo("Абай");

        verify(studentRepository, times(1)).existsByIin(requestDto.getIin());
        verify(studentRepository, times(1)).save(any(Student.class));

    }

    @Test
    void createStudent_ThrowException_WhenIinExist() {
        StudentRequestDto requestDto = new StudentRequestDto("990412443954", "Абай", "Кунанбаев", "87771234567");
        when(studentRepository.existsByIin(requestDto.getIin())).thenReturn(true);

        assertThatThrownBy(()->studentService.createStudent(requestDto))
                .isInstanceOf(BusinessRuleException.class)
                .hasMessageContaining("Студент с таким ИИН уже существует");

        verify(studentRepository, never()).save(any(Student.class));
    }

    @Test
    void getStudentById_Success() {

        Long studentId = 1L;
        Student student = new Student();
        student.setId(studentId);
        student.setIin("990412443954");
        student.setFirstName("Абай");

        when(studentRepository.findById(studentId)).thenReturn(Optional.of(student));

        StudentResponseDto result = studentService.getStudentById(studentId);

        assertThat(result).isNotNull();
        assertThat(result.getId()).isEqualTo(studentId);
        assertThat(result.getFirstName()).isEqualTo("Абай");

    }

    @Test
    void getStudentById_ThrowException_WhenStudentNotFound() {
        Long studentId = 99L;
        when(studentRepository.findById(studentId)).thenReturn(Optional.empty());

        assertThatThrownBy(()->studentService.getStudentById(studentId))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("Студент с ID 99 не найден");
    }

}

