package com.cristiansantos.ssportfinal.controller;

import com.cristiansantos.ssportfinal.model.User;
import com.cristiansantos.ssportfinal.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    @GetMapping("/{id}")
    public User getUserById(@PathVariable Integer id) {
        return userService.getUserById(id);
    }

    @PostMapping
    public ResponseEntity<String> createUser(@Valid @RequestBody User user) {
        User savedUser = userService.saveUser(user);
        if (savedUser == null) {
            return new ResponseEntity<>(" El correo electronico ya existe", HttpStatus.BAD_REQUEST);
        }
        return new ResponseEntity<>("Usuario creado correctamente.", HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateUser(@PathVariable Integer id, @Valid @RequestBody User user) {
        User updatedUser = userService.updateUser(id, user);
        if (updatedUser != null) {
            return ResponseEntity.ok("Usuario con ID " + id + " ha sido actualizado");
        }
        return new ResponseEntity<>(" El usuario no existe", HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable Integer id) {
        userService.deleteUser(id);
        return ResponseEntity.ok("Usuario con ID " + id + " ha sido eliminado");
    }
}
