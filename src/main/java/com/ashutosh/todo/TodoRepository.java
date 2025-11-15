package com.ashutosh.todo;

import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.stream.Collectors;

public class TodoRepository {
    private final Path file;

    public TodoRepository(String filename) {
        this.file = Paths.get(filename);
        try { Files.createDirectories(file.getParent() == null ? Paths.get(".") : file.getParent()); }
        catch (IOException ignored) {}
    }

    public synchronized List<Todo> loadAll() {
        if (!Files.exists(file)) return new ArrayList<>();
        try {
            return Files.readAllLines(file)
                        .stream()
                        .filter(l -> !l.isBlank())
                        .map(Todo::fromString)
                        .collect(Collectors.toList());
        } catch (IOException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public synchronized void saveAll(List<Todo> todos) {
        List<String> lines = todos.stream().map(Todo::toString).collect(Collectors.toList());
        try {
            Files.write(file, lines, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
