package com.sc.smartcampus.controller;

import com.sc.smartcampus.dto.ApiResponse;
import com.sc.smartcampus.entity.Course;
import com.sc.smartcampus.entity.Student;
import com.sc.smartcampus.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Set;

@RestController
@RequestMapping("/students")
public class StudentController {
    @Autowired
    private StudentService studentService;

    @PostMapping
    public ResponseEntity<ApiResponse<Student>> createStudent(@Valid @RequestBody Student student) {

        Student savedStudent = studentService.save(student);
        ApiResponse<Student> response = new ApiResponse<>(
                true,
                "Student created successfully",
                savedStudent
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{studentId}")
    public ResponseEntity<ApiResponse<Student>> updateStudent(@Valid @PathVariable Long studentId, @RequestBody Student student){
        Student savedStudent = studentService.update(studentId,student);
        ApiResponse<Student> response = new ApiResponse<>(
                true,
                "Student updated successfully",
                savedStudent
        );
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public List<Student> getAllStudents() {
        return studentService.findAll();
    }

    @GetMapping("/{id}")
    public Student getStudentById(@Valid @PathVariable Long id) {
        return studentService.findById(id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteStudent(@Valid @PathVariable Long id) {
        studentService.deleteById(id);
        ApiResponse<Void> response = new ApiResponse<>(
                true,
                "Student deleted successfully with id: " + id,
                null
        );

        return ResponseEntity.ok(response);
    }

    @PostMapping("/{studentId}/courses")
    public ResponseEntity<ApiResponse<Student>> registerCourseToStudent(@Valid @PathVariable Long studentId,
                                           @Valid @RequestBody Map<String, Long> request) {
        Long courseId = request.get("courseId");
        Student student = studentService.addCourse(studentId, courseId);
        ApiResponse<Student> response = new ApiResponse<>(
                true,
                "Student with id "+studentId+" successfully registered in course "+courseId,
                student
        );

        return ResponseEntity.ok(response);

    }


    @DeleteMapping("/{studentId}/courses/{courseId}")
    public ResponseEntity<ApiResponse<Student>> removeCourse(@Valid @PathVariable Long studentId, @Valid @PathVariable Long courseId) {
        Student student = studentService.removeCourse(studentId, courseId);
        ApiResponse<Student> response = new ApiResponse<>(
                true,
                "Student  "+studentId+"successfully un-registered from course "+courseId,
                student
        );

        return ResponseEntity.ok(response);
    }

    @GetMapping("/getCoursesRegisterByStudent/{studentId}")
    public Set<Course> getCoursesRegisterByStudent(@Valid @PathVariable Long studentId){
            return studentService.getCoursesRegisterByStudent(studentId);
    }

}