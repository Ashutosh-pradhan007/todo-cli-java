package com.ashutosh.todo;

import java.util.List;
import java.util.Scanner;

public class Main {
    private static final String STORAGE = "todos.txt";

    public static void main(String[] args) {
        TodoRepository repo = new TodoRepository(STORAGE);
        TodoService service = new TodoService(repo);
        Scanner sc = new Scanner(System.in);

        printHelp();
        while (true) {
            System.out.print("> ");
            String line = sc.nextLine().trim();
            if (line.isEmpty()) continue;
            String[] parts = line.split(" ", 2);
            String cmd = parts[0].toLowerCase();
            String rest = parts.length > 1 ? parts[1].trim() : "";

            switch (cmd) {
                case "add":
                    if (rest.isBlank()) System.out.println("Usage: add Buy milk");
                    else {
                        Todo t = service.add(rest);
                        System.out.println("Added: " + t.getId() + " - " + t.getTitle());
                    }
                    break;
                case "list":
                    List<Todo> all = service.list();
                    if (all.isEmpty()) System.out.println("No todos.");
                    else all.forEach(t -> System.out.println(
                            String.format("[%s] %d: %s", t.isDone() ? "x" : " ", t.getId(), t.getTitle())));
                    break;
                case "complete":
                    try {
                        int id = Integer.parseInt(rest);
                        if (service.complete(id)) System.out.println("Completed " + id);
                        else System.out.println("No todo with id " + id);
                    } catch (NumberFormatException e) { System.out.println("Usage: complete 2"); }
                    break;
                case "delete":
                    try {
                        int id = Integer.parseInt(rest);
                        if (service.delete(id)) System.out.println("Deleted " + id);
                        else System.out.println("No todo with id " + id);
                    } catch (NumberFormatException e) { System.out.println("Usage: delete 2"); }
                    break;
                case "clear":
                    service.clear(); System.out.println("All cleared.");
                    break;
                case "help":
                    printHelp(); break;
                case "exit":
                case "quit":
                    System.out.println("Bye."); return;
                default:
                    System.out.println("Unknown command. Type 'help'.");
            }
        }
    }

    private static void printHelp() {
        System.out.println("Todo CLI - commands:");
        System.out.println("  add <text>       - add a todo");
        System.out.println("  list             - list todos");
        System.out.println("  complete <id>    - mark done");
        System.out.println("  delete <id>      - delete todo");
        System.out.println("  clear            - remove all");
        System.out.println("  help             - show this");
        System.out.println("  exit             - quit");
    }
}
