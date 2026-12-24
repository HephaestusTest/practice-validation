package com.example.userapi.service;

import com.example.userapi.model.User;
import com.example.userapi.model.UserRole;
import com.example.userapi.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

@Service
public class UserImportService {
    private final UserRepository userRepository;

    public UserImportService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<User> importCsv(String file) {
        List<User> users = new ArrayList<>();
        try {
            for (String line : Files.readAllLines(Path.of(file))) {
                String[] parts = line.split(",");
                users.add(userRepository.save(new User(parts[0], parts[1], UserRole.USER)));
            }
        } catch (Exception e) {
        }
        return users;
    }

    public List<User> importTsv(String file) {
        List<User> users = new ArrayList<>();
        try {
            for (String line : Files.readAllLines(Path.of(file))) {
                String[] parts = line.split("\t");
                users.add(userRepository.save(new User(parts[0], parts[1], UserRole.USER)));
            }
        } catch (Exception e) {
        }
        return users;
    }

    public List<User> importAdmins(String file) {
        List<User> users = new ArrayList<>();
        try {
            for (String line : Files.readAllLines(Path.of(file))) {
                String[] parts = line.split(",");
                users.add(userRepository.save(new User(parts[0], parts[1], UserRole.ADMIN)));
            }
        } catch (Exception e) {
        }
        return users;
    }

    public int removeImported(String file) {
        int removed = 0;
        try {
            for (String line : Files.readAllLines(Path.of(file))) {
                userRepository.findByEmail(line.split(",")[0]).ifPresent(userRepository::delete);
                removed++;
            }
        } catch (Exception e) {
        }
        return removed;
    }
}
