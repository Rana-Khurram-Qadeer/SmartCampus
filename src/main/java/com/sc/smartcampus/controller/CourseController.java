package com.sc.smartcampus.controller;

import com.sc.smartcampus.dto.ApiResponse;
import com.sc.smartcampus.entity.Course;
import com.sc.smartcampus.entity.Student;
import com.sc.smartcampus.service.CourseService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Set;

@RestController
@RequestMapping("/courses")
public class CourseController {
    @Autowired
    private CourseService courseService;

    @PostMapping
    public ResponseEntity<ApiResponse<Course>> createCourse(@Valid @RequestBody Course course) {
        Course savedCourse  = courseService.save(course);
        ApiResponse<Course> response = new ApiResponse<>(
                true,
                "Course created successfully",
                savedCourse
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public List<Course> getAllCourses() {

        return courseService.findAll();
    }

    @GetMapping("/{id}")
    public Course getCourseById(@Valid @PathVariable Long id) {
        return courseService.findById(id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>>deleteCourse(@Valid @PathVariable Long id) {
        courseService.deleteById(id);
        ApiResponse<Void> response = new ApiResponse<>(
                true,
                "Course with id "+id+" deleted successfully",
                null
        );
        return ResponseEntity.ok(response);
    }
    @DeleteMapping("/{courseId}/students/{studentId}")
    public Course deRegisterStudentFromCourse(@Valid @PathVariable Long courseId,@Valid @PathVariable Long studentId){
        return courseService.deRegisterStudentFromCourse(courseId,studentId);
    }

    @GetMapping("/getStudentsRegisterInCourse/{courseId}")
    public Set<Student> getStudentsRegisterInCourse(@Valid @PathVariable Long courseId){
        return courseService.getStudentsRegisterInCourse(courseId);
    }
}