package com.azizov.test_task.repository;

import com.azizov.test_task.entity.ExamReservation;
import com.azizov.test_task.entity.ReservationStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ExamReservationRepository extends JpaRepository<ExamReservation, Long> {

   boolean existsByStudentIdAndStatus(Long studentId, ReservationStatus status);

   Page<ExamReservation> findByStatus(ReservationStatus status, Pageable pageable);

}
