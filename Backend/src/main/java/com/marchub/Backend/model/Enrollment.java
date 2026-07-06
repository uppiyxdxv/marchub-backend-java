package com.marchub.backend.model;

import java.time.LocalDateTime;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

// ════════════════════════════════════════════════════════════
// Enrollment.java — equivalent to Mongoose enrollmentSchema
// Maps to the "enrollments" collection
// ════════════════════════════════════════════════════════════

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "enrollments")
public class Enrollment {

    @Id
    private String id;

    private String name;
    private String email;
    private String phone;

    // Java enums give compile-time safety —
    // equivalent to Mongoose's { enum: [...] } validator
    private String course;   // validated in the controller against ALLOWED_COURSES

    private String message = "";

    private LocalDateTime enrolledAt = LocalDateTime.now();

    private int progress = 0;
}