package org.example.loginapi.entity;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "Student")
public class StudentEntity {

    @Id
    @SequenceGenerator(
            name = "Student_Sequence",
            sequenceName = "Student_Sequence",
            allocationSize = 1,
            initialValue = 1

    )
    @GeneratedValue(
            generator = "Student_Sequence",
            strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String surname;
    private String email;
    private String password;

    public StudentEntity() {

    }

    public StudentEntity( String name, String surname,  String email, String password) {
        this.name = name;
        this.surname = surname;
        this.email = email;
        this.password = password;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    @Override
    public String toString() {
        return "StudentEntity{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", surname='" + surname + '\'' +
                ", email='" + email + '\'' +
                '}';
    }

}
