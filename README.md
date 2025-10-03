# Task-Manager-Java
A Java library implementing a task management system using a binary search tree (BST). This implementation allows efficient insertion, search, removal, and display of tasks.

Task Manager in Java

A Java library implementing a task management system with a binary search tree. It provides efficient organization and retrieval of tasks with support for task details like ID, name, code, and description.

## Features

- Binary Search Tree structure for tasks
- Insert tasks with ID, name, task code, and description
- Search tasks by ID or name (case-insensitive)
- Remove tasks by ID
- Pre-order traversal to display all tasks
- Basic input validation (non-empty names/descriptions, positive IDs)

## API Reference / Core Methods

- `insert(int id, String name, long taskCode, String description)` - Adds a new task  
- `search(int id)` - Searches a task by ID  
- `search(String name)` - Searches a task by name  
- `remove(int id)` - Removes a task by ID  
- `show()` - Displays all tasks in pre-order traversal  
- `addNewTask(int id, String name, long taskCode, String description)` - Creates a new task (with validation)

## Compilation

```bash
javac TaskManager.java
java TaskManager
