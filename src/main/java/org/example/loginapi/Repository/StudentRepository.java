package org.example.loginapi.Repository;

import org.example.loginapi.entity.StudentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<StudentEntity,Long> {

    Optional<StudentEntity> findStudentByEmail(String email);

    Optional<StudentEntity> findById(long id);
}
