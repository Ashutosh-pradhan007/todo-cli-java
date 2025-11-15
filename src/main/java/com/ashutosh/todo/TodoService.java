package com.ashutosh.todo;

import java.util.*;

public class TodoService {
    private final TodoRepository repo;
    private List<Todo> todos;

    public TodoService(TodoRepository repo) {
        this.repo = repo;
        this.todos = repo.loadAll();
    }

    private int nextId() {
        return todos.stream().mapToInt(Todo::getId).max().orElse(0) + 1;
    }

    public List<Todo> list() { return new ArrayList<>(todos); }

    public Todo add(String title) {
        Todo t = new Todo(nextId(), title, false);
        todos.add(t);
        repo.saveAll(todos);
        return t;
    }

    public boolean complete(int id) {
        for (Todo t : todos) {
            if (t.getId() == id) {
                t.setDone(true);
                repo.saveAll(todos);
                return true;
            }
        }
        return false;
    }

    public boolean delete(int id) {
        boolean removed = todos.removeIf(t -> t.getId() == id);
        if (removed) repo.saveAll(todos);
        return removed;
    }

    public void clear() {
        todos.clear();
        repo.saveAll(todos);
    }
}
