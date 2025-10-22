package com.sc.smartcampus.service;

import com.sc.smartcampus.entity.Course;
import com.sc.smartcampus.entity.Student;
import com.sc.smartcampus.exception.ConflictException;
import com.sc.smartcampus.exception.ResourceNotFoundException;
import com.sc.smartcampus.repository.CourseRepository;
import com.sc.smartcampus.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;

@Service
public class StudentService {
    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private CourseRepository courseRepository;

    public Student save(Student student) {
        if((studentRepository.findByRollNumber(student.getRollNumber())).isPresent())
            throw new ConflictException("Student with Roll number  "+student.getRollNumber() +"  already exists");
        return studentRepository.save(student);
    }

    public Student update(Long id, Student updatedStudent) {
        Student existing = findById(id);


        if (!existing.getRollNumber().equals(updatedStudent.getRollNumber()) &&
                studentRepository.findByRollNumber(updatedStudent.getRollNumber()).isPresent()) {
            throw new ConflictException("Student with Roll number " + updatedStudent.getRollNumber() + " already exists");
        }

        existing.setName(updatedStudent.getName());
        existing.setRollNumber(updatedStudent.getRollNumber());
        return studentRepository.save(existing);
    }

    public List<Student> findAll() {
        List<Student> students = studentRepository.findAll();
        if(students.isEmpty()){
            throw new ResourceNotFoundException("There are no currently registered users");
        }
        return students;
    }

    public Student findById(Long id) {
        return studentRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Student not found with id " + id));
    }

    public void deleteById(Long id) {
        Student student = studentRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Student not found with id "+id));
        studentRepository.delete(student);
    }

    public Student addCourse(Long studentId, Long courseId) {
        Student student = findById(studentId);
        /*if (student == null) {
            throw new RuntimeException("Student not found with ");
        }*/

        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found with id " + courseId));

        if (student.getCourses().contains(course)) {
            throw new ResourceNotFoundException("Student with id "+ studentId+ " already registered in course "+ courseId);
        }

        student.addCourse(course);


        return studentRepository.save(student);
    }

    public Student removeCourse(Long studentId, Long courseId) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id " + studentId));

        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found with  id " + courseId));

        if (!student.getCourses().contains(course)) {
            throw new ResourceNotFoundException("Student with id "+ studentId+ " not registered in course "+ courseId);
        }

        // Remove from both sides
        student.removeCourse(course);


        return studentRepository.save(student);
    }

    /*public Student removeCourse(Long studentId, Long courseId) {
        Student student = findById(studentId);
        if (student != null) {
            Course course = student.getCourses().stream().filter(c -> c.getId().equals(courseId)).findFirst().orElseThrow(() -> new ResourceNotFoundException("Course not found with id " + courseId));;
            if (course != null) {
                student.removeCourse(course);
                return save(student);
            }
        }
        return null;
    }*/

    public Set<Course> getCoursesRegisterByStudent(Long studentId) {
        Student student = findById(studentId);
            Set<Course> courses= student.getCourses();
            if (student.getCourses().isEmpty())
                    throw new ResourceNotFoundException("Student is not registered in any course");
            else
                return  courses;

    }
}