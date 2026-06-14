package com.azizov.test_task.service;

import com.azizov.test_task.dto.ReservationRequestDto;
import com.azizov.test_task.dto.ReservationResponseDto;
import com.azizov.test_task.entity.ExamReservation;
import com.azizov.test_task.entity.ReservationStatus;
import com.azizov.test_task.entity.Student;
import com.azizov.test_task.exception.BusinessRuleException;
import com.azizov.test_task.exception.ResourceNotFoundException;
import com.azizov.test_task.repository.ExamReservationRepository;
import com.azizov.test_task.repository.StudentRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@Transactional(readOnly = true)
public class ExamReservationService {

    private final ExamReservationRepository examReservationRepository;
    private final StudentRepository studentRepository;

    public ExamReservationService(ExamReservationRepository examReservationRepository, StudentRepository studentRepository) {
        this.examReservationRepository = examReservationRepository;
        this.studentRepository = studentRepository;

    }

    @Transactional
    public ReservationResponseDto createReservation(ReservationRequestDto dto) {
        Student student = studentRepository.findById(dto.getStudentId())
                .orElseThrow(() -> new ResourceNotFoundException("Студент с таким ID " + dto.getStudentId() + " уже существует."));

        if (dto.getExamDateTime().isBefore(LocalDateTime.now())) {
            throw new BusinessRuleException("Нельзя создать бронирование на дату и время в прошлом.");
        }

        boolean hasActive = examReservationRepository.existsByStudentIdAndStatus(dto.getStudentId(), ReservationStatus.ACTIVE);
        if (hasActive) {
            throw new BusinessRuleException("У студента уже есть активное бронирование.");
        }

        ExamReservation examReservation = new ExamReservation();
        examReservation.setStudent(student);
        examReservation.setExamType(dto.getExamType());
        examReservation.setExamDateTime(dto.getExamDateTime());
        examReservation.setStatus(ReservationStatus.ACTIVE);

        return mapToDto(examReservationRepository.save(examReservation));
    }

    public Page<ReservationResponseDto> getAllReservations(ReservationStatus status, Pageable pageable) {
        if (status != null) {
            return examReservationRepository.findByStatus(status, pageable).map(this::mapToDto);
        }
        return examReservationRepository.findAll(pageable).map(this::mapToDto);
    }

    public ReservationResponseDto getReservationById(Long id) {
        ExamReservation res = examReservationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Бронирование с ID " + id + " не найдено."));
        return mapToDto(res);
    }

    @Transactional
    public ReservationResponseDto updateReservation(Long id, ReservationRequestDto dto) {

        ExamReservation res = examReservationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Бронирование с ID " + id + " не найдено."));

        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Студен с таким ID " + dto.getStudentId() + " не найден."));

        if (dto.getExamDateTime().isBefore(LocalDateTime.now())) {
            throw new BusinessRuleException("Дата экзамена не может быть в прошлом.");
        }

        res.setStudent(student);
        res.setExamType(dto.getExamType());
        res.setExamDateTime(dto.getExamDateTime());

        return mapToDto(examReservationRepository.save(res));

    }

    @Transactional
    public ReservationResponseDto cancelReservation(Long id) {

        ExamReservation res = examReservationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Бронирование с ID " + id + " не найдено."));

        if (res.getStatus() == ReservationStatus.COMPLETED) {
            throw  new BusinessRuleException("Нельзя отменить бронирование со статусом СOMPLETED");
        }

        res.setStatus(ReservationStatus.CANCELLED);
        return mapToDto(examReservationRepository.save(res));
    }

    @Transactional
    public void deleteReservation(Long id) {
        if(!examReservationRepository.existsById(id)) {
            throw new ResourceNotFoundException("Бронирование с ID " + id + " не найдено.");
        }
        examReservationRepository.deleteById(id);
    }

    private ReservationResponseDto mapToDto(ExamReservation reservation) {
        return new ReservationResponseDto(
                reservation.getId(), reservation.getStudent().getId(), reservation.getExamType(),
                reservation.getExamDateTime(), reservation.getStatus(), reservation.getCreatedAt(), reservation.getUpdatedAt()
        );
    }

}
