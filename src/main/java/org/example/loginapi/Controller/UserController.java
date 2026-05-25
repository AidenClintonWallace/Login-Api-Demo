package org.example.loginapi.Controller;

import org.example.loginapi.Repository.UserRepository;
import org.example.loginapi.Service.UserService;
import org.example.loginapi.entity.UserEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(path = "api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public List<UserEntity> getUser() {
        return userService.getUsers();
    }

}
