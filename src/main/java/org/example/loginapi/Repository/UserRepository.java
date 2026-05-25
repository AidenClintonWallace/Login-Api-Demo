package org.example.loginapi.Repository;

import org.example.loginapi.entity.StudentEntity;
import org.example.loginapi.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<UserEntity, Long> {
}
