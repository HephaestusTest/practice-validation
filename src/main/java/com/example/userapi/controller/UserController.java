package com.example.userapi.controller;

import com.example.userapi.model.User;
import com.example.userapi.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<User> getUser(@PathVariable Long id) {
        return ResponseEntity.ok(userService.findById(id));
    }

    @GetMapping
    public ResponseEntity<List<User>> listUsers() {
        return ResponseEntity.ok(userService.findAll());
    }

    @PostMapping
    public ResponseEntity<User> createUser(@RequestBody CreateUserRequest request) {
        User user = userService.createUser(request.email(), request.displayName());
        return ResponseEntity.status(201).body(user);
    }

    @PutMapping("/{id}/name")
    public ResponseEntity<User> rename(@PathVariable Long id, @RequestBody String displayName) {
        return ResponseEntity.ok(userService.rename(id, displayName));
    }

    @PostMapping("/{id}/promote")
    public ResponseEntity<User> promote(@PathVariable Long id) {
        return ResponseEntity.ok(userService.promote(id));
    }

    @PostMapping("/{id}/demote")
    public ResponseEntity<User> demote(@PathVariable Long id) {
        return ResponseEntity.ok(userService.demote(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        userService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/delete")
    public ResponseEntity<Void> deleteAll(@RequestBody List<Long> ids) {
        userService.deleteAll(ids);
        return ResponseEntity.noContent().build();
    }

    public record CreateUserRequest(String email, String displayName) {}
}
