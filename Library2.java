// Filename: Library.java

import java.util.*;

public class Library2 {
    private Map<Integer, Book> books = new HashMap<>();
    private Map<Integer, User> users = new HashMap<>();

    public void addBook(Book book) {
        books.put(book.getId(), book);
        System.out.println("Book added: " + book);
    }

    public void addUser(User user) {
        users.put(user.getId(), user);
        System.out.println("User added: " + user.getName());
    }

    public Book findBookById(int id) { return books.get(id); }
    public User findUserById(int id) { return users.get(id); }

    public void issueBook(int bookId, int userId) {
        Book book = findBookById(bookId);
        User user = findUserById(userId);

        if (book == null) { System.out.println("Book not found!"); return; }
        if (user == null) { System.out.println("User not found!"); return; }
        if (book.isIssued()) { System.out.println("Book already issued!"); return; }

        book.issue();
        user.borrowBook(book);
        System.out.println("Book '" + book.getTitle() + "' issued to " + user.getName() + ".");
    }

    public void returnBook(int bookId, int userId) {
        Book book = findBookById(bookId);
        User user = findUserById(userId);

        if (book == null || user == null) { System.out.println("Invalid book/user ID."); return; }
        if (!book.isIssued()) { System.out.println("Book is not issued."); return; }
        if (!user.returnBook(book)) { System.out.println("This user did not borrow the book."); return; }

        book.returnToLibrary();
        System.out.println("Book '" + book.getTitle() + "' returned by " + user.getName() + ".");
    }

    public void showAllBooks() {
        System.out.println("\n--- Library Books ---");
        books.values().stream().sorted(Comparator.comparingInt(Book::getId)).forEach(System.out::println);
    }

    public void showAllUsers() {
        System.out.println("\n--- Users ---");
        users.values().stream().sorted(Comparator.comparingInt(User::getId)).forEach(User::displayDetails);
    }
}
