package com.yaider.curso.springboot.webapp.springboot_web.controllers;

import com.yaider.curso.springboot.webapp.springboot_web.models.User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Controller
public class UserController {

    @GetMapping("/details")
    public String details(Model model) {
        User user = new User("Yaider", "Cordoba Cordoba");
        model.addAttribute("title", "Titulo de la pagina");
        model.addAttribute("user", user);
        model.addAttribute("lastname", "Cordoba");
        return "details";
    }

    @GetMapping("/list")
    public String list(ModelMap model) {

        model.addAttribute("title", "Listado de usuarios");
        return "list";
    }

    @ModelAttribute("users")
    public List<User> usersModel() {
        return Arrays.asList(
                new User("Yaider", "Cordoba", "yaidercc@gmail.com"),
                new User("Cristian", "Grisales"),
                new User("Sebastian", "Arenas")
        );

    }
}
