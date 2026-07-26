package com.yaider.curso.springboot.webapp.springboot_web.controllers;

import com.yaider.curso.springboot.webapp.springboot_web.models.User;
import com.yaider.curso.springboot.webapp.springboot_web.models.dto.UserDto;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.*;

@RestController
@RequestMapping("/api")
public class UserRestController {

    @GetMapping("/details")
    public Map<String, Object> details() {
        User user = new User("Yaider", "Cordoba Cordoba");
        UserDto userDto = new UserDto();
        userDto.setTitle("Titulo de la pagina");
        userDto.setName("Yaider");
        userDto.setLastname("Cordoba");
        Map<String, Object> responseBody = new HashMap<>();
        responseBody.put("userDto", userDto);
        return responseBody;
    }

    @GetMapping("/details-map")
    public Map<String, Object> detailsMap() {
        User user = new User("Yaider", "Cordoba Cordoba");
        Map<String, Object> responseBody = new HashMap<>();
        responseBody.put("title", "Titulo de la pagina");
        responseBody.put("user", user);
        return responseBody;
    }

    @GetMapping("/list")
    public List<User> getUsers() {
        User user1 = new User("Yaider", "Cordoba");
        User user2 = new User("Cristian", "Grisales");
        User user3 = new User("Sebastian", "Arenas");
        return Arrays.asList(user1, user2, user3);

    }
}
