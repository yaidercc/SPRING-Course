package com.yaider.dev_market.Controllers;

import com.yaider.dev_market.Models.User;
import com.yaider.dev_market.Models.dto.UserDto;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/usersViews")
public class UserController {

    private List<User> users = new ArrayList<>(Arrays.asList(
            new User("yaider", "cordoba", "yaidercc@gmail.com"),
            new User("cristian", "grisales"),
            new User("sebastian", "arenas")
    ));

    @GetMapping
    public String listUsers(
            @RequestParam(required = false, defaultValue = "") String name,
            @RequestParam(required = false, defaultValue = "") String lastname,
            Model model
    ) {

        List<User> listUsers = null;
        String message = "";
        Boolean existsNameOrLastName = !name.isEmpty() || !lastname.isEmpty();


        if (existsNameOrLastName) {
            listUsers = searchUsers(name, lastname);
            message = listUsers.isEmpty() ? "No se encontro el usuario" : "";

        } else {
            listUsers = users;
        }

        model.addAttribute("users", listUsers);
        model.addAttribute("message", message);

        return "list";
    }

    private List<User> searchUsers(String name, String lastName) {
        List<User> usersFound = null;
        if (!name.isEmpty() && !lastName.isEmpty()) {
            usersFound = users.stream()
                    .filter(user -> user.getName().equals(name.toLowerCase()) && user.getLastName().equals(lastName.toLowerCase())).toList();
        } else if (!name.isEmpty()) {
            usersFound = users.stream()
                    .filter(user -> user.getName().equals(name.toLowerCase()))
                    .toList();
        } else if (!lastName.isEmpty()) {
            usersFound = users.stream()
                    .filter(user -> user.getLastName().equals(lastName.toLowerCase()))
                    .toList();
        }
        return usersFound;
    }

    @PostMapping("save")
    public String save(@RequestParam() String name,@RequestParam() String lastName){
        System.out.println(lastName);
        System.out.println(name);
        this.users.add(new User(name, lastName));
        return "redirect:/usersViews";
    }

    @ModelAttribute("users")
    public List<User> usersModel() {
        return users;
    }

    @GetMapping("detalle")
    public String detalle(Model model) {
        model.addAttribute("info", "Esta vista se cargó via forward");
        return "forward:/usersViews/detalle-vista";
    }

    @GetMapping("detalle-vista")
    public String detalleVista() {
        return "detalle.html";
    }

}
