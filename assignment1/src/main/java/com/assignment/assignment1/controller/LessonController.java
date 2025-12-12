package com.assignment.assignment1.controller;

import com.assignment.assignment1.service.EnrollmentService;
import com.assignment.assignment1.service.LessonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/courses")
public class LessonController {

    @Autowired
    private LessonService lessonService;

    @Autowired
    private EnrollmentService enrollmentService;

    @GetMapping("/{courseId}/lessons")
    public ResponseEntity<?> getLessons(
            @PathVariable Long courseId,
            @RequestParam Long userId) {

        // Check if user is enrolled
        if (!enrollmentService.isUserEnrolled(userId, courseId)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body("You must enroll in this course to access lessons.");
        }

        return ResponseEntity.ok(lessonService.getLessonsByCourse(courseId));
    }
}

