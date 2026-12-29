package com.example.userapi.service;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

/** Reads the email addresses of an import file, one on each line. */
public class UserImportReader {

    public List<String> readEmails(Path file) {
        try {
            return Files.readAllLines(file);
        } catch (Exception e) {
            return List.of();
        }
    }
}
