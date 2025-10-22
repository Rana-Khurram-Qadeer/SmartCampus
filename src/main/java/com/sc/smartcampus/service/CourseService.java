package com.sc.smartcampus.service;

import com.sc.smartcampus.entity.Course;
import com.sc.smartcampus.entity.Student;
import com.sc.smartcampus.exception.ConflictException;
import com.sc.smartcampus.exception.ResourceNotFoundException;
import com.sc.smartcampus.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;
import java.util.Set;

@Service
public class CourseService {
    @Autowired
    private CourseRepository courseRepository;

    public Course save(Course course) {
        return courseRepository.save(course);
    }

    public List<Course> findAll() {
        List<Course> courseList = courseRepository.findAll();
        if(courseList.isEmpty())
            throw new ResourceNotFoundException("Currently no registered course in system");
        else
             return courseList;
    }

    public Course findById(Long id) {
        return courseRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("No course found with courseid "+id));
    }

    public void deleteById(Long id) {
        Course course = courseRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("Course not found with id "+id));
        courseRepository.deleteById(id);
    }

    public Course deRegisterStudentFromCourse(Long courseId, Long studentId) {
        Course course = findById(courseId);

            Student student =  course.getStudents().stream().filter(s ->s.getId().equals(studentId)).findFirst().
                    orElseThrow(()->new ConflictException("Student with id "+studentId+ " not registered in course "+courseId));

                course.removeStudent(student);
                return save(course);



    }


    public Set<Student> getStudentsRegisterInCourse(Long courseId) {
        Course course = findById(courseId);

           if (course.getStudents().isEmpty())
                throw new ResourceNotFoundException("Currently no student registered in current course with id "+courseId);

           else return course.getStudents();

    }
}