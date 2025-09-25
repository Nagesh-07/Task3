// Filename: User.java

import java.util.*;

public class User extends Person {
    private List<Book> borrowedBooks = new ArrayList<>();

    public User(int id, String name) {
        super(id, name);
    }

    public void borrowBook(Book book) {
        borrowedBooks.add(book);
    }

    public boolean returnBook(Book book) {
        return borrowedBooks.removeIf(b -> b.getId() == book.getId());
    }

    @Override
    public void displayDetails() {
        System.out.println("User: " + id + " - " + name);
        if (borrowedBooks.isEmpty()) {
            System.out.println("  No borrowed books.");
        } else {
            System.out.println("  Borrowed:");
            for (Book b : borrowedBooks) {
                System.out.println("    " + b);
            }
        }
    }
}
