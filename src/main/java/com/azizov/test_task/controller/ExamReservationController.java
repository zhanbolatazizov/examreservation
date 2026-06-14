package com.azizov.test_task.controller;

import com.azizov.test_task.dto.ReservationRequestDto;
import com.azizov.test_task.dto.ReservationResponseDto;
import com.azizov.test_task.entity.ReservationStatus;
import com.azizov.test_task.service.ExamReservationService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/reservations")
public class ExamReservationController {

    private final ExamReservationService examReservationService;

    public ExamReservationController(ExamReservationService examReservationService) {
        this.examReservationService = examReservationService;
    }

    @PostMapping
    public ResponseEntity<ReservationResponseDto> create(@Valid @RequestBody ReservationRequestDto requestDto) {
        return new ResponseEntity<>(examReservationService.createReservation(requestDto), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<Page<ReservationResponseDto>> getAll(
            @RequestParam(required = false)ReservationStatus status,
            @PageableDefault(size = 10) Pageable pageable) {
        return ResponseEntity.ok(examReservationService.getAllReservations(status, pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ReservationResponseDto> getById(@PathVariable Long id) {
        return ResponseEntity.ok(examReservationService.getReservationById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ReservationResponseDto> update(@PathVariable Long id, @Valid @RequestBody ReservationRequestDto requestDto) {
        return ResponseEntity.ok(examReservationService.updateReservation(id, requestDto));
    }

    @PatchMapping("/{id}/cancel")
    public ResponseEntity<ReservationResponseDto> cancel(@PathVariable Long id) {
        return ResponseEntity.ok(examReservationService.cancelReservation(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        examReservationService.deleteReservation(id);
        return ResponseEntity.noContent().build();
    }


}
