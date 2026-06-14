package com.azizov.test_task.service;

import com.azizov.test_task.dto.StudentRequestDto;
import com.azizov.test_task.dto.StudentResponseDto;
import com.azizov.test_task.entity.Student;
import com.azizov.test_task.exception.BusinessRuleException;
import com.azizov.test_task.exception.ResourceNotFoundException;
import com.azizov.test_task.repository.StudentRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class StudentService {


    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Transactional
    public StudentResponseDto createStudent(StudentRequestDto dto) {

        if(studentRepository.existsByIin(dto.getIin())) {
            throw new BusinessRuleException("Студен с таким ИИН уже существует");
        }
        Student student = new Student();
        mapToEntity(dto, student);
        Student saved = studentRepository.save(student);
        return mapToDto(saved);

    }

    public Page<StudentResponseDto> getAllStudents(Pageable pageable) {

        return studentRepository.findAll(pageable).map(this :: mapToDto);

    }

    public StudentResponseDto getStudentById(Long id){

        Student student = studentRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Студент с ID " + id + " не найдет."));
        return mapToDto(student);

    }

    @Transactional
    public StudentResponseDto updateStudent(Long id, StudentRequestDto dto) {

        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Студент с ID " + id + " не найдет."));

        if (!student.getIin().equals(dto.getIin()) && studentRepository.existsByIin(dto.getIin())) {
            throw new BusinessRuleException("Студент с таким ИИН уже существует.");
        }

        mapToEntity(dto, student);
        return mapToDto(studentRepository.save(student));
    }

    @Transactional
    public void deleteStudent(Long id) {

        if (!studentRepository.existsById(id)) {
            throw new ResourceNotFoundException("Студент с ID " + id + " не найден");
        }
        studentRepository.deleteById(id);

    }

    private void mapToEntity(StudentRequestDto dto, Student student) {

        student.setIin(dto.getIin());
        student.setFirstName(dto.getFirstName());
        student.setLastName(dto.getLastName());
        student.setPhone(dto.getPhone());
    }

    private StudentResponseDto mapToDto(Student student) {
        return new StudentResponseDto(
                student.getId(), student.getIin(), student.getFirstName(), student.getLastName(),
                student.getPhone(), student.getCreatedAt(), student.getUpdatedAt()
        );
    }



}
