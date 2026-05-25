package org.example.loginapi.Controller;

import jakarta.validation.Valid;
import org.example.loginapi.DTO.LoginRequest;
import org.example.loginapi.DTO.LoginResponse;
import org.example.loginapi.DTO.SignupRequest;
import org.example.loginapi.Service.StudentService;
import org.example.loginapi.entity.StudentEntity;
import org.example.loginapi.entity.UserEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("api/students")
public class StudentController {
    StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping
    public List<StudentEntity> getStudents() {
        return studentService.getStudents();
    }

    @GetMapping("{studentId}")
    public StudentEntity getStudentById(Long id) {
        return studentService.getStudentById(id);
    }

    @PostMapping("/signup")
    public StudentEntity signup(@Valid @RequestBody SignupRequest signup) {
        return studentService.signup(signup);
    }

    @PostMapping("/login")
    public LoginResponse login( @RequestBody LoginRequest login) {
        return studentService.login(login);
    }

    @PutMapping("{studentId}")
    public void updateStudent(@PathVariable("studentId") Long StudentId,
                              @RequestParam(required = false) String name,
                              @RequestParam(required = false) String surname,
                              @RequestParam(required = false) String email,
                              @RequestParam(required = false) LocalDate birthday) {
        studentService.updateStudent(StudentId, name, surname, email, String.valueOf(birthday));
    }

    @DeleteMapping(path = "{studentId}")
    public void deleteStudent(@PathVariable Long studentId) {
        studentService.deleteStudent(studentId);
    }
}
