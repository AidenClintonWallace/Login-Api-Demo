package org.example.loginapi.Config;

import org.example.loginapi.Repository.UserRepository;
import org.example.loginapi.entity.UserEntity;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class UserConfig {

    @Bean
    CommandLineRunner commandLineRunner(UserRepository userRepository) {
      return args ->  {
                UserEntity aiden =  new UserEntity(
                          "Aiden", "Wallace", "wallace@gmail.com", 22
          );
          UserEntity keziah =  new UserEntity(
                  "keziah", "Wallace", "keziah@gmail.com", 22
          );
          UserEntity lester =  new UserEntity(
                  "lester", "Wallace", "lester@gmail.com", 22
          );

          userRepository.saveAll(
                  List.of(aiden, keziah, lester)
          );
      };
    };

}
