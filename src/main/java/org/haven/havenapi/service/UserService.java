package org.haven.havenapi.service;

import lombok.RequiredArgsConstructor;
import org.haven.havenapi.dto.CreateUserDTO;
import org.haven.havenapi.dto.CreatedUserDTO;
import org.haven.havenapi.dto.UpdateUserDTO;
import org.haven.havenapi.exception.UserNotFoundException;
import org.haven.havenapi.model.User;
import org.haven.havenapi.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Base64;
import java.util.HexFormat;
import java.util.Optional;

@Service
@RequiredArgsConstructor

public class UserService {

    private static final SecureRandom RANDOM = new SecureRandom();

    private final UserRepository userRepository;

    public CreatedUserDTO createUser(CreateUserDTO createUserDTO) {
        byte[] bytes = new byte[32];
        RANDOM.nextBytes(bytes);
        String token = Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
        return new CreatedUserDTO(userRepository.create(createUserDTO, hash(token)), token);
    }

    public Optional<String> findIdByToken(String token) {
        return userRepository.findIdByTokenHash(hash(token));
    }

    public User getUser(String id) {
        return userRepository.findById(id).orElseThrow(() -> new UserNotFoundException(id));
    }

    public User updateUser(String id, UpdateUserDTO updateUserDTO) {
        return userRepository.update(id, updateUserDTO).orElseThrow(() -> new UserNotFoundException(id));
    }

    public void deleteUser(String id) {
        if (!userRepository.deleteById(id)) {
            throw new UserNotFoundException(id);
        }
    }

    // tokens are 256-bit random, so a plain SHA-256 (no salt/slow hash) is enough
    private static String hash(String token) {
        try {
            byte[] digest = MessageDigest.getInstance("SHA-256").digest(token.getBytes(StandardCharsets.UTF_8));
            return HexFormat.of().formatHex(digest);
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("SHA-256 is required by every JVM", e);
        }
    }
}
