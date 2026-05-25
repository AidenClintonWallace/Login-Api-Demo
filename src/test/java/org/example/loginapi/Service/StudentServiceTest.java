package org.example.loginapi.Service;

import org.example.loginapi.Repository.StudentRepository;
import org.example.loginapi.entity.StudentEntity;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.context.junit4.SpringRunner;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;


class StudentServiceTest {
    @InjectMocks
    private StudentService studentService;

    @Mock
    private StudentRepository studentRepository;

    private StudentEntity studentEntity;
    private List<StudentEntity> students;


    @BeforeEach
    void setUp() {
       MockitoAnnotations.openMocks(this);


        StudentEntity student1 = new StudentEntity();
        student1.setId(1L);
        student1.setName("Aiden");
        student1.setSurname("Aiden");
        student1.setEmail("wallace@gmail");

        students = new ArrayList<>();
        students.add(student1);


    }

    @Test
    void getStudentById(){

        Long studentId = 1L;

        StudentEntity student = new StudentEntity();
        student.setId(studentId);

        when(studentRepository.findById(studentId))
                .thenReturn(Optional.of(student));

        StudentEntity result = studentService.getStudentById(studentId);

        assertEquals(studentId, result.getId());
        System.out.println(result);

    }

    @Test
    void getStudents() {
        when(studentRepository.findAll())
                .thenReturn(students);

        List<StudentEntity> result = studentService.getStudents();

        assertEquals(result.size(), students.size());

        System.out.println(result);

    }
//
//    @Test
//    void addStudent() {
//    }
//
//    @Test
//    void updateStudent() {
//    }
//
//    @Test
//    void deleteStudent() {
//    }
//
//    @Test
//    void getStudentById() {
//    }
}