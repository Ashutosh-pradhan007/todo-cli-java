🚀 Todo CLI – Java

A simple and efficient command-line Todo manager built using pure Java, with a clean object-oriented design and file-based storage.

📌 Features

➕ Add new tasks

📋 List all tasks

✔️ Mark tasks as completed

❌ Delete individual tasks

🗑️ Clear all tasks

💾 Persistent storage using todos.txt

🧩 Modular OOP architecture (Todo, Repository, Service, Main)

🏗️ Tech Stack

Java 17+

File I/O (java.nio + java.io)

OOP principles

VS Code / IntelliJ

📂 Project Structure
todo-cli-java/
├─ src/
│  └─ main/java/com/ashutosh/todo/
│     ├─ Todo.java
│     ├─ TodoRepository.java
│     ├─ TodoService.java
│     └─ Main.java
├─ todos.txt
├─ README.md
└─ .gitignore

▶️ How to Run
1. Compile
javac -d out src/main/java/com/ashutosh/todo/*.java

2. Run
java -cp out com.ashutosh.todo.Main

🧪 Usage Example
> add Learn Java basics
Added: 1 - Learn Java basics

> add Complete OS assignment
Added: 2 - Complete OS assignment

> list
[ ] 1: Learn Java basics
[ ] 2: Complete OS assignment

> complete 1
Completed 1

> list
[x] 1: Learn Java basics
[ ] 2: Complete OS assignment

> delete 2
Deleted 2

> clear
All cleared.

> exit
Bye.

📘 Concepts Demonstrated

Java OOP (classes, objects, encapsulation)

File reading/writing (NIO)

CLI input handling using Scanner

Modular architecture (Separation of concerns)

Basic error handling & input validation

Great for:

Beginner to intermediate Java learning

Resume/GitHub portfolio

Practice with real-world Java app structure

🚀 Future Improvements

Add due dates / priority level

JSON storage using Gson

Add JUnit tests

Add colors using ANSI escape codes

Create a GUI version using JavaFX

Create a REST version using Spring Boot

👨‍💻 Author

Ashutosh Pradhan
GitHub: Ashutosh-pradhan007
