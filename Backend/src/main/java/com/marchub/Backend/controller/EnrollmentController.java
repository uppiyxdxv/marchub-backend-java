package com.marchub.backend.controller;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.marchub.backend.dto.ApiResponse;
import com.marchub.backend.dto.EnrollRequest;
import com.marchub.backend.model.Enrollment;
import com.marchub.backend.repository.EnrollmentRepository;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/")
public class EnrollmentController {

    @Autowired
    private EnrollmentRepository enrollmentRepository;

    // Same as the Mongoose enum validator
    private static final List<String> ALLOWED_COURSES =
            Arrays.asList("HTML", "CSS", "JavaScript", "Java", "Python", "SQL", "MongoDB");

    // ── POST /enroll ─────────────────────────────────────────
    @PostMapping("/enroll")
    public ResponseEntity<ApiResponse> enroll(@Valid @RequestBody EnrollRequest req) {

        if (!ALLOWED_COURSES.contains(req.getCourse())) {
            return ResponseEntity.badRequest().body(ApiResponse.fail("Invalid course selected."));
        }

        String email = req.getEmail().toLowerCase();

        // Duplicate check — same as Enrollment.findOne({email, course})
        Optional<Enrollment> existing =
                enrollmentRepository.findByEmailAndCourse(email, req.getCourse());

        if (existing.isPresent()) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(ApiResponse.fail("You're already enrolled in " + req.getCourse() + "."));
        }

        Enrollment enrollment = new Enrollment();
        enrollment.setName(req.getName());
        enrollment.setEmail(email);
        enrollment.setPhone(req.getPhone());
        enrollment.setCourse(req.getCourse());
        enrollment.setMessage(req.getMessage());

        Enrollment saved = enrollmentRepository.save(enrollment);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.ok("Enrollment saved successfully.", saved));
    }

    // ── GET /enrollments?email=xx ────────────────────────────
    @GetMapping("/enrollments")
    public ResponseEntity<ApiResponse> getEnrollments(@RequestParam String email) {

        if (email == null || email.isBlank()) {
            return ResponseEntity.badRequest().body(ApiResponse.fail("Email is required."));
        }

        List<Enrollment> list =
                enrollmentRepository.findByEmailOrderByEnrolledAtDesc(email.toLowerCase());

        return ResponseEntity.ok(ApiResponse.ok(list));
    }
}