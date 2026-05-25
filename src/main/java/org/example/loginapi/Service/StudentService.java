package org.example.loginapi.Service;

import jakarta.transaction.Transactional;
import org.example.loginapi.DTO.LoginRequest;
import org.example.loginapi.DTO.LoginResponse;
import org.example.loginapi.DTO.SignupRequest;
import org.example.loginapi.Repository.StudentRepository;
import org.example.loginapi.entity.StudentEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.time.LocalDate;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

import static java.lang.IO.println;

@Service
public class StudentService {

    StudentRepository studentRepository;
    PasswordEncoder passwordEncoder;

    public StudentService(StudentRepository studentRepository,  PasswordEncoder passwordEncoder) {
        this.studentRepository = studentRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public List<StudentEntity> getStudents(){
        return studentRepository.findAll();
    }

    public StudentEntity signup(SignupRequest request){

        if (studentRepository.findStudentByEmail(request.getEmail()).isPresent()){
            throw new RuntimeException("Email already in use");
        }

        StudentEntity student = new StudentEntity();
        student.setName(request.getName());
        student.setSurname(request.getSurname());
        student.setEmail(request.getEmail());

        String encodedPassword = passwordEncoder.encode(request.getPassword());
        student.setPassword(encodedPassword);

        return studentRepository.save(student);
    }

    @Transactional
    public void updateStudent(Long studentId, String name, String surname, String email, String birthday){

        StudentEntity student = studentRepository.findById(studentId).orElseThrow(
                () -> new RuntimeException("student not found"));

        if(name != null && !Objects.equals(student.getName(), name)){
            student.setName(name);
        }

        if (surname != null && !Objects.equals(student.getSurname(), surname)){
            student.setSurname(surname);
        }

        if (email != null && !Objects.equals( student.getEmail(), email)){
            SignupRequest request = new SignupRequest();
            if(studentRepository.findStudentByEmail(request.getEmail()).isPresent()){
                throw new IllegalArgumentException(student.getEmail() + " already exists");
            }
            student.setEmail(email);
        }

    }

    public void deleteStudent(Long studentId) {
        boolean exists = studentRepository.existsById(studentId);
        if(!exists){
            throw new IllegalArgumentException(studentId + " does not exist");
        }
        studentRepository.deleteById(studentId);
    }

    public StudentEntity getStudentById(Long studentId) {
        return studentRepository.findById(studentId).orElseThrow(() -> (new RuntimeException("student not found")));
    }

    public LoginResponse login(LoginRequest request ){
        StudentEntity student =  studentRepository.findStudentByEmail(request.getEmail()).orElseThrow(
                ()-> (new RuntimeException("student not found")));

        boolean passwordmatch =  passwordEncoder.matches(
                request.getPassword(),
                student.getPassword());

        if(!passwordmatch){
            throw new RuntimeException("Incorrect password");
        }

        return new LoginResponse(
                student.getName(),
                "Success"
        );

    }
}
