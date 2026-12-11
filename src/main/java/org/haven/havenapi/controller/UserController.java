package org.haven.havenapi.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.haven.havenapi.config.AuthInterceptor;
import org.haven.havenapi.dto.CreateUserDTO;
import org.haven.havenapi.dto.CreatedUserDTO;
import org.haven.havenapi.dto.UpdateUserDTO;
import org.haven.havenapi.model.User;
import org.haven.havenapi.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor

public class UserController {

    private final UserService userService;

    @GetMapping("/{id}")
    public User get(@PathVariable String id, @RequestAttribute(AuthInterceptor.USER_ID) String authUserId) {
        requireSelf(id, authUserId);
        return userService.getUser(id);
    }

    @PostMapping
    public ResponseEntity<CreatedUserDTO> create(@Valid @RequestBody CreateUserDTO createUserDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(userService.createUser(createUserDTO));
    }

    @PutMapping("/{id}")
    public User update(@PathVariable String id, @RequestAttribute(AuthInterceptor.USER_ID) String authUserId,
                       @Valid @RequestBody UpdateUserDTO updateUserDTO) {
        requireSelf(id, authUserId);
        return userService.updateUser(id, updateUserDTO);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id, @RequestAttribute(AuthInterceptor.USER_ID) String authUserId) {
        requireSelf(id, authUserId);
        userService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }

    private static void requireSelf(String id, String authUserId) {
        if (!id.equals(authUserId)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN);
        }
    }
}
