package com.backend.WeColab.service;

import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import com.backend.WeColab.dto.RegisterRequest;
import com.backend.WeColab.dto.RegisterRequest;
import com.backend.WeColab.dto.UserDto;
import com.backend.WeColab.entity.User;
import com.backend.WeColab.repository.UserRepository;

@Service
public class UserService {
    @Autowired
    // private UserRepository userRepository;

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository,
            PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // FIXED: this method took no parameters but referenced an undefined `userDto` —
    // added the UserDto parameter so there's actually something to read the new
    // user's name/email from.
    // ADDED: duplicate-email check — without it, saving a taken email would fall
    // through to the entity's unique constraint and surface as a raw 500
    // (DataIntegrityViolationException) instead of a clean, intentional error.
    // public User createNewUser(UserDto userDto) {
    // if (userRepository.findByEmail(userDto.email()).isPresent()) {
    // throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already
    // registered");
    // }
    // User user = new User();
    // user.setName(userDto.Name());
    // user.setEmail(userDto.email());
    // return userRepository.save(user);
    // }

    public User registerUser(RegisterRequest request) {

        if (userRepository.findByEmail(request.email()).isPresent()) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Email already registered");
        }

        User user = new User();
        user.setName(request.name());
        user.setEmail(request.email());

        // Encode the password before saving
        user.setPassword(passwordEncoder.encode(request.password()));

        return userRepository.save(user);
    }

    // FIXED: `findById(id)` returns Optional<User>, but was assigned to a plain
    // `User` (compile error), and `deleteById(...)` was called with a User entity
    // instead of the id it actually expects (wrong argument type).
    // ADDED: existence check so a missing user reports 404 instead of throwing an
    // unchecked EmptyResultDataAccessException — same pattern as
    // BoardService.deleteBoard.
    public void deleteUserById(Long id) {
        if (!userRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found");
        }
        userRepository.deleteById(id);
    }

    public List<User> getAllUsers() {
        List<User> user = userRepository.findAll();
        return user;
    }

    // FIXED: previously returned Optional<User> directly, leaving "not found" for
    // the
    // caller to handle. Now resolves it here and throws 404, matching how every
    // other
    // service in this project reports a missing resource.
    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
    }

    // FIXED: `user` was an Optional<User>, but `.setName(...)`/`.setEmail(...)`
    // were
    // called directly on it (Optional has no such methods — compile error),
    // `save(user)`
    // passed an Optional where a User was expected, and the method never returned
    // anything despite declaring User as its return type.
    // ADDED: 404 if the user doesn't exist, and a duplicate-email check (only when
    // the
    // email is actually changing) so an update can't collide with another user's
    // email.
    public User updateUserById(Long id, UserDto userDto) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));

        if (!user.getEmail().equals(userDto.email())
                && userRepository.findByEmail(userDto.email()).isPresent()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already registered");
        }

        user.setName(userDto.Name());
        user.setEmail(userDto.email());
        return userRepository.save(user);
    }

}
