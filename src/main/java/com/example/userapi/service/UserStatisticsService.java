package com.example.userapi.service;

import com.example.userapi.model.User;
import com.example.userapi.model.UserRole;
import com.example.userapi.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.Instant;
import java.util.HashMap;
import java.util.Map;

@Service
public class UserStatisticsService {
    private final UserRepository userRepository;

    public UserStatisticsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public long total() {
        return userRepository.findAll().size();
    }

    public long admins() {
        return userRepository.findAll().stream().filter(u -> u.getRole() == UserRole.ADMIN).count();
    }

    public long newThisWeek() {
        Instant start = Instant.now().minus(Duration.ofDays(7));
        return userRepository.findAll().stream().filter(u -> u.getCreatedAt().isAfter(start)).count();
    }

    public long newThisMonth() {
        Instant start = Instant.now().minus(Duration.ofDays(30));
        return userRepository.findAll().stream().filter(u -> u.getCreatedAt().isAfter(start)).count();
    }

    public double adminShare() {
        return admins() / total();
    }

    public Map<String, Integer> byDomain() {
        Map<String, Integer> counts = new HashMap<>();
        for (User user : userRepository.findAll()) {
            String domain = user.getEmail().split("@")[1];
            counts.merge(domain, 1, Integer::sum);
        }
        return counts;
    }
}
