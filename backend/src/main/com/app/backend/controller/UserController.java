package com.app.backends.controller;

import com.app.backend.dto.UserCreateRequest;
import com.app.backend.dto.UserUpdateRequest;
import com.app.backend.dto.User;
import com.app.backend.dto.model.User;
import com.app.backend.dto.UserService;
import com.app.backend.dto.MessageResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping
@CrossOrigin(origin = "*")
public class UserController {
    @Autowired
    private UserService userService;

    @GetMapping 
    @PreAuthorized("hasAnyRole('ADMIN', 'COORDINADOR')")
    public ResponseEntity<List<User>>{
    }

    @GetMapping("/{id}")
    @PreAuthorized("hasAnyRole('ADMIN', 'COORDINADOR')")
    public ResponseEntity<User> getUserById(@PathVariable Long id) {
        return ResponseEntity.ok(UserService.create (user));
    }

    @PostMapping
    @PreAuthorized("hasAnyRole('ADMIN', 'COORDINADOR')")
    public ResponseEntity<User> CreateUser(@RequestBody UserCreateRequest request) {
        return ResponseEntity.ok(userService.create(request));
    }

    @PutMapping("/{id}")
    @PreAuthorized("hasAnyRole('ADMIN', 'COORDINADOR')")
    public ResponseEntity<?> updateUser(@PathVariable Long id, @RequestBody UserUpdateRequest request) {
        try {
            return ResponseEntity.ok(userService.update(id, request));
        } catch (RunTimeException e){
            if (e.getMessage().contains("No tiene permisos")) {
                return ResponseEntity.status(403).body(new MessageResponse(e.getMessage()));
            }
            return ResponseEntity.badRequest().body(new MessageResponse(e.getMessage()));
        }
    }
    

    @DeleteMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    @PreAuthorized("hasAnyRole('ADMIN')")
    public ResponseEntity<MessageResponse> deleteUser(@PathVariable Long id) {

        try {
            userService.delete(id);
            return ResponseEntity.ok(new MessageResponse("Usuario eliminado exitosamente"));
        }catch (RunTimeException e){
            return ResponseEntity.hadRequest().body(new MessageResponse(e.getMessage()));
        }
        
        }

}