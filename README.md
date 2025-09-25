# Task3
Student Library Management

Library Management System (Menu-Driven)

A simple Java-based Library Management System demonstrating Object-Oriented Programming (OOP) concepts. This system allows users to add books, register users, issue and return books, and view the status of books and users — all through an interactive console menu.

Features

Add Books: Add new books with unique ID, title, and author.

Add Users: Register new users with unique ID and name.

Issue Books: Issue available books to registered users.

Return Books: Return issued books and update the system.

View Books: Display all books along with their issued/available status.

View Users: Display all users along with the list of borrowed books.

Interactive Menu: Perform all operations dynamically from the console.

OOP Concepts Used

Abstraction: Person is an abstract class defining common attributes for users.

Inheritance: User class inherits from Person.

Polymorphism: displayDetails() method shows different outputs for each user dynamically.

Encapsulation: Class fields are private and accessed through getters/setters or methods.


LibrarySystem/
│
├─ Book.java         // Class representing a book
├─ Person.java       // Abstract class representing a person
├─ User.java         // User class extending Person
├─ Library.java      // Library manager class handling operations
└─ LibrarySystem.java // Main class with menu-driven console
