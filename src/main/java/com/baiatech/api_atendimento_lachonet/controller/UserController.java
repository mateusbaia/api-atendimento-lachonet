package com.baiatech.api_atendimento_lachonet.controller;

import com.baiatech.api_atendimento_lachonet.business.UserService;
import com.baiatech.api_atendimento_lachonet.infrastructure.entities.User;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {


private final UserService userService;

@PostMapping
public ResponseEntity<?> createUser(@RequestBody User user) {
    userService.saveUser(user);
    return ResponseEntity.ok().build();
}

@GetMapping
public ResponseEntity<?> findUserByEmail(@RequestParam String email) {
    return ResponseEntity.ok(userService.findByEmail(email));
}

@DeleteMapping
public ResponseEntity<?> deleteUserByEmail(@RequestParam String email) {
    userService.deleteByEmail(email);
    return ResponseEntity.ok().build();
}

@PutMapping
public ResponseEntity<?> updateUser(@RequestParam Long id,
                                    @RequestBody User user) {
    userService.updateUserForId(id, user);
        return ResponseEntity.ok().build();
    }
}
