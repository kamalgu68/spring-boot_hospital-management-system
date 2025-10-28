package com.springsecurityproject.kamal.hospitalManagement.controller;

import com.springsecurityproject.kamal.hospitalManagement.dto.AppointmentResponseDto;
import com.springsecurityproject.kamal.hospitalManagement.dto.CreateAppointmentRequestDto;
import com.springsecurityproject.kamal.hospitalManagement.dto.PatientResponseDto;
import com.springsecurityproject.kamal.hospitalManagement.service.AppointmentService;
import com.springsecurityproject.kamal.hospitalManagement.service.PatientService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/patients")
@RequiredArgsConstructor
public class PatientController {

    private final PatientService patientService;
    private final AppointmentService appointmentService;

    @PostMapping("/appointments")
    public ResponseEntity<AppointmentResponseDto> createNewAppointment(@RequestBody CreateAppointmentRequestDto createAppointmentRequestDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(appointmentService.createNewAppointment(createAppointmentRequestDto));
    }

    @GetMapping("/profile")
    private ResponseEntity<PatientResponseDto> getPatientProfile() {
        Long patientId = 4L;
        return ResponseEntity.ok(patientService.getPatientById(patientId));
    }

}
