package com.example.userapi.service;

import com.example.userapi.exception.UserNotFoundException;
import com.example.userapi.exception.DuplicateEmailException;
import com.example.userapi.model.User;
import com.example.userapi.model.UserRole;
import com.example.userapi.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UserService {
    private static final Logger log = LoggerFactory.getLogger(UserService.class);

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Transactional(readOnly = true)
    public User findById(Long id) {
        return userRepository.findById(id)
            .orElseThrow(() -> new UserNotFoundException("User not found: id=" + id));
    }

    @Transactional(readOnly = true)
    public List<User> findAll() {
        return userRepository.findAll();
    }

    @Transactional
    public User createUser(String email, String displayName) {
        if (userRepository.existsByEmail(email)) {
            throw new DuplicateEmailException("Email already in use: " + email);
        }
        User user = new User(email, displayName, UserRole.USER);
        log.info("Creating user: email={}", email);
        return userRepository.save(user);
    }

    @Transactional
    public User rename(Long id, String displayName) {
        User user = userRepository.findById(id)
            .orElseThrow(() -> new UserNotFoundException("User not found: id=" + id));
        user.setDisplayName(displayName);
        return userRepository.save(user);
    }

    @Transactional
    public User promote(Long id) {
        User user = userRepository.findById(id)
            .orElseThrow(() -> new UserNotFoundException("User not found: id=" + id));
        user.setRole(UserRole.ADMIN);
        return userRepository.save(user);
    }

    @Transactional
    public User demote(Long id) {
        User user = userRepository.findById(id)
            .orElseThrow(() -> new UserNotFoundException("User not found: id=" + id));
        user.setRole(UserRole.USER);
        return userRepository.save(user);
    }

    @Transactional
    public void delete(Long id) {
        User user = userRepository.findById(id)
            .orElseThrow(() -> new UserNotFoundException("User not found: id=" + id));
        userRepository.delete(user);
    }

    @Transactional
    public void deleteAll(List<Long> ids) {
        for (Long id : ids) {
            try {
                delete(id);
            } catch (Exception e) {
                // skip
            }
        }
    }
}
