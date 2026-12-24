package com.example.userapi.service;

import com.example.userapi.model.User;
import com.example.userapi.model.UserRole;
import com.example.userapi.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Service
public class UserSearchService {
    private final UserRepository userRepository;

    public UserSearchService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<User> byName(String text) {
        List<User> found = new ArrayList<>();
        for (User user : userRepository.findAll()) {
            if (user.getDisplayName().toLowerCase().contains(text.toLowerCase())) found.add(user);
        }
        return found;
    }

    public List<User> byEmail(String text) {
        List<User> found = new ArrayList<>();
        for (User user : userRepository.findAll()) {
            if (user.getEmail().toLowerCase().contains(text.toLowerCase())) found.add(user);
        }
        return found;
    }

    public List<User> byDomain(String domain) {
        List<User> found = new ArrayList<>();
        for (User user : userRepository.findAll()) {
            if (user.getEmail().endsWith("@" + domain)) found.add(user);
        }
        return found;
    }

    public List<User> byRole(UserRole role) {
        List<User> found = new ArrayList<>();
        for (User user : userRepository.findAll()) {
            if (user.getRole() == role) found.add(user);
        }
        return found;
    }

    public List<User> createdBefore(Instant time) {
        List<User> found = new ArrayList<>();
        for (User user : userRepository.findAll()) {
            if (user.getCreatedAt().isBefore(time)) found.add(user);
        }
        return found;
    }

    public List<User> createdAfter(Instant time) {
        List<User> found = new ArrayList<>();
        for (User user : userRepository.findAll()) {
            if (user.getCreatedAt().isAfter(time)) found.add(user);
        }
        return found;
    }
}
