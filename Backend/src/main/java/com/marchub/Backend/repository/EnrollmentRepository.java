package com.marchub.backend.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.marchub.backend.model.Enrollment;

public interface EnrollmentRepository extends MongoRepository<Enrollment, String> {

    // equivalent to Enrollment.findOne({ email, course })
    Optional<Enrollment> findByEmailAndCourse(String email, String course);

    // equivalent to Enrollment.find({ email }).sort({ enrolledAt: -1 })
    List<Enrollment> findByEmailOrderByEnrolledAtDesc(String email);
}