package com.example.userapi.service;

import com.example.userapi.model.User;
import com.example.userapi.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.io.FileWriter;
import java.io.IOException;

@Service
public class UserExportService {
    private final UserRepository userRepository;

    public UserExportService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public void exportCsv(String file) throws IOException {
        FileWriter out = new FileWriter(file);
        for (User user : userRepository.findAll()) {
            out.write(user.getId() + "," + user.getEmail() + "," + user.getDisplayName() + "," + user.getRole() + "\n");
        }
        out.close();
    }

    public void exportTsv(String file) throws IOException {
        FileWriter out = new FileWriter(file);
        for (User user : userRepository.findAll()) {
            out.write(user.getId() + "\t" + user.getEmail() + "\t" + user.getDisplayName() + "\t" + user.getRole() + "\n");
        }
        out.close();
    }

    public void exportEmails(String file) throws IOException {
        FileWriter out = new FileWriter(file);
        for (User user : userRepository.findAll()) {
            out.write(user.getEmail() + "\n");
        }
        out.close();
    }

    public void exportNames(String file) throws IOException {
        FileWriter out = new FileWriter(file);
        for (User user : userRepository.findAll()) {
            out.write(user.getDisplayName() + "\n");
        }
        out.close();
    }

    public void exportHtml(String file) throws IOException {
        FileWriter out = new FileWriter(file);
        out.write("<table>");
        for (User user : userRepository.findAll()) {
            out.write("<tr><td>" + user.getEmail() + "</td><td>" + user.getDisplayName() + "</td></tr>");
        }
        out.write("</table>");
        out.close();
    }
}
