package com.ashutosh.todo;

public class Todo {
    private final int id;
    private String title;
    private boolean done;

    public Todo(int id, String title, boolean done) {
        this.id = id;
        this.title = title;
        this.done = done;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public boolean isDone() { return done; }

    public void setTitle(String title) { this.title = title; }
    public void setDone(boolean done) { this.done = done; }

    @Override
    public String toString() {
        return id + "|" + (done ? "1" : "0") + "|" + title.replace("|", " ");
    }

    public static Todo fromString(String line) {
        String[] parts = line.split("\\|", 3);
        int id = Integer.parseInt(parts[0]);
        boolean done = parts[1].equals("1");
        String title = parts.length > 2 ? parts[2] : "";
        return new Todo(id, title, done);
    }
}
